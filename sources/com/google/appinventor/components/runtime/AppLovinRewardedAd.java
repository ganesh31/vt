package com.google.appinventor.components.runtime;

import android.app.Activity;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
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
@DesignerComponent(androidMinSdk = 16, category = ComponentCategory.MONETIZATION, description = "Rewarded Ad Covers the entire Screen and makes the user watch an ad in return for a reward.User can skip out of the ad or watch it completely to earn a reward. <br> SDK Version: 11.9.0", iconName = "images/appLovinRewardedAd.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "applovin-sdk.aar, applovin-sdk.jar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-base.aar, play-services-base.jar, play-services-basement.aar, play-services-basement.jar, play-services-tasks.aar, play-services-tasks.jar")
/* loaded from: classes.dex */
public final class AppLovinRewardedAd extends AndroidNonvisibleComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private AppLovinIncentivizedInterstitial f161a;

    /* renamed from: a, reason: collision with other field name */
    private MaxRewardedAd f162a;

    /* renamed from: a, reason: collision with other field name */
    private AppLovinSdk f163a;

    /* renamed from: a, reason: collision with other field name */
    private String f164a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f165a;
    private boolean b;
    private boolean c;
    private boolean d;

    public AppLovinRewardedAd(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.c = false;
        this.d = false;
        this.a = componentContainer.$context();
    }

    public void enableMax() {
        if (this.d) {
            return;
        }
        this.f163a.setMediationProvider("max");
        this.d = true;
    }

    @SimpleProperty(description = "AppLovin Sdk Key")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void SdkKey(String str) {
        this.f164a = str;
        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(str, new AppLovinSdkSettings(this.a), this.a);
        this.f163a = appLovinSdk;
        appLovinSdk.initializeSdk(new AppLovinSdk.SdkInitializationListener() { // from class: com.google.appinventor.components.runtime.AppLovinRewardedAd.1
            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                AppLovinRewardedAd.this.f163a.getSettings().setMuted(AppLovinRewardedAd.this.c);
                AppLovinRewardedAd.this.SdkInitialized();
            }
        });
    }

    @SimpleProperty(description = "AppLovin Sdk Key")
    public String SdkKey() {
        return this.f164a;
    }

    @SimpleProperty(description = "GDPR. Consent of the User")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Consent(boolean z) {
        this.f165a = z;
        AppLovinPrivacySettings.setHasUserConsent(z, this.a);
    }

    @SimpleProperty(description = "Consent of the User")
    public boolean Consent() {
        return this.f165a;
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
        AppLovinSdk appLovinSdk = this.f163a;
        if (appLovinSdk != null) {
            appLovinSdk.getSettings().setMuted(z);
        }
    }

    @SimpleProperty(description = "Start Ads Muted")
    public boolean Muted() {
        return this.c;
    }

    @SimpleFunction(description = "Check if the Rewarded Ad Is Loaded")
    public boolean IsAdLoaded() {
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitial = this.f161a;
        if (appLovinIncentivizedInterstitial == null || !appLovinIncentivizedInterstitial.isAdReadyToDisplay()) {
            return false;
        }
        return this.f161a.isAdReadyToDisplay();
    }

    @SimpleFunction(description = "Check if the Max Rewarded Ad Is Loaded")
    public boolean IsMaxAdLoaded() {
        MaxRewardedAd maxRewardedAd = this.f162a;
        if (maxRewardedAd == null) {
            return false;
        }
        return maxRewardedAd.isReady();
    }

    @SimpleFunction(description = "Load the Rewarded Ad in order to Show")
    public void LoadRewardedAd() {
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitialCreate = AppLovinIncentivizedInterstitial.create(this.f163a);
        this.f161a = appLovinIncentivizedInterstitialCreate;
        appLovinIncentivizedInterstitialCreate.preload(new AppLovinAdLoadListener() { // from class: com.google.appinventor.components.runtime.AppLovinRewardedAd.2
            public void adReceived(AppLovinAd appLovinAd) {
                AppLovinRewardedAd.this.AdLoaded();
            }

            public void failedToReceiveAd(int i) {
                AppLovinRewardedAd.this.AdFailedToLoad(i);
            }
        });
    }

    @SimpleFunction(description = "Show the ad after Loading")
    public void ShowRewardedAd() {
        AppLovinIncentivizedInterstitial appLovinIncentivizedInterstitial = this.f161a;
        if (appLovinIncentivizedInterstitial != null) {
            appLovinIncentivizedInterstitial.show(this.a, new AppLovinAdRewardListener() { // from class: com.google.appinventor.components.runtime.AppLovinRewardedAd.3
                public void userRewardVerified(AppLovinAd appLovinAd, java.util.Map<String, String> map) {
                    AppLovinRewardedAd.this.Rewarded(map.get("amount"));
                }

                public void userOverQuota(AppLovinAd appLovinAd, java.util.Map<String, String> map) {
                    AppLovinRewardedAd.this.UserOverQuota();
                }

                public void userRewardRejected(AppLovinAd appLovinAd, java.util.Map<String, String> map) {
                    AppLovinRewardedAd.this.RewardRejected();
                }

                public void validationRequestFailed(AppLovinAd appLovinAd, int i) {
                    AppLovinRewardedAd.this.ValidationFailed(i);
                }
            }, new AppLovinAdVideoPlaybackListener() { // from class: com.google.appinventor.components.runtime.AppLovinRewardedAd.4
                public void videoPlaybackBegan(AppLovinAd appLovinAd) {
                    AppLovinRewardedAd.this.AdStarted();
                }

                public void videoPlaybackEnded(AppLovinAd appLovinAd, double d, boolean z) {
                    AppLovinRewardedAd.this.AdEnded();
                }
            }, new AppLovinAdDisplayListener() { // from class: com.google.appinventor.components.runtime.AppLovinRewardedAd.5
                public void adDisplayed(AppLovinAd appLovinAd) {
                    AppLovinRewardedAd.this.AdDisplayed();
                }

                public void adHidden(AppLovinAd appLovinAd) {
                    AppLovinRewardedAd.this.AdHidden();
                }
            });
        } else {
            AdFailedToDisplay("Ad Not Loaded");
        }
    }

    @SimpleFunction(description = "Load An Rewarded Ad By Max")
    public void LoadMaxAd(String str) {
        enableMax();
        MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(str, this.f163a, this.a);
        this.f162a = maxRewardedAd;
        maxRewardedAd.setListener(new MaxRewardedAdListener() { // from class: com.google.appinventor.components.runtime.AppLovinRewardedAd.6
            public void onAdClicked(MaxAd maxAd) {
            }

            public void onRewardedVideoStarted(MaxAd maxAd) {
                AppLovinRewardedAd.this.AdStarted();
            }

            public void onRewardedVideoCompleted(MaxAd maxAd) {
                AppLovinRewardedAd.this.AdEnded();
            }

            public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
                AppLovinRewardedAd.this.Rewarded(String.valueOf(maxReward.getAmount()));
            }

            public void onAdLoaded(MaxAd maxAd) {
                AppLovinRewardedAd.this.AdLoaded();
            }

            public void onAdDisplayed(MaxAd maxAd) {
                AppLovinRewardedAd.this.AdDisplayed();
            }

            public void onAdHidden(MaxAd maxAd) {
                AppLovinRewardedAd.this.AdHidden();
            }

            public void onAdLoadFailed(String str2, MaxError maxError) {
                AppLovinRewardedAd.this.AdFailedToLoad(maxError.getCode());
            }

            public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
                AppLovinRewardedAd.this.AdFailedToDisplay(maxError.getMessage());
            }
        });
        this.f162a.loadAd();
    }

    @SimpleFunction(description = "Show An Rewarded Ad By Max")
    public void ShowMaxAd() {
        MaxRewardedAd maxRewardedAd = this.f162a;
        if (maxRewardedAd != null) {
            if (maxRewardedAd.isReady()) {
                this.f162a.showAd();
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

    @SimpleEvent(description = "Ad Failed To Load")
    public void AdFailedToLoad(int i) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", Integer.valueOf(i));
    }

    @SimpleEvent(description = "Ad Started")
    public void AdStarted() {
        EventDispatcher.dispatchEvent(this, "AdStarted", new Object[0]);
    }

    @SimpleEvent(description = "Ad Ended")
    public void AdEnded() {
        EventDispatcher.dispatchEvent(this, "AdEnded", new Object[0]);
    }

    @SimpleEvent(description = "Ad Dislayed")
    public void AdDisplayed() {
        EventDispatcher.dispatchEvent(this, "AdDisplayed", new Object[0]);
    }

    @SimpleEvent(description = "Ad Failed To Display")
    public void AdFailedToDisplay(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToDisplay", str);
    }

    @SimpleEvent(description = "Ad Hidden")
    public void AdHidden() {
        EventDispatcher.dispatchEvent(this, "AdHidden", new Object[0]);
    }

    @SimpleEvent(description = "Ad Rewarded")
    public void Rewarded(String str) {
        EventDispatcher.dispatchEvent(this, "Rewarded", str);
    }

    @SimpleEvent(description = "Ad Rejected")
    public void RewardRejected() {
        EventDispatcher.dispatchEvent(this, "RewardRejected", new Object[0]);
    }

    @SimpleEvent(description = "User is over quota. Limit set in dashboard")
    public void UserOverQuota() {
        EventDispatcher.dispatchEvent(this, "UserOverQuota", new Object[0]);
    }

    @SimpleEvent(description = "User Declined To View")
    @Deprecated
    public void UserDeclinedToView() {
        EventDispatcher.dispatchEvent(this, "UserDeclinedToView", new Object[0]);
    }

    @SimpleEvent(description = "Validation Failed")
    public void ValidationFailed(int i) {
        EventDispatcher.dispatchEvent(this, "ValidationFailed", Integer.valueOf(i));
    }
}
