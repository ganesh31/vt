package com.google.appinventor.components.runtime;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.Constants;

@DesignerComponent(category = ComponentCategory.EXPERIMENTAL, description = "Firebase Core. Required for all Firebase Components", iconName = "images/firebaseCore.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "play-services-tasks.aar, play-services-tasks.jar, play-services-basement.aar, play-services-basement.jar, firebase-components-16.0.0.aar, firebase-components-16.0.0.jar, firebase-common-19.3.0.aar, firebase-common-19.3.0.jar, play-services-base.aar, play-services-base.jar")
@SimpleObject
/* loaded from: classes.dex */
public final class FirebaseCore extends AndroidNonvisibleComponent {
    private Context a;

    /* renamed from: a, reason: collision with other field name */
    private FirebaseApp f416a;

    /* renamed from: a, reason: collision with other field name */
    private String f417a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f418a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;

    public FirebaseCore(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f417a = "Niotron";
        this.f418a = false;
        this.a = this.form.$context();
    }

    public FirebaseApp getFirebaseAppInstance() {
        if (this.f416a == null) {
            a();
        }
        return this.f416a;
    }

    private void a() {
        if (this.f418a) {
            try {
                this.f416a = FirebaseApp.getInstance();
                return;
            } catch (IllegalStateException unused) {
                this.f416a = FirebaseApp.initializeApp(this.a);
                return;
            }
        }
        if (this.b == null || this.c == null || this.d == null || this.e == null) {
            return;
        }
        FirebaseOptions.Builder storageBucket = new FirebaseOptions.Builder().setApplicationId(this.b).setApiKey(this.c).setDatabaseUrl(this.d).setStorageBucket(this.e);
        String str = this.f;
        if (str != null) {
            storageBucket.setGcmSenderId(str);
        }
        String str2 = this.g;
        if (str2 != null) {
            storageBucket.setProjectId(str2);
        }
        try {
            this.f416a = FirebaseApp.initializeApp(this.a, storageBucket.build());
        } catch (Exception unused2) {
            this.f416a = FirebaseApp.getInstance();
        }
        if (this.f == null || this.g == null) {
            return;
        }
        String str3 = this.c + "," + this.g + "," + this.b + "," + this.f + "," + this.d + "," + this.e;
        SharedPreferences.Editor editorEdit = this.a.getSharedPreferences("NiotronFCM", 0).edit();
        editorEdit.putString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, str3);
        editorEdit.commit();
    }

    @SimpleProperty(description = "Use google-services json file")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void UseJsonFile(boolean z) {
        this.f418a = z;
        a();
    }

    @SimpleProperty(description = "Instance Id for Firebase Core")
    @DesignerProperty(defaultValue = "Niotron")
    public void InstanceId(String str) {
        this.f417a = str;
        a();
    }

    @SimpleProperty(description = "Instance Id for Firebase Core")
    public String InstanceId() {
        return this.f417a;
    }

    @SimpleProperty(description = "Application Id from Firebase")
    @DesignerProperty
    public void ApplicationId(String str) {
        this.b = str;
        a();
    }

    @SimpleProperty(description = "Application Id from Firebase")
    public String ApplicationId() {
        return this.b;
    }

    @SimpleProperty(description = "API Key from Firebase")
    @DesignerProperty
    public void ApiKey(String str) {
        this.c = str;
        a();
    }

    @SimpleProperty(description = "API Key from Firebase")
    public String ApiKey() {
        return this.c;
    }

    @SimpleProperty(description = "Database URl from Firebase")
    @DesignerProperty
    public void DatabaseUrl(String str) {
        this.d = str;
        a();
    }

    @SimpleProperty(description = "Database URl from Firebase")
    public String DatabaseUrl() {
        return this.d;
    }

    @SimpleProperty(description = "Gcm Sender Id from Firebase")
    @DesignerProperty
    public void GcmSenderId(String str) {
        this.f = str;
        a();
    }

    @SimpleProperty(description = "Gcm Sender Id from Firebase")
    public String GcmSenderId() {
        return this.f;
    }

    @SimpleProperty(description = "Project Id from Firebase")
    @DesignerProperty
    public void ProjectId(String str) {
        this.g = str;
        a();
    }

    @SimpleProperty(description = "Project Id from Firebase")
    public String ProjectId() {
        return this.g;
    }

    @SimpleProperty(description = "Storage Bucket from Firebase")
    @DesignerProperty
    public void StorageBucket(String str) {
        this.e = str;
        a();
    }

    @SimpleProperty(description = "Storage Bucket from Firebase")
    public String StorageBucket() {
        return this.e;
    }
}
