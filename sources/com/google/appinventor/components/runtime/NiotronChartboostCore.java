package com.google.appinventor.components.runtime;

import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.Model.CBError;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;

@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Chartboost core component, this component is must required to use any chartboost ads component. <br> SDK Version: 8.3.0", iconName = "images/niotronChartboostCore.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "chartboost.jar, chartboost.aar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-basement.aar, play-services-basement.jar")
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronChartboostCore extends AndroidNonvisibleComponent {
    public String appId;
    public String appSignature;

    public NiotronChartboostCore(ComponentContainer componentContainer) {
        super(componentContainer.$form());
    }

    @SimpleProperty(description = "Set app id")
    @DesignerProperty(editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXT)
    public void AppId(String str) {
        this.appId = str;
        InitializeSDK();
    }

    @SimpleProperty(description = "Set app signature")
    @DesignerProperty(editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXT)
    public void AppSignature(String str) {
        this.appSignature = str;
        InitializeSDK();
    }

    public void InitializeSDK() {
        if (this.appSignature == null || this.appId == null) {
            return;
        }
        try {
            Chartboost.setDelegate(new ChartboostDelegate() { // from class: com.google.appinventor.components.runtime.NiotronChartboostCore.1
                public boolean shouldRequestInterstitial(String str) {
                    return super.shouldRequestInterstitial(str);
                }

                public boolean shouldDisplayInterstitial(String str) {
                    return super.shouldDisplayInterstitial(str);
                }

                public void didCacheInterstitial(String str) {
                    super.didCacheInterstitial(str);
                    NiotronChartboostCore.this.InterstitialAdCached(str);
                }

                public void didFailToLoadInterstitial(String str, CBError.CBImpressionError cBImpressionError) {
                    super.didFailToLoadInterstitial(str, cBImpressionError);
                    NiotronChartboostCore.this.InterstitialAdFailedToLoad(str, cBImpressionError.toString());
                }

                public void willDisplayInterstitial(String str) {
                    super.willDisplayInterstitial(str);
                }

                public void didDismissInterstitial(String str) {
                    super.didDismissInterstitial(str);
                    NiotronChartboostCore.this.InterstitialAdDismissed(str);
                }

                public void didCloseInterstitial(String str) {
                    super.didCloseInterstitial(str);
                    NiotronChartboostCore.this.InterstitialAdClosed(str);
                }

                public void didClickInterstitial(String str) {
                    super.didClickInterstitial(str);
                    NiotronChartboostCore.this.InterstitialAdClicked(str);
                }

                public void didCompleteInterstitial(String str) {
                    super.didCompleteInterstitial(str);
                    NiotronChartboostCore.this.InterstitialAdCompleted(str);
                }

                public void didDisplayInterstitial(String str) {
                    super.didDisplayInterstitial(str);
                    NiotronChartboostCore.this.InterstitialAdShown(str);
                }

                public boolean shouldRequestMoreApps(String str) {
                    return super.shouldRequestMoreApps(str);
                }

                public void didCacheMoreApps(String str) {
                    super.didCacheMoreApps(str);
                }

                public boolean shouldDisplayMoreApps(String str) {
                    return super.shouldDisplayMoreApps(str);
                }

                public void didFailToLoadMoreApps(String str, CBError.CBImpressionError cBImpressionError) {
                    super.didFailToLoadMoreApps(str, cBImpressionError);
                }

                public void didDismissMoreApps(String str) {
                    super.didDismissMoreApps(str);
                }

                public void didCloseMoreApps(String str) {
                    super.didCloseMoreApps(str);
                }

                public void didClickMoreApps(String str) {
                    super.didClickMoreApps(str);
                }

                public void didDisplayMoreApps(String str) {
                    super.didDisplayMoreApps(str);
                }

                public void didFailToRecordClick(String str, CBError.CBClickError cBClickError) {
                    super.didFailToRecordClick(str, cBClickError);
                }

                public boolean shouldDisplayRewardedVideo(String str) {
                    return super.shouldDisplayRewardedVideo(str);
                }

                public void didCacheRewardedVideo(String str) {
                    super.didCacheRewardedVideo(str);
                    NiotronChartboostCore.this.RewardedVideoCached(str);
                }

                public void didFailToLoadRewardedVideo(String str, CBError.CBImpressionError cBImpressionError) {
                    super.didFailToLoadRewardedVideo(str, cBImpressionError);
                    NiotronChartboostCore.this.RewardedVideoFailedToLoad(str, cBImpressionError.toString());
                }

                public void didDismissRewardedVideo(String str) {
                    super.didDismissRewardedVideo(str);
                    NiotronChartboostCore.this.RewardedVideoDismissed(str);
                }

                public void didCloseRewardedVideo(String str) {
                    super.didCloseRewardedVideo(str);
                    NiotronChartboostCore.this.RewardedVideoClosed(str);
                }

                public void didClickRewardedVideo(String str) {
                    super.didClickRewardedVideo(str);
                    NiotronChartboostCore.this.RewardedVideoClicked(str);
                }

                public void didCompleteRewardedVideo(String str, int i) {
                    super.didCompleteRewardedVideo(str, i);
                    NiotronChartboostCore.this.RewardedVideoCompleted(str, i);
                }

                public void didDisplayRewardedVideo(String str) {
                    super.didDisplayRewardedVideo(str);
                    NiotronChartboostCore.this.RewardedVideoShown(str);
                }

                public void willDisplayVideo(String str) {
                    super.willDisplayVideo(str);
                }

                public void didCacheInPlay(String str) {
                    super.didCacheInPlay(str);
                }

                public void didFailToLoadInPlay(String str, CBError.CBImpressionError cBImpressionError) {
                    super.didFailToLoadInPlay(str, cBImpressionError);
                }

                public void didInitialize() {
                    super.didInitialize();
                    NiotronChartboostCore.this.SDKInitialized();
                }
            });
            Chartboost.startWithAppId(this.form.$context().getApplicationContext(), this.appId, this.appSignature);
        } catch (Exception e) {
            InitializeFailed(e.toString());
        }
    }

    @SimpleEvent(description = "Interstitial ad dismissed")
    public void InterstitialAdDismissed(String str) {
        EventDispatcher.dispatchEvent(this, "InterstitialAdDismissed", str);
    }

    @SimpleEvent(description = "Interstitial ad closed")
    public void InterstitialAdClosed(String str) {
        EventDispatcher.dispatchEvent(this, "InterstitialAdClosed", str);
    }

    @SimpleEvent(description = "Interstitial ad closed")
    public void InterstitialAdClicked(String str) {
        EventDispatcher.dispatchEvent(this, "InterstitialAdClicked", str);
    }

    @SimpleEvent(description = "Interstitial ad completed")
    public void InterstitialAdCompleted(String str) {
        EventDispatcher.dispatchEvent(this, "InterstitialAdCompleted", str);
    }

    @SimpleEvent(description = "Interstitial ad shown")
    public void InterstitialAdShown(String str) {
        EventDispatcher.dispatchEvent(this, "InterstitialAdShown", str);
    }

    @SimpleEvent(description = "Interstitial ad cached")
    public void InterstitialAdCached(String str) {
        EventDispatcher.dispatchEvent(this, "InterstitialAdCached", str);
    }

    @SimpleEvent(description = "Rewarded video closed")
    public void RewardedVideoClosed(String str) {
        EventDispatcher.dispatchEvent(this, "RewardedVideoClosed", str);
    }

    @SimpleEvent(description = "Rewarded video closed")
    public void RewardedVideoClicked(String str) {
        EventDispatcher.dispatchEvent(this, "RewardedVideoClicked", str);
    }

    @SimpleEvent(description = "Rewarded video shown")
    public void RewardedVideoShown(String str) {
        EventDispatcher.dispatchEvent(this, "RewardedVideoShown", str);
    }

    @SimpleEvent(description = "Rewarded video completed")
    public void RewardedVideoCompleted(String str, int i) {
        EventDispatcher.dispatchEvent(this, "RewardedVideoCompleted", str, Integer.valueOf(i));
    }

    @SimpleEvent(description = "Rewarded video dismissed")
    public void RewardedVideoDismissed(String str) {
        EventDispatcher.dispatchEvent(this, "RewardedVideoDismissed", str);
    }

    @SimpleEvent(description = "Rewarded video cached")
    public void RewardedVideoCached(String str) {
        EventDispatcher.dispatchEvent(this, "RewardedVideoCached", str);
    }

    @SimpleEvent(description = "Rewarded video failed to load")
    public void RewardedVideoFailedToLoad(String str, String str2) {
        EventDispatcher.dispatchEvent(this, "RewardedVideoFailedToLoad", str, str2);
    }

    @SimpleEvent(description = "Interstitial ad failed to laod")
    public void InterstitialAdFailedToLoad(String str, String str2) {
        EventDispatcher.dispatchEvent(this, "InterstitialAdFailedToLoad", str, str2);
    }

    @SimpleEvent(description = "SDK initialized")
    public void SDKInitialized() {
        EventDispatcher.dispatchEvent(this, "SDKInitialized", new Object[0]);
    }

    @SimpleEvent(description = "Initialization failed")
    public void InitializeFailed(String str) {
        EventDispatcher.dispatchEvent(this, "InitializeFailed", str);
    }

    @SimpleFunction(description = "Check if SDK started")
    public boolean IsSDKStarted() {
        return Chartboost.isSdkStarted();
    }
}
