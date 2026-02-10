package com.google.appinventor.components.runtime;

import android.content.Context;
import com.cloudinary.android.MediaManager;
import com.cloudinary.android.callback.ErrorInfo;
import com.cloudinary.android.callback.UploadCallback;
import com.cloudinary.utils.ObjectUtils;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import java.io.IOException;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.WAKE_LOCK, android.permission.ACCESS_NETWORK_STATE, android.permission.RECEIVE_BOOT_COMPLETED")
@DesignerComponent(category = ComponentCategory.STORAGE, description = "Cloudinary component helps you upload your images and videos in cloudenary cloud storage ", iconName = "images/niotronCloudinary.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "cloudinary-android-1.30.0.jar, cloudinary-android-core-1.30.0.jar, cloudinary-core-1.29.0.jar, android-job.jar, android-job.aar")
/* loaded from: classes.dex */
public final class NiotronCloudinary extends AndroidNonvisibleComponent {
    private Context a;

    /* renamed from: a, reason: collision with other field name */
    private String f951a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f952a;
    private String b;
    private String c;

    public NiotronCloudinary(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = componentContainer.$context();
    }

    @SimpleProperty(description = "API Key")
    @DesignerProperty(defaultValue = "API-KEY", editorType = "string")
    public void ApiKey(String str) {
        this.f951a = str;
    }

    @SimpleProperty(description = "API Key")
    public String ApiKey() {
        return this.f951a;
    }

    @SimpleProperty(description = "API Secret")
    @DesignerProperty(defaultValue = "API-SECRET", editorType = "string")
    public void ApiSecret(String str) {
        this.b = str;
    }

    @SimpleProperty(description = "API Secret")
    public String ApiSecret() {
        return this.b;
    }

    @SimpleProperty(description = "Cloud Name")
    @DesignerProperty(defaultValue = "CLOUD-NAME", editorType = "string")
    public void CloudName(String str) {
        this.c = str;
    }

    @SimpleProperty(description = "API Secret")
    public String CloudName() {
        return this.c;
    }

    @SimpleFunction(description = "Upload file")
    public void UploadFile(String str) {
        MediaManager.get().upload(str).callback(new UploadCallback() { // from class: com.google.appinventor.components.runtime.NiotronCloudinary.1
            public void onReschedule(String str2, ErrorInfo errorInfo) {
            }

            public void onStart(String str2) {
            }

            public void onProgress(String str2, long j, long j2) {
                NiotronCloudinary.this.UploadProgress(str2, (j / j2) * 100);
            }

            public void onSuccess(String str2, java.util.Map map) {
                NiotronCloudinary.this.UploadComplete(str2, (String) map.get("public_id"));
            }

            public void onError(String str2, ErrorInfo errorInfo) {
                NiotronCloudinary.this.UploadFail(str2, errorInfo.getDescription());
            }
        }).dispatch();
    }

    @SimpleFunction(description = "Deletes file")
    public void DeleteFile(String str) {
        try {
            MediaManager.get().getCloudinary().uploader().destroy(str, ObjectUtils.emptyMap());
        } catch (IOException unused) {
            throw new YailRuntimeError("Cloudinary", "Could not delete file because of IOException");
        }
    }

    @SimpleFunction(description = "Rename file")
    public void RenameFile(String str, String str2) {
        try {
            MediaManager.get().getCloudinary().uploader().rename(str, str2, ObjectUtils.emptyMap());
        } catch (IOException unused) {
            throw new YailRuntimeError("Cloudinary", "Could not rename file because of IOException");
        }
    }

    @SimpleFunction(description = "Get Random public id")
    public String RandomPublicId() {
        return MediaManager.get().getCloudinary().randomPublicId();
    }

    @SimpleEvent(description = "Invoked after upload complete")
    public void UploadComplete(String str, String str2) {
        EventDispatcher.dispatchEvent(this, "UploadComplete", str, str2);
    }

    @SimpleEvent(description = "Invoked after upload progress")
    public void UploadProgress(String str, long j) {
        EventDispatcher.dispatchEvent(this, "UploadProgress", str, Long.valueOf(j));
    }

    @SimpleEvent(description = "Invoked after upload failed")
    public void UploadFail(String str, String str2) {
        EventDispatcher.dispatchEvent(this, "UploadFail", str, str2);
    }

    @SimpleFunction(description = "Initializes the SDK")
    public void InitializeSdk() {
        if (this.f952a) {
            return;
        }
        this.f952a = true;
        try {
            MediaManager.init(this.a);
            MediaManager.get().getCloudinary().config.apiKey = this.f951a;
            MediaManager.get().getCloudinary().config.apiSecret = this.b;
            MediaManager.get().getCloudinary().config.cloudName = this.c;
        } catch (Exception unused) {
        }
    }
}
