package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.EXTRAS, description = "", iconName = "images/keyguardmanager.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public class NiotronKeyguardManager extends AndroidNonvisibleComponent implements ActivityResultListener {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f1057a;

    /* renamed from: a, reason: collision with other field name */
    private KeyguardManager f1058a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1059a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f1060a;

    public NiotronKeyguardManager(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = 0;
        this.f1060a = componentContainer;
        Activity activity$context = componentContainer.$context();
        this.f1059a = activity$context;
        this.f1057a = activity$context;
        this.f1058a = (KeyguardManager) activity$context.getSystemService("keyguard");
    }

    @SimpleEvent(description = "Verification succeed")
    public void VerificationSuccess() {
        EventDispatcher.dispatchEvent(this, "VerificationSuccess", new Object[0]);
    }

    @SimpleEvent(description = "Verification failed")
    public void VerificationFailed() {
        EventDispatcher.dispatchEvent(this, "VerificationFailed", new Object[0]);
    }

    @SimpleEvent(description = "Error occurred")
    public void ErrorOccured(String str) {
        EventDispatcher.dispatchEvent(this, "ErrorOccured", str);
    }

    @SimpleFunction(description = "Show the ock screen")
    public void ShowLockScreen(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 21) {
            Intent intentCreateConfirmDeviceCredentialIntent = this.f1058a.createConfirmDeviceCredentialIntent(str, str2);
            int iRegisterForActivityResult = this.form.registerForActivityResult(this);
            this.a = iRegisterForActivityResult;
            try {
                this.f1057a.startActivityForResult(intentCreateConfirmDeviceCredentialIntent, iRegisterForActivityResult);
                return;
            } catch (ActivityNotFoundException e) {
                ErrorOccured(e.toString());
                return;
            }
        }
        ErrorOccured("SDK level not supported");
    }

    @SimpleFunction(description = "Returns if application is keyguard secured")
    public boolean IsKeyguardSecure() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f1058a.isKeyguardSecure();
        }
        ErrorOccured("SDK Level Not Suppored");
        return false;
    }

    @SimpleFunction(description = "Returns if device secured")
    public boolean IsDeviceSecure() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f1058a.isDeviceSecure();
        }
        ErrorOccured("SDK Level Not Suppored");
        return false;
    }

    @SimpleFunction(description = "Returns if keyguard is locked")
    public boolean IsKeyguardLocked() {
        if (Build.VERSION.SDK_INT >= 16) {
            return this.f1058a.isKeyguardLocked();
        }
        ErrorOccured("SDK Level Not Suppored");
        return false;
    }

    @SimpleFunction(description = "Returns if device is locked")
    public boolean IsDeviceLocked() {
        if (Build.VERSION.SDK_INT >= 22) {
            return this.f1058a.isDeviceLocked();
        }
        ErrorOccured("SDK Level Not Suppored");
        return false;
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        if (i != this.a) {
            if (i2 == 0) {
                VerificationFailed();
            }
        } else if (i2 == -1) {
            VerificationSuccess();
        } else {
            VerificationFailed();
        }
    }
}
