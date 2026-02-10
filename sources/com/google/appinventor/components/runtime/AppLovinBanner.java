package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ApplovinBannerSize;
import com.google.appinventor.components.common.ComponentCategory;

@SimpleObject
@UsesPermissions(permissionNames = "android.permission.INTERNET, android.permission.ACCESS_NETWORK_STATE, com.google.android.gms.permission.AD_ID, android.permission.ACCESS_WIFI_STATE, com.applovin.array.apphub.permission.BIND_APPHUB_SERVICE")
@DesignerComponent(androidMinSdk = 16, category = ComponentCategory.MONETIZATION, description = "Banner Ad is a Small Rectangle Ad either on the top or bottom of the screen. It is a perfect Ad Type for beginners to earn money without disturbing the users. <br> SDK Version: 11.9.0", iconName = "images/appLovinBanner.png", nonVisible = false, version = 2)
@UsesLibraries(libraries = "applovin-sdk.aar, applovin-sdk.jar, play-services-ads-identifier.aar, play-services-ads-identifier.jar, play-services-base.aar, play-services-base.jar, play-services-basement.aar, play-services-basement.jar, play-services-tasks.aar, play-services-tasks.jar")
/* loaded from: classes.dex */
public final class AppLovinBanner extends AndroidViewComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private FrameLayout f146a;

    /* renamed from: a, reason: collision with other field name */
    private AppLovinSdk f147a;

    /* renamed from: a, reason: collision with other field name */
    private String f148a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f149a;
    private boolean b;
    private boolean c;
    private boolean d;

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(userVisible = false)
    public int Height() {
        return 0;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(userVisible = false)
    public void Height(int i) {
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(userVisible = false)
    public void HeightPercent(int i) {
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(userVisible = false)
    public int Width() {
        return 0;
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(userVisible = false)
    public void Width(int i) {
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty(userVisible = false)
    public void WidthPercent(int i) {
    }

    public AppLovinBanner(ComponentContainer componentContainer) {
        super(componentContainer);
        this.c = false;
        this.d = false;
        this.a = componentContainer.$context();
        this.f146a = new FrameLayout(this.a);
        componentContainer.$add(this);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f146a;
    }

    public void enableMax() {
        if (this.d) {
            return;
        }
        this.f147a.setMediationProvider("max");
        this.d = true;
    }

    @SimpleProperty(description = "AppLovin Sdk Key")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void SdkKey(String str) {
        this.f148a = str;
        AppLovinSdk appLovinSdk = AppLovinSdk.getInstance(str, new AppLovinSdkSettings(this.a), this.a);
        this.f147a = appLovinSdk;
        appLovinSdk.initializeSdk(new AppLovinSdk.SdkInitializationListener() { // from class: com.google.appinventor.components.runtime.AppLovinBanner.1
            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                AppLovinBanner.this.f147a.getSettings().setMuted(AppLovinBanner.this.c);
                AppLovinBanner.this.SdkInitialized();
            }
        });
    }

    @SimpleProperty(description = "AppLovin Sdk Key")
    public String SdkKey() {
        return this.f148a;
    }

    @SimpleProperty(description = "GDPR. Consent of the User")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void Consent(boolean z) {
        this.f149a = z;
        AppLovinPrivacySettings.setHasUserConsent(z, this.a);
    }

    @SimpleProperty(description = "Consent of the User")
    public boolean Consent() {
        return this.f149a;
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
        AppLovinSdk appLovinSdk = this.f147a;
        if (appLovinSdk != null) {
            appLovinSdk.getSettings().setMuted(z);
        }
    }

    @SimpleProperty(description = "Start Ads Muted")
    public boolean Muted() {
        return this.c;
    }

    @SimpleProperty(description = "AdSize for the BannerAd")
    @Deprecated
    public Object StandardBanner() {
        return AppLovinAdSize.BANNER;
    }

    @SimpleProperty(description = "AdSize for the BannerAd")
    @Deprecated
    public Object LeaderBanner() {
        return AppLovinAdSize.LEADER;
    }

    @SimpleProperty(description = "AdSize for the BannerAd")
    @Deprecated
    public Object MRECBanner() {
        return AppLovinAdSize.MREC;
    }

    @SimpleFunction(description = "Load a BannerAd")
    public void LoadBannerAd(@Options(ApplovinBannerSize.class) Object obj) {
        AppLovinAdSize appLovinAdSizeM25a = m25a(obj);
        if (appLovinAdSizeM25a instanceof AppLovinAdSize) {
            View appLovinAdView = new AppLovinAdView(this.f147a, appLovinAdSizeM25a, this.a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            this.f146a.removeAllViews();
            this.f146a.addView(appLovinAdView, 0, layoutParams);
            appLovinAdView.setAdLoadListener(new AppLovinAdLoadListener() { // from class: com.google.appinventor.components.runtime.AppLovinBanner.2
                public void adReceived(AppLovinAd appLovinAd) {
                    AppLovinBanner.this.AdLoaded();
                }

                public void failedToReceiveAd(int i) {
                    AppLovinBanner.this.AdFailedToLoad(i);
                }
            });
            appLovinAdView.setAdDisplayListener(new AppLovinAdDisplayListener() { // from class: com.google.appinventor.components.runtime.AppLovinBanner.3
                public void adDisplayed(AppLovinAd appLovinAd) {
                    AppLovinBanner.this.AdDisplayed();
                }

                public void adHidden(AppLovinAd appLovinAd) {
                    AppLovinBanner.this.AdHidden();
                }
            });
            appLovinAdView.setAdClickListener(new AppLovinAdClickListener() { // from class: com.google.appinventor.components.runtime.AppLovinBanner.4
                public void adClicked(AppLovinAd appLovinAd) {
                    AppLovinBanner.this.AdClicked();
                }
            });
            appLovinAdView.setAdViewEventListener(new AppLovinAdViewEventListener() { // from class: com.google.appinventor.components.runtime.AppLovinBanner.5
                public void adOpenedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView2) {
                    AppLovinBanner.this.AdOpened();
                }

                public void adClosedFullscreen(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView2) {
                    AppLovinBanner.this.AdClosed();
                }

                public void adLeftApplication(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView2) {
                    AppLovinBanner.this.AdLeftApplication();
                }

                public void adFailedToDisplay(AppLovinAd appLovinAd, AppLovinAdView appLovinAdView2, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
                    AppLovinBanner.this.AdFailedToDisplay(appLovinAdViewDisplayErrorCode.toString());
                }
            });
            appLovinAdView.loadNextAd();
            return;
        }
        AdFailedToDisplay("Wrong AdSize");
    }

    @SimpleFunction(description = "Load Max Banner Ad")
    public void LoadMaxAd(String str, @Options(ApplovinBannerSize.class) Object obj) {
        enableMax();
        MaxAdFormat maxAdFormatA = a(obj);
        if (maxAdFormatA instanceof MaxAdFormat) {
            View maxAdView = new MaxAdView(str, maxAdFormatA, this.f147a, this.a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, px(maxAdFormatA.getSize().getHeight()));
            this.f146a.removeAllViews();
            this.f146a.addView(maxAdView, 0, layoutParams);
            maxAdView.setBackgroundColor(-1);
            maxAdView.setListener(new MaxAdViewAdListener() { // from class: com.google.appinventor.components.runtime.AppLovinBanner.6
                public void onAdDisplayed(MaxAd maxAd) {
                }

                public void onAdHidden(MaxAd maxAd) {
                }

                public void onAdExpanded(MaxAd maxAd) {
                    AppLovinBanner.this.AdOpened();
                }

                public void onAdCollapsed(MaxAd maxAd) {
                    AppLovinBanner.this.AdClosed();
                }

                public void onAdLoaded(MaxAd maxAd) {
                    AppLovinBanner.this.AdLoaded();
                }

                public void onAdClicked(MaxAd maxAd) {
                    AppLovinBanner.this.AdClicked();
                }

                public void onAdLoadFailed(String str2, MaxError maxError) {
                    AppLovinBanner.this.AdFailedToLoad(maxError.getCode());
                }

                public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
                    AppLovinBanner.this.AdFailedToDisplay(maxError.getMessage());
                }
            });
            maxAdView.loadAd();
            return;
        }
        AdFailedToDisplay("Wrong AdSize");
    }

    /* renamed from: a, reason: collision with other method in class */
    private AppLovinAdSize m25a(Object obj) {
        try {
            if (obj instanceof AppLovinAdSize) {
                return (AppLovinAdSize) obj;
            }
            if (obj.toString().equalsIgnoreCase(ApplovinBannerSize.StandardBanner.toString())) {
                return AppLovinAdSize.BANNER;
            }
            if (obj.toString().equalsIgnoreCase(ApplovinBannerSize.LeaderBanner.toString())) {
                return AppLovinAdSize.LEADER;
            }
            if (obj.toString().equalsIgnoreCase(ApplovinBannerSize.MRECBanner.toString())) {
                return AppLovinAdSize.MREC;
            }
            AdFailedToDisplay("Wrong AdSize, Loading \"Banner\" size as default");
            return AppLovinAdSize.BANNER;
        } catch (Exception unused) {
            AdFailedToDisplay("Wrong AdSize, Loading \"Banner\" size as default");
            return AppLovinAdSize.BANNER;
        }
    }

    private MaxAdFormat a(Object obj) {
        try {
            if (obj.toString().equalsIgnoreCase(ApplovinBannerSize.StandardBanner.toString())) {
                return MaxAdFormat.BANNER;
            }
            if (obj.toString().equalsIgnoreCase(ApplovinBannerSize.LeaderBanner.toString())) {
                return MaxAdFormat.LEADER;
            }
            if (obj.toString().equalsIgnoreCase(ApplovinBannerSize.MRECBanner.toString())) {
                return MaxAdFormat.MREC;
            }
            AdFailedToDisplay("Wrong AdSize, Loading \"Banner\" size as default");
            return MaxAdFormat.BANNER;
        } catch (Exception unused) {
            AdFailedToDisplay("Wrong AdSize, Loading \"Banner\" size as default");
            return MaxAdFormat.BANNER;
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

    @SimpleEvent(description = "Ad Opened Full Screen")
    public void AdOpened() {
        EventDispatcher.dispatchEvent(this, "AdOpened", new Object[0]);
    }

    @SimpleEvent(description = "Ad Closed Full Screen")
    public void AdClosed() {
        EventDispatcher.dispatchEvent(this, "AdClosed", new Object[0]);
    }

    @SimpleEvent(description = "Ad Left Application due to users Click")
    public void AdLeftApplication() {
        EventDispatcher.dispatchEvent(this, "AdLeftApplication", new Object[0]);
    }

    @SimpleEvent(description = "Ad Failed to Display")
    public void AdFailedToDisplay(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToDisplay", str);
    }
}
