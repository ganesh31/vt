package com.google.appinventor.components.runtime;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.NativeBannerAdView;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesAssets;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.FacebookNativeBannerSize;

@SimpleObject
@UsesAssets(fileNames = DynamicLoaderFactory.AUDIENCE_NETWORK_DEX)
@UsesPermissions(permissionNames = "android.permission.INTERNET, android.permission.ACCESS_NETWORK_STATE, com.google.android.gms.permission.AD_ID")
@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "The Native Ad allows you to build a customized experience for the ads you show in your app. <br> SDK Version: 6.14.0", iconName = "images/facebookNativeBanner.png", nonVisible = false, version = 2)
@UsesLibraries(libraries = "audience-network-sdk.aar, audience-network-sdk.jar, play-services-basement.aar, play-services-basement.jar")
/* loaded from: classes.dex */
public final class FacebookNativeBanner extends AndroidViewComponent {
    private Context a;

    /* renamed from: a, reason: collision with other field name */
    private FrameLayout f393a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f394a;

    public FacebookNativeBanner(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f394a = false;
        this.a = componentContainer.$context();
        this.f393a = new FrameLayout(this.a);
        componentContainer.$add(this);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f393a;
    }

    @SimpleProperty(description = "Test Mode")
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void TestMode(boolean z) {
        this.f394a = z;
    }

    @SimpleProperty(description = "Test Mode")
    public boolean TestMode() {
        return this.f394a;
    }

    @SimpleFunction(description = "Loads native banner ad with given placement id, ad size and other params")
    public void LoadAd(String str, final String str2, final String str3, final String str4, final String str5, final String str6, @Options(FacebookNativeBannerSize.class) Object obj) {
        String str7;
        final NativeBannerAdView.Type typeA = a(obj);
        Context context = this.a;
        if (this.f394a) {
            str7 = "IMG_16_9_APP_INSTALL#" + str;
        } else {
            str7 = str;
        }
        final NativeBannerAd nativeBannerAd = new NativeBannerAd(context, str7);
        nativeBannerAd.loadAd(nativeBannerAd.buildLoadAdConfig().withAdListener(new NativeAdListener() { // from class: com.google.appinventor.components.runtime.FacebookNativeBanner.1
            @Override // com.facebook.ads.NativeAdListener
            public void onMediaDownloaded(Ad ad) {
                FacebookNativeBanner.this.MediaDownloaded();
            }

            @Override // com.facebook.ads.AdListener
            public void onError(Ad ad, AdError adError) {
                FacebookNativeBanner.this.ErrorOccurred(adError.getErrorMessage());
            }

            @Override // com.facebook.ads.AdListener
            public void onAdLoaded(Ad ad) {
                try {
                    View viewRender = NativeBannerAdView.render(FacebookNativeBanner.this.a, nativeBannerAd, typeA, new NativeAdViewAttributes().setBackgroundColor(Color.parseColor(str2)).setTitleTextColor(Color.parseColor(str3)).setDescriptionTextColor(Color.parseColor(str4)).setButtonColor(Color.parseColor(str5)).setButtonTextColor(Color.parseColor(str6)));
                    FacebookNativeBanner.this.f393a.removeAllViews();
                    FacebookNativeBanner.this.f393a.addView(viewRender, 0);
                } catch (Exception unused) {
                    Toast.makeText(FacebookNativeBanner.this.a, "Invalid hex value given in Load Ad Block", 0).show();
                }
            }

            @Override // com.facebook.ads.AdListener
            public void onAdClicked(Ad ad) {
                FacebookNativeBanner.this.AdClicked();
            }

            @Override // com.facebook.ads.AdListener
            public void onLoggingImpression(Ad ad) {
                FacebookNativeBanner.this.AdImpressionLogged();
            }
        }).build());
    }

    @SimpleProperty
    @Deprecated
    public Object AdSizeHeight50() {
        return NativeBannerAdView.Type.HEIGHT_50;
    }

    @SimpleProperty
    @Deprecated
    public Object AdSizeHeight100() {
        return NativeBannerAdView.Type.HEIGHT_100;
    }

    @SimpleProperty
    @Deprecated
    public Object AdSizeHeight120() {
        return NativeBannerAdView.Type.HEIGHT_120;
    }

    private NativeBannerAdView.Type a(Object obj) {
        try {
            if (obj instanceof NativeBannerAdView.Type) {
                return (NativeBannerAdView.Type) obj;
            }
            if (obj.toString().equalsIgnoreCase(FacebookNativeBannerSize.AdSizeHeight50.toString())) {
                return NativeBannerAdView.Type.HEIGHT_50;
            }
            if (obj.toString().equalsIgnoreCase(FacebookNativeBannerSize.AdSizeHeight100.toString())) {
                return NativeBannerAdView.Type.HEIGHT_100;
            }
            if (obj.toString().equalsIgnoreCase(FacebookNativeBannerSize.AdSizeHeight120.toString())) {
                return NativeBannerAdView.Type.HEIGHT_120;
            }
            ErrorOccurred("Wrong AdSize, Loading \"Banner\" size as default");
            return NativeBannerAdView.Type.HEIGHT_50;
        } catch (Exception unused) {
            ErrorOccurred("Wrong AdSize, Loading \"Banner\" size as default");
            return NativeBannerAdView.Type.HEIGHT_50;
        }
    }

    @SimpleEvent(description = "Media Downloaded")
    public void MediaDownloaded() {
        EventDispatcher.dispatchEvent(this, "MediaDownloaded", new Object[0]);
    }

    @SimpleEvent(description = "Some Error Occurred")
    public void ErrorOccurred(String str) {
        EventDispatcher.dispatchEvent(this, "ErrorOccurred", str);
    }

    @SimpleEvent(description = "Ad was Clicked")
    public void AdClicked() {
        EventDispatcher.dispatchEvent(this, "AdClicked", new Object[0]);
    }

    @SimpleEvent(description = "Ad Impression Logged")
    public void AdImpressionLogged() {
        EventDispatcher.dispatchEvent(this, "AdImpressionLogged", new Object[0]);
    }
}
