package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.YailList;
import com.google.firebase.analytics.FirebaseAnalytics;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET, android.permission.ACCESS_NETWORK_STATE, android.permission.WAKE_LOCK, com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE")
@DesignerComponent(category = ComponentCategory.EXPERIMENTAL, description = "A new component ", iconName = "images/niotronFirebaseAnalytics.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "firebase-analytics.aar, firebase-analytics.jar, play-services-measurement.aar, play-services-measurement.jar, play-services-measurement-base.aar, play-services-measurement-base.jar, play-services-measurement-impl.aar, play-services-measurement-impl.jar, play-services-stats.aar, play-services-stats.jar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-measurement-sdk.aar, play-services-measurement-sdk.jar, play-services-measurement-api.aar, play-services-measurement-api.jar, play-services-measurement-sdk-api.aar, play-services-measurement-sdk-api.jar, firebase-measurement-connector.aar, firebase-measurement-connector.jar")
/* loaded from: classes.dex */
public final class NiotronFirebaseAnalytics extends AndroidNonvisibleComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f972a;

    /* renamed from: a, reason: collision with other field name */
    FirebaseAnalytics f973a;

    public NiotronFirebaseAnalytics(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = componentContainer.$context();
        Activity activity$context = componentContainer.$context();
        this.f972a = activity$context;
        this.f973a = FirebaseAnalytics.getInstance(activity$context);
    }

    @SimpleFunction(description = "Log a single Event to Firebase")
    public void LogEvent(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString(str2, str3);
        this.f973a.logEvent(str, bundle);
    }

    @SimpleFunction(description = "Log multiple Events to Firebase")
    public void LogEvents(String str, YailList yailList, YailList yailList2) {
        Bundle bundle = new Bundle();
        for (int i = 1; i <= yailList.size(); i++) {
            String string = "";
            String string2 = yailList.getString(i) == null ? "" : yailList.getString(i);
            if (yailList2.getString(i) != null) {
                string = yailList2.getString(i);
            }
            bundle.putString(string2, string);
        }
        this.f973a.logEvent(str, bundle);
    }

    @SimpleFunction(description = "Set Properties for the Individual User")
    public void SetUserProperty(String str, String str2) {
        this.f973a.setUserProperty(str, str2);
    }

    @SimpleFunction(description = "Set a custom user id for the user to identify the individual user")
    public void SetUserId(String str) {
        this.f973a.setUserId(str);
    }

    @SimpleEvent(description = "Failed to LOG event")
    public void FailedToLogEvent(String str) {
        EventDispatcher.dispatchEvent(this, "FailedToLogEvent", str);
    }
}
