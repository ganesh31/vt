package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdOptions;
import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.AdColonyZone;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.common.AdcolonyBannerSize;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Banner ad component for adcolony ads. <br> SDK Version: 4.8.0", iconName = "images/niotronAdcolonyBanner.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronAdcolonyBanner extends AndroidViewComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f824a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f825a;

    /* renamed from: a, reason: collision with other field name */
    private AdColonyAdOptions f826a;

    /* renamed from: a, reason: collision with other field name */
    private AdColonyAdViewListener f827a;

    /* renamed from: a, reason: collision with other field name */
    private ComponentContainer f828a;

    public NiotronAdcolonyBanner(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f826a = new AdColonyAdOptions();
        this.f828a = componentContainer;
        this.f824a = componentContainer.$context();
        this.a = componentContainer.$context();
        this.f825a = new android.widget.LinearLayout(componentContainer.$context());
        componentContainer.$add(this);
        this.f827a = new AdColonyAdViewListener() { // from class: com.google.appinventor.components.runtime.NiotronAdcolonyBanner.1
            public void onOpened(AdColonyAdView adColonyAdView) {
                super.onOpened(adColonyAdView);
                NiotronAdcolonyBanner.this.Opened();
            }

            public void onClosed(AdColonyAdView adColonyAdView) {
                super.onClosed(adColonyAdView);
                NiotronAdcolonyBanner.this.Closed();
            }

            public void onLeftApplication(AdColonyAdView adColonyAdView) {
                super.onLeftApplication(adColonyAdView);
                NiotronAdcolonyBanner.this.LeftApplication();
            }

            public void onClicked(AdColonyAdView adColonyAdView) {
                super.onClicked(adColonyAdView);
                NiotronAdcolonyBanner.this.Clicked();
            }

            public void onRequestNotFilled(AdColonyZone adColonyZone) {
                super.onRequestNotFilled(adColonyZone);
                NiotronAdcolonyBanner.this.RequestNotFilled();
            }

            public void onRequestFilled(AdColonyAdView adColonyAdView) {
                NiotronAdcolonyBanner.this.f825a.removeAllViews();
                NiotronAdcolonyBanner.this.f825a.addView(adColonyAdView);
                NiotronAdcolonyBanner.this.RequestFilled();
            }
        };
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f825a;
    }

    @SimpleFunction(description = "Loads the banner ad")
    public void LoadBannerAd(String str, @Options(AdcolonyBannerSize.class) int i) {
        AdColonyAdSize adColonyAdSize;
        if (i == 1) {
            adColonyAdSize = AdColonyAdSize.BANNER;
        } else if (i == 2) {
            adColonyAdSize = AdColonyAdSize.MEDIUM_RECTANGLE;
        } else if (i == 3) {
            adColonyAdSize = AdColonyAdSize.LEADERBOARD;
        } else {
            adColonyAdSize = AdColonyAdSize.SKYSCRAPER;
        }
        AdColony.requestAdView(str, this.f827a, adColonyAdSize, this.f826a);
    }

    @SimpleEvent(description = "Request filled")
    public void RequestFilled() {
        EventDispatcher.dispatchEvent(this, "RequestFilled", new Object[0]);
    }

    @SimpleEvent(description = "Request not filled")
    public void RequestNotFilled() {
        EventDispatcher.dispatchEvent(this, "RequestNotFilled", new Object[0]);
    }

    @SimpleEvent(description = "Ad opened")
    public void Opened() {
        EventDispatcher.dispatchEvent(this, "Opened", new Object[0]);
    }

    @SimpleEvent(description = "Ad closed")
    public void Closed() {
        EventDispatcher.dispatchEvent(this, "Closed", new Object[0]);
    }

    @SimpleEvent(description = "Ad clicked")
    public void Clicked() {
        EventDispatcher.dispatchEvent(this, "Clicked", new Object[0]);
    }

    @SimpleEvent(description = "Ad left application")
    public void LeftApplication() {
        EventDispatcher.dispatchEvent(this, "LeftApplication", new Object[0]);
    }
}
