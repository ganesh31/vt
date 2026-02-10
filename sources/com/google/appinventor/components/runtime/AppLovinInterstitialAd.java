package com.google.appinventor.components.runtime;

import android.app.Activity;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET, android.permission.ACCESS_NETWORK_STATE, com.google.android.gms.permission.AD_ID, android.permission.ACCESS_WIFI_STATE, com.applovin.array.apphub.permission.BIND_APPHUB_SERVICE")
@DesignerComponent(androidMinSdk = 16, category = ComponentCategory.MONETIZATION, description = "Interstitial Ad is a Full Screen Ad That Covers the App's UI. It may be a static image or a video <br> SDK Version: 11.9.0", iconName = "images/appLovinInterstitialAd.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "applovin-sdk.aar, applovin-sdk.jar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-base.aar, play-services-base.jar, play-services-basement.aar, play-services-basement.jar, play-services-tasks.aar, play-services-tasks.jar")
/* loaded from: classes.dex */
public final class AppLovinInterstitialAd extends AndroidNonvisibleComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private MaxInterstitialAd f150a;

    /* renamed from: a, reason: collision with other field name */
    private AppLovinAd f151a;

    /* renamed from: a, reason: collision with other field name */
    private AppLovinSdk f152a;

    /* renamed from: a, reason: collision with other field name */
    private String f153a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f154a;
    private boolean b;
    private boolean c;
    private boolean d;

    public AppLovinInterstitialAd(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.c = false;
        this.d = false;
        this.a = componentContainer.$context();
    }

    public void enableMax() {
        if (this.d) {
            return;
        }
        this.f152a.setMediationProvider("max");
        this.d = true;
    }

    @SimpleProperty(description = "AppLovin Sdk Key")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void SdkKey(String str) {
        this.f153a = str;
        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(str, new AppLovinSdkSettings(this.a), this.a);
        this.f152a = appLovinSdk;
        appLovinSdk.initializeSdk(new AppLovinSdk.SdkInitializationListener() { // from class: com.google.appinventor.components.runtime.AppLovinInterstitialAd.1
            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                AppLovinInterstitialAd.this.f152a.getSettings().setMuted(AppLovinInterstitialAd.this.c);
                AppLovinInterstitialAd.this.SdkInitialized();
            }
        });
    }

    @SimpleProperty(description = "AppLovin Sdk Key")
    public String SdkKey() {
        return this.f153a;
    }

    @SimpleProperty(description = "GDPR. Consent of the User")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Consent(boolean z) {
        this.f154a = z;
        AppLovinPrivacySettings.setHasUserConsent(z, this.a);
    }

    @SimpleProperty(description = "Consent of the User")
    public boolean Consent() {
        return this.f154a;
    }

    @SimpleProperty(description = "Age Restricted. For Younger Audience")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void AgeRestricted(boolean z) {
        this.b = z;
        AppLovinPrivacySettings.setIsAgeRestrictedUser(z, this.a);
    }

    @SimpleProperty(description = "Age Restricted. For Younger Audience")
    public boolean AgeRestricted() {
        return this.b;
    }

    @SimpleProperty(description = "Start Ads Muted")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Muted(boolean z) {
        this.c = z;
        AppLovinSdk appLovinSdk = this.f152a;
        if (appLovinSdk != null) {
            appLovinSdk.getSettings().setMuted(z);
        }
    }

    @SimpleProperty(description = "Start Ads Muted")
    public boolean Muted() {
        return this.c;
    }

    @SimpleFunction(description = "Load An Interstitial Ad")
    public void LoadInterstitialAd() {
        this.f152a.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, new AppLovinAdLoadListener() { // from class: com.google.appinventor.components.runtime.AppLovinInterstitialAd.2
            public void adReceived(AppLovinAd appLovinAd) {
                AppLovinInterstitialAd.this.f151a = appLovinAd;
                AppLovinInterstitialAd.this.AdLoaded();
            }

            public void failedToReceiveAd(int i) {
                AppLovinInterstitialAd.this.AdFailedToLoad(i);
            }
        });
    }

    @SimpleFunction(description = "Show the Interstitial Ad After Loading")
    public void ShowInterstitialAd() {
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogCreate = com.applovin.adview.AppLovinInterstitialAd.create(this.f152a, this.a);
        appLovinInterstitialAdDialogCreate.setAdDisplayListener(new AppLovinAdDisplayListener() { // from class: com.google.appinventor.components.runtime.AppLovinInterstitialAd.3
            public void adDisplayed(AppLovinAd appLovinAd) {
                AppLovinInterstitialAd.this.AdDisplayed();
            }

            public void adHidden(AppLovinAd appLovinAd) {
                AppLovinInterstitialAd.this.AdHidden();
            }
        });
        appLovinInterstitialAdDialogCreate.setAdClickListener(new AppLovinAdClickListener() { // from class: com.google.appinventor.components.runtime.AppLovinInterstitialAd.4
            public void adClicked(AppLovinAd appLovinAd) {
                AppLovinInterstitialAd.this.AdClicked();
            }
        });
        appLovinInterstitialAdDialogCreate.setAdVideoPlaybackListener(new AppLovinAdVideoPlaybackListener() { // from class: com.google.appinventor.components.runtime.AppLovinInterstitialAd.5
            public void videoPlaybackBegan(AppLovinAd appLovinAd) {
                AppLovinInterstitialAd.this.AdStarted();
            }

            public void videoPlaybackEnded(AppLovinAd appLovinAd, double d, boolean z) {
                AppLovinInterstitialAd.this.AdEnded();
            }
        });
        AppLovinAd appLovinAd = this.f151a;
        if (appLovinAd != null) {
            appLovinInterstitialAdDialogCreate.showAndRender(appLovinAd);
        } else {
            AdFailedToDisplay("Ad Not Loaded");
        }
    }

    @SimpleFunction(description = "Load An Interstitial Ad By Max")
    public void LoadMaxAd(String str) {
        enableMax();
        MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(str, this.f152a, this.a);
        this.f150a = maxInterstitialAd;
        maxInterstitialAd.setListener(new MaxAdListener() { // from class: com.google.appinventor.components.runtime.AppLovinInterstitialAd.6
            public void onAdLoaded(MaxAd maxAd) {
                AppLovinInterstitialAd.this.AdLoaded();
            }

            public void onAdDisplayed(MaxAd maxAd) {
                AppLovinInterstitialAd.this.AdDisplayed();
            }

            public void onAdHidden(MaxAd maxAd) {
                AppLovinInterstitialAd.this.AdHidden();
            }

            public void onAdClicked(MaxAd maxAd) {
                AppLovinInterstitialAd.this.AdClicked();
            }

            public void onAdLoadFailed(String str2, MaxError maxError) {
                AppLovinInterstitialAd.this.AdFailedToLoad(maxError.getCode());
            }

            public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
                AppLovinInterstitialAd.this.AdFailedToDisplay(maxError.getMessage());
            }
        });
        this.f150a.loadAd();
    }

    @SimpleFunction(description = "Show An Interstitial Ad By Max")
    public void ShowMaxAd() {
        MaxInterstitialAd maxInterstitialAd = this.f150a;
        if (maxInterstitialAd != null) {
            if (maxInterstitialAd.isReady()) {
                this.f150a.showAd();
            } else {
                AdFailedToDisplay("Max Ad Not Loaded");
            }
        }
    }

    @SimpleEvent(description = "Sdk Initialized")
    public void SdkInitialized() {
        EventDispatcher.dispatchEvent(this, "SdkInitialized", new Object[0]);
    }

    @SimpleEvent(description = "Ad Loaded")
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleEvent(description = "Ad Failed to Load")
    public void AdFailedToLoad(int i) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", Integer.valueOf(i));
    }

    @SimpleEvent(description = "Ad Displayed")
    public void AdDisplayed() {
        EventDispatcher.dispatchEvent(this, "AdDisplayed", new Object[0]);
    }

    @SimpleEvent(description = "Ad Hidden")
    public void AdHidden() {
        EventDispatcher.dispatchEvent(this, "AdHidden", new Object[0]);
    }

    @SimpleEvent(description = "Ad Clicked")
    public void AdClicked() {
        EventDispatcher.dispatchEvent(this, "AdClicked", new Object[0]);
    }

    @SimpleEvent(description = "Ad Started")
    public void AdStarted() {
        EventDispatcher.dispatchEvent(this, "AdStarted", new Object[0]);
    }

    @SimpleEvent(description = "Ad Finished Playing")
    public void AdEnded() {
        EventDispatcher.dispatchEvent(this, "AdEnded", new Object[0]);
    }

    @SimpleEvent(description = "Ad Failed To Display")
    public void AdFailedToDisplay(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToDisplay", str);
    }
}
