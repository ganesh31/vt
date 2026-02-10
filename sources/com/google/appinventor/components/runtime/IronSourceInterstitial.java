package com.google.appinventor.components.runtime;

import android.app.Activity;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.InterstitialListener;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET, android.permission.ACCESS_NETWORK_STATE")
@DesignerComponent(androidMinSdk = 14, category = ComponentCategory.MONETIZATION, description = "The ironSource Interstitial is a full-screen ad unit, usually served at natural transition points during the app lifecycle. We support both static and video interstitials. <br> SDK Version: 7.3.0.1", iconName = "images/ironSourceInterstitial.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "mediationsdk.aar, mediationsdk.jar, kotlin-stdlib.jar, kotlin-stdlib-common.jar, jetbrains-annotations.jar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-basement.aar, play-services-basement.jar")
/* loaded from: classes.dex */
public final class IronSourceInterstitial extends AndroidNonvisibleComponent implements OnPauseListener, OnResumeListener {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private String f640a;

    public IronSourceInterstitial(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.a = componentContainer.$context();
        IronSource.setInterstitialListener(new InterstitialListener() { // from class: com.google.appinventor.components.runtime.IronSourceInterstitial.1
            public void onInterstitialAdReady() {
                IronSourceInterstitial.this.AdLoaded();
            }

            public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
                IronSourceInterstitial.this.AdFailedToLoad(ironSourceError.getErrorMessage());
            }

            public void onInterstitialAdOpened() {
                IronSourceInterstitial.this.AdOpened();
            }

            public void onInterstitialAdClosed() {
                IronSourceInterstitial.this.AdClosed();
            }

            public void onInterstitialAdShowSucceeded() {
                IronSourceInterstitial.this.AdDisplayed();
            }

            public void onInterstitialAdShowFailed(IronSourceError ironSourceError) {
                IronSourceInterstitial.this.AdFailedToDisplay(ironSourceError.getErrorMessage());
            }

            public void onInterstitialAdClicked() {
                IronSourceInterstitial.this.AdClicked();
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        IronSource.onPause(this.a);
    }

    @Override // com.google.appinventor.components.runtime.OnResumeListener
    public void onResume() {
        IronSource.onResume(this.a);
    }

    @SimpleProperty(description = "IronSource Interstitial AppKey")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void AppKey(String str) {
        this.f640a = str;
        IronSource.init(this.a, str, new IronSource.AD_UNIT[]{IronSource.AD_UNIT.INTERSTITIAL});
    }

    @SimpleProperty(description = "Ironsource AppKey")
    public String AppKey() {
        return this.f640a;
    }

    @SimpleFunction(description = "Only to Validate if the Integration was Successful")
    public void ValidateIntegration() {
        IntegrationHelper.validateIntegration(this.a);
    }

    @SimpleFunction(description = "Check if Interstitial Ad Is Loaded")
    public boolean IsAdLoaded() {
        return IronSource.isInterstitialReady();
    }

    @SimpleFunction(description = "Load an Interstitial Ad")
    public void LoadAd() {
        IronSource.loadInterstitial();
    }

    @SimpleFunction(description = "Show an Interstitial Ad")
    public void ShowAd() {
        IronSource.showInterstitial();
    }

    @SimpleFunction(description = "Show an Interstitial Ad with a placement name")
    public void ShowAdWithPlacement(String str) {
        IronSource.showInterstitial(str);
    }

    @SimpleEvent(description = "Ad Loaded")
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleEvent(description = "Ad Failed To Load")
    public void AdFailedToLoad(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", str);
    }

    @SimpleEvent(description = "Ad Displayed")
    public void AdDisplayed() {
        EventDispatcher.dispatchEvent(this, "AdDisplayed", new Object[0]);
    }

    @SimpleEvent(description = "Ad Failed To Display")
    public void AdFailedToDisplay(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToDisplay", str);
    }

    @SimpleEvent(description = "Ad Opened")
    public void AdOpened() {
        EventDispatcher.dispatchEvent(this, "AdOpened", new Object[0]);
    }

    @SimpleEvent(description = "Ad Closed")
    public void AdClosed() {
        EventDispatcher.dispatchEvent(this, "AdClosed", new Object[0]);
    }

    @SimpleEvent(description = "Ad Clicked")
    public void AdClicked() {
        EventDispatcher.dispatchEvent(this, "AdClicked", new Object[0]);
    }
}
