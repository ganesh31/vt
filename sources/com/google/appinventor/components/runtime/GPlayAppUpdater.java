package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.InstallStateUpdatedListener;
import com.google.android.play.core.tasks.OnSuccessListener;
import com.google.android.play.core.tasks.Task;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(androidMinSdk = 21, category = ComponentCategory.EXTRAS, description = "GPlay updates is a Play Core library feature that introduces a new request flow to prompt active users to update your app.Works only with devices running Android 5.0 (API level 21) or higher,", iconName = "images/gPlayAppUpdater.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "play-core.aar, play-core.jar")
@SimpleObject
/* loaded from: classes.dex */
public final class GPlayAppUpdater extends AndroidNonvisibleComponent implements ActivityResultListener {
    private int a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f547a;

    /* renamed from: a, reason: collision with other field name */
    private Context f548a;

    /* renamed from: a, reason: collision with other field name */
    private AppUpdateManager f549a;

    /* renamed from: a, reason: collision with other field name */
    private InstallStateUpdatedListener f550a;

    /* renamed from: a, reason: collision with other field name */
    private Task<AppUpdateInfo> f551a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f552a;
    private boolean b;

    public GPlayAppUpdater(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f547a = componentContainer.$context();
        this.f548a = componentContainer.$context();
        AppUpdateManager appUpdateManagerCreate = AppUpdateManagerFactory.create(componentContainer.$context());
        this.f549a = appUpdateManagerCreate;
        this.f551a = appUpdateManagerCreate.getAppUpdateInfo();
        InstallStateUpdatedListener installStateUpdatedListener = new InstallStateUpdatedListener() { // from class: com.google.appinventor.components.runtime.GPlayAppUpdater.1
            @Override // com.google.android.play.core.listener.StateUpdatedListener
            public void onStateUpdate(InstallState installState) {
                if (installState.installStatus() == 11) {
                    GPlayAppUpdater.this.UpdateDownloaded();
                }
            }
        };
        this.f550a = installStateUpdatedListener;
        this.f549a.registerListener(installStateUpdatedListener);
        if (this.a == 0) {
            this.a = this.form.registerForActivityResult(this);
        }
        this.f551a.addOnSuccessListener(new OnSuccessListener<AppUpdateInfo>() { // from class: com.google.appinventor.components.runtime.GPlayAppUpdater.2
            @Override // com.google.android.play.core.tasks.OnSuccessListener
            public void onSuccess(AppUpdateInfo appUpdateInfo) {
                if (!GPlayAppUpdater.this.f552a) {
                    if (GPlayAppUpdater.this.f552a) {
                        return;
                    }
                    if (appUpdateInfo.updateAvailability() == 2 && appUpdateInfo.isUpdateTypeAllowed(1)) {
                        if (GPlayAppUpdater.this.b) {
                            try {
                                GPlayAppUpdater.this.f549a.startUpdateFlowForResult(appUpdateInfo, 1, GPlayAppUpdater.this.f547a, GPlayAppUpdater.this.a);
                                return;
                            } catch (Exception e) {
                                GPlayAppUpdater.this.UpdateFailed(e.getLocalizedMessage());
                                return;
                            }
                        }
                        GPlayAppUpdater.this.UpdateAvailable(true, appUpdateInfo);
                        return;
                    }
                    GPlayAppUpdater.this.UpdateAvailable(false, appUpdateInfo);
                    return;
                }
                if (appUpdateInfo.updateAvailability() == 2 && appUpdateInfo.isUpdateTypeAllowed(0)) {
                    if (GPlayAppUpdater.this.b) {
                        try {
                            GPlayAppUpdater.this.f549a.startUpdateFlowForResult(appUpdateInfo, 0, GPlayAppUpdater.this.f547a, GPlayAppUpdater.this.a);
                            return;
                        } catch (Exception e2) {
                            GPlayAppUpdater.this.UpdateFailed(e2.getLocalizedMessage());
                            return;
                        }
                    }
                    GPlayAppUpdater.this.UpdateAvailable(true, appUpdateInfo);
                    return;
                }
                GPlayAppUpdater.this.UpdateAvailable(false, appUpdateInfo);
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int i, int i2, Intent intent) {
        if (i != this.a || i2 == -1) {
            return;
        }
        UpdateCancelled();
    }

    @SimpleProperty(description = "If Enabled Update will happen in the background")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void Flexible(boolean z) {
        this.f552a = z;
    }

    @SimpleProperty(description = "Automatically Check and Show Updates")
    @DesignerProperty(defaultValue = "True", editorType = "boolean")
    public void AutoUpdate(boolean z) {
        this.b = z;
    }

    @SimpleFunction(description = "Call this Function if Auto Update is not enabled")
    public void StartUpdate(Object obj) {
        if (obj instanceof AppUpdateInfo) {
            if (this.f552a) {
                try {
                    this.f549a.startUpdateFlowForResult((AppUpdateInfo) obj, 0, this.f547a, this.a);
                    return;
                } catch (Exception e) {
                    UpdateFailed(e.getLocalizedMessage());
                    return;
                }
            }
            try {
                this.f549a.startUpdateFlowForResult((AppUpdateInfo) obj, 1, this.f547a, this.a);
                return;
            } catch (Exception e2) {
                UpdateFailed(e2.getLocalizedMessage());
                return;
            }
        }
        UpdateFailed("Invalid AppUpdate Info");
    }

    @SimpleFunction(description = "Complete Update in Case of a Flexible Update. This Function will restart the App and Complete the Update")
    public void CompleteUpdate() {
        if (this.f552a) {
            this.f549a.completeUpdate();
        }
    }

    @SimpleEvent(description = "Update Was Downloaded")
    public void UpdateDownloaded() {
        EventDispatcher.dispatchEvent(this, "UpdateDownloaded", new Object[0]);
    }

    @SimpleEvent(description = "Update available")
    public void UpdateAvailable(boolean z, Object obj) {
        EventDispatcher.dispatchEvent(this, "UpdateAvailable", Boolean.valueOf(z), obj);
    }

    @SimpleEvent(description = "Update failed")
    public void UpdateFailed(String str) {
        EventDispatcher.dispatchEvent(this, "UpdateFailed", str);
    }

    @SimpleEvent(description = "Update cancelled")
    public void UpdateCancelled() {
        EventDispatcher.dispatchEvent(this, "UpdateCancelled", new Object[0]);
    }
}
