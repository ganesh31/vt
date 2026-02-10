package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import com.appnext.ads.interstitial.Interstitial;
import com.appnext.base.Appnext;
import com.appnext.core.AppnextAdCreativeType;
import com.appnext.core.callbacks.OnAdClicked;
import com.appnext.core.callbacks.OnAdClosed;
import com.appnext.core.callbacks.OnAdError;
import com.appnext.core.callbacks.OnAdLoaded;
import com.appnext.core.callbacks.OnAdOpened;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.GET_TASKS,android.permission.PACKAGE_USAGE_STATS,android.permission.RECEIVE_BOOT_COMPLETED")
@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Interstitial Ad Of Appnext", iconName = "images/niotronAppnextInterstitial.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "AppnextAndroidSDKAds.jar,AppnextAndroidSDKAds.aar,AppnextAndroidSDKCore.jar,AppnextAndroidSDKCore.jar, work-runtime.aar, work-runtime.jar, room-runtime-2.2.5.aar, room-runtime-2.2.5.jar, room-common-2.2.5.jar, sqlite-2.1.0.aar, sqlite-2.1.0.jar, sqlite-framework-2.1.0.aar, sqlite-framework-2.1.0.jar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-basement.aar, play-services-basement.jar, glide.jar, glide.aar")
/* loaded from: classes.dex */
public final class NiotronAppnextInterstitial extends AndroidNonvisibleComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f877a;

    /* renamed from: a, reason: collision with other field name */
    private Interstitial f878a;

    /* renamed from: a, reason: collision with other field name */
    private String f879a;

    public NiotronAppnextInterstitial(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f879a = "";
        this.f877a = componentContainer.$context();
        this.a = componentContainer.$context();
        Appnext.init(this.f877a);
    }

    @SimpleFunction(description = "Load ad")
    public void LoadAd() {
        Interstitial interstitial = this.f878a;
        if (interstitial != null) {
            interstitial.loadAd();
        }
    }

    @SimpleFunction(description = "Shows the loaded ad")
    public void ShowAd() {
        Interstitial interstitial = this.f878a;
        if (interstitial != null) {
            interstitial.showAd();
        }
    }

    @SimpleEvent(description = "Ad closed")
    public void AdClosed() {
        EventDispatcher.dispatchEvent(this, "AdClosed", new Object[0]);
    }

    @SimpleEvent(description = "Ad loaded")
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleEvent(description = "Ad clicked")
    public void AdClicked() {
        EventDispatcher.dispatchEvent(this, "AdClicked", new Object[0]);
    }

    @SimpleEvent(description = "Ad opened")
    public void AdOpened() {
        EventDispatcher.dispatchEvent(this, "AdOpened", new Object[0]);
    }

    @SimpleEvent(description = "Error Occurred in ad")
    public void AdErrorOccurred(String str) {
        EventDispatcher.dispatchEvent(this, "AdErrorOccurred", str);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String AdUnitID() {
        return this.f879a;
    }

    @SimpleProperty(description = "Remember That Ad Unit Id Can Only Be Set Once")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void AdUnitID(String str) {
        this.f879a = str;
        Interstitial interstitial = new Interstitial(this.a, str);
        this.f878a = interstitial;
        interstitial.setOnAdLoadedCallback(new OnAdLoaded() { // from class: com.google.appinventor.components.runtime.NiotronAppnextInterstitial.1
            public void adLoaded(String str2, AppnextAdCreativeType appnextAdCreativeType) {
                NiotronAppnextInterstitial.this.AdLoaded();
            }
        });
        this.f878a.setOnAdOpenedCallback(new OnAdOpened() { // from class: com.google.appinventor.components.runtime.NiotronAppnextInterstitial.2
            public void adOpened() {
                NiotronAppnextInterstitial.this.AdOpened();
            }
        });
        this.f878a.setOnAdClickedCallback(new OnAdClicked() { // from class: com.google.appinventor.components.runtime.NiotronAppnextInterstitial.3
            public void adClicked() {
                NiotronAppnextInterstitial.this.AdClicked();
            }
        });
        this.f878a.setOnAdClosedCallback(new OnAdClosed() { // from class: com.google.appinventor.components.runtime.NiotronAppnextInterstitial.4
            public void onAdClosed() {
                NiotronAppnextInterstitial.this.AdClosed();
            }
        });
        this.f878a.setOnAdErrorCallback(new OnAdError() { // from class: com.google.appinventor.components.runtime.NiotronAppnextInterstitial.5
            public void adError(String str2) {
                NiotronAppnextInterstitial.this.AdErrorOccurred(str2);
            }
        });
    }

    @SimpleFunction(description = "Checks if ad os loaded")
    public boolean IsAdLoaded() {
        return this.f878a.isAdLoaded();
    }
}
