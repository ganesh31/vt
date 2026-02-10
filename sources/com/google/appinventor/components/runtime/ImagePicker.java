package com.google.appinventor.components.runtime;

import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FileUtil;
import com.google.appinventor.components.runtime.util.MediaUtil;
import com.google.appinventor.components.runtime.util.QUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;

@DesignerComponent(category = ComponentCategory.MEDIA, description = "A special-purpose button. When the user taps an image picker, the device's image gallery appears, and the user can choose an image. After an image is picked, it is saved, and the <code>Selected</code> property will be the name of the file where the image is stored. In order to not fill up storage, a maximum of 10 images will be stored.  Picking more images will delete previous images, in order from oldest to newest.", version = 5)
@SimpleObject
/* loaded from: classes.dex */
public class ImagePicker extends Picker implements ActivityResultListener {
    private static final int a = 10;

    /* renamed from: a, reason: collision with other field name */
    private static final String f627a = "ImagePicker";
    private static final String b = "/Pictures/_app_inventor_image_picker";
    private static final String c = "picked_image";

    /* renamed from: a, reason: collision with other field name */
    private boolean f628a;
    private String d;
    private String e;

    public ImagePicker(ComponentContainer componentContainer) {
        super(componentContainer);
        this.e = "";
        this.f628a = false;
        HeihPadding("10,10,0,0");
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Path to the file containing the image that was selected.")
    public String Selection() {
        return this.e;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    @SimpleProperty(userVisible = false)
    @DesignerProperty(defaultValue = "10,10,0,0", editorType = PropertyTypeConstants.PROPERTY_TYPE_FOUR)
    public void HeihPadding(String str) {
        super.HeihPadding(str);
    }

    @Override // com.google.appinventor.components.runtime.Picker
    protected Intent getIntent() {
        return new Intent("android.intent.action.PICK", MediaStore.Images.Media.INTERNAL_CONTENT_URI);
    }

    @Override // com.google.appinventor.components.runtime.Picker, com.google.appinventor.components.runtime.ButtonBase
    public void click() {
        if (!this.f628a && FileUtil.needsWritePermission(this.container.$form().DefaultFileScope())) {
            this.container.$form().askPermission("android.permission.WRITE_EXTERNAL_STORAGE", new PermissionResultHandler() { // from class: com.google.appinventor.components.runtime.ImagePicker.1
                @Override // com.google.appinventor.components.runtime.PermissionResultHandler
                public void HandlePermissionResponse(String str, boolean z) {
                    if (z) {
                        ImagePicker.this.f628a = true;
                        ImagePicker.this.click();
                    } else {
                        ImagePicker.this.container.$form().dispatchPermissionDeniedEvent(ImagePicker.this, "Click", str);
                    }
                }
            });
        } else {
            super.click();
        }
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) throws IOException {
        if (i == this.requestCode && i2 == -1) {
            Uri data = intent.getData();
            this.d = data.toString();
            Log.i(f627a, "selectionURI = " + this.d);
            ContentResolver contentResolver = this.container.$context().getContentResolver();
            String str = "." + MimeTypeMap.getSingleton().getExtensionFromMimeType(contentResolver.getType(data));
            Log.i(f627a, "extension = " + str);
            a(str);
            AfterPicking();
        }
    }

    private void a(String str) throws IOException {
        this.e = "";
        try {
            java.io.File fileCopyMediaToTempFile = MediaUtil.copyMediaToTempFile(this.container.$form(), this.d);
            Log.i(f627a, "temp file path is: " + fileCopyMediaToTempFile.getPath());
            a(fileCopyMediaToTempFile, str);
        } catch (IOException e) {
            Log.i(f627a, "copyMediaToTempFile failed: " + e.getMessage());
            this.container.$form().dispatchErrorOccurredEvent(this, f627a, ErrorMessages.ERROR_CANNOT_COPY_MEDIA, e.getMessage());
        }
    }

    private void a(java.io.File file, String str) throws IOException {
        java.io.File file2 = new java.io.File(QUtil.getExternalStoragePath(this.container.$form()) + b);
        java.io.File fileCreateTempFile = null;
        try {
            file2.mkdirs();
            fileCreateTempFile = java.io.File.createTempFile(c, str, file2);
            this.e = fileCreateTempFile.getPath();
            Log.i(f627a, "saved file path is: " + this.e);
            FileUtil.copyFile(file.getAbsolutePath(), fileCreateTempFile.getAbsolutePath());
            Log.i(f627a, "Image was copied to " + this.e);
        } catch (IOException e) {
            String str2 = "destination is " + this.e + ": error is " + e.getMessage();
            Log.i(f627a, "copyFile failed. " + str2);
            this.container.$form().dispatchErrorOccurredEvent(this, "SaveImage", ErrorMessages.ERROR_CANNOT_SAVE_IMAGE, str2);
            this.e = "";
            fileCreateTempFile.delete();
        }
        file.delete();
        a(10, file2);
    }

    private void a(int i, java.io.File file) {
        java.io.File[] fileArrListFiles = file.listFiles();
        Arrays.sort(fileArrListFiles, new Comparator<java.io.File>() { // from class: com.google.appinventor.components.runtime.ImagePicker.2
            @Override // java.util.Comparator
            public int compare(java.io.File file2, java.io.File file3) {
                return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file3.lastModified()));
            }
        });
        int length = fileArrListFiles.length - i;
        for (int i2 = 0; i2 < length; i2++) {
            fileArrListFiles[i2].delete();
        }
    }
}
