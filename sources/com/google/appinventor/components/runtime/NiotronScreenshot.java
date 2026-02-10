package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import java.io.FileOutputStream;

@UsesPermissions(permissionNames = "android.permission.WRITE_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.EXTRAS, description = "Component to take a screenshot.", iconName = "images/screenshot.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NiotronScreenshot extends AndroidNonvisibleComponent implements Component {
    public static final int VERSION = 1;
    private static final String c = "NiotronScreenshot";
    private final Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1229a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1230a;

    /* renamed from: a, reason: collision with other field name */
    private String f1231a;
    private String b;

    public NiotronScreenshot(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f1230a = componentContainer;
        this.f1229a = componentContainer.$context();
        this.a = componentContainer.$context();
        this.f1231a = "screenshot.jpg";
        this.b = "";
        Log.d(c, "Screenshot Created");
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "filename of the screenshot to be taken")
    public String FileName() {
        return this.f1231a;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void FolderPath(String str) {
        this.b = str;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "foldername of the screenshot to be taken")
    public String FolderPath() {
        return this.b;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "screenshot.jpg", editorType = "string")
    public void FileName(String str) {
        this.f1231a = str;
    }

    @SimpleFunction(description = "Take a screenshot.")
    public void TakeScreenshot() {
        String str;
        String str2;
        try {
            if (this.b.isEmpty()) {
                str = "/storage/emulated/0/Android/data/" + this.f1229a.getPackageName() + java.io.File.separator + this.f1231a;
            } else {
                str = "/storage/emulated/0/" + this.b + java.io.File.separator + this.f1231a;
            }
            View rootView = this.a.getWindow().getDecorView().getRootView();
            rootView.setDrawingCacheEnabled(true);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rootView.getDrawingCache());
            rootView.setDrawingCacheEnabled(false);
            java.io.File file = new java.io.File(str);
            if (this.b.isEmpty()) {
                str2 = "/storage/emulated/0/Android/data/" + this.f1229a.getPackageName();
            } else {
                str2 = "/storage/emulated/0/" + this.b;
            }
            java.io.File file2 = new java.io.File(str2);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            Log.d(c, "screenshot taken: " + file.toString());
            AfterScreenshot(file.toString());
        } catch (Throwable th) {
            Log.e(c, th.getMessage(), th);
            th.printStackTrace();
        }
    }

    @SimpleProperty
    @DesignerProperty(editorType = "boolean")
    public void DisableCapture(boolean z) {
        if (z) {
            this.a.getWindow().addFlags(8192);
        } else {
            this.a.getWindow().clearFlags(8192);
        }
    }

    @SimpleEvent(description = "Return image.")
    public void AfterScreenshot(String str) {
        EventDispatcher.dispatchEvent(this, "AfterScreenshot", str);
    }
}
