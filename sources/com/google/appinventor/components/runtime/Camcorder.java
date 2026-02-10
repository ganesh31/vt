package com.google.appinventor.components.runtime;

import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FileUtil;

@UsesPermissions({"android.permission.CAMERA"})
@DesignerComponent(category = ComponentCategory.MEDIA, description = "A component to record a video using the device's camcorder.After the video is recorded, the name of the file on the phone containing the clip is available as an argument to the AfterRecording event. The file name can be used, for example, to set the source property of a VideoPlayer component.", iconName = "images/camcorder.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class Camcorder extends AndroidNonvisibleComponent implements ActivityResultListener, Component {
    private static final String a = "android.media.action.VIDEO_CAPTURE";

    /* renamed from: a, reason: collision with other field name */
    private int f238a;

    /* renamed from: a, reason: collision with other field name */
    private final ComponentContainer f239a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f240a;

    public Camcorder(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f240a = false;
        this.f239a = componentContainer;
    }

    public void Initialize() {
        this.f240a = !this.form.isDeniedPermission("android.permission.CAMERA");
        if (FileUtil.needsWritePermission(this.form.DefaultFileScope())) {
            this.f240a &= !this.form.isDeniedPermission("android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    @SimpleFunction
    public void RecordVideo() {
        String externalStorageState = Environment.getExternalStorageState();
        if (!this.f240a) {
            this.form.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.Camcorder.1
                @Override // java.lang.Runnable
                public void run() {
                    Camcorder.this.form.askPermission("android.permission.CAMERA", new PermissionResultHandler() { // from class: com.google.appinventor.components.runtime.Camcorder.1.1
                        @Override // com.google.appinventor.components.runtime.PermissionResultHandler
                        public void HandlePermissionResponse(String str, boolean z) {
                            if (z) {
                                this.f240a = true;
                                this.RecordVideo();
                            } else {
                                Camcorder.this.form.dispatchPermissionDeniedEvent(this, "RecordVideo", "android.permission.CAMERA");
                            }
                        }
                    });
                }
            });
            return;
        }
        if ("mounted".equals(externalStorageState)) {
            Log.i("CamcorderComponent", "External storage is available and writable");
            if (this.f238a == 0) {
                this.f238a = this.form.registerForActivityResult(this);
            }
            this.f239a.$context().startActivityForResult(new Intent(a), this.f238a);
            return;
        }
        if ("mounted_ro".equals(externalStorageState)) {
            this.form.dispatchErrorOccurredEvent(this, "RecordVideo", 704, new Object[0]);
        } else {
            this.form.dispatchErrorOccurredEvent(this, "RecordVideo", 705, new Object[0]);
        }
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        Log.i("CamcorderComponent", "Returning result. Request code = " + i + ", result code = " + i2);
        if (i == this.f238a && i2 == -1) {
            if (intent != null && intent.getData() != null) {
                Uri data = intent.getData();
                Log.i("CamcorderComponent", "Calling Camcorder.AfterPicture with clip path " + data.toString());
                AfterRecording(data.toString());
                return;
            }
            Log.i("CamcorderComponent", "Couldn't find a clip file from the Camcorder result");
            this.form.dispatchErrorOccurredEvent(this, "TakeVideo", ErrorMessages.ERROR_CAMCORDER_NO_CLIP_RETURNED, new Object[0]);
            return;
        }
        Log.i("CamcorderComponent", "No clip filed rerturn; request failed");
        this.form.dispatchErrorOccurredEvent(this, "TakeVideo", ErrorMessages.ERROR_CAMCORDER_NO_CLIP_RETURNED, new Object[0]);
    }

    private void a(Uri uri) {
        try {
            if (new java.io.File(uri.getPath()).delete()) {
                Log.i("CamcorderComponent", "Deleted file " + uri.toString());
            } else {
                Log.i("CamcorderComponent", "Could not delete file " + uri.toString());
            }
        } catch (SecurityException unused) {
            Log.i("CamcorderComponent", "Got security exception trying to delete file " + uri.toString());
        }
    }

    @SimpleEvent
    public void AfterRecording(String str) {
        EventDispatcher.dispatchEvent(this, "AfterRecording", str);
    }
}
