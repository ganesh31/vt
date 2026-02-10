package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.AdmobAppOpenOrientation;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Admob App Open component for app monetization", iconName = "images/niotronAdmobAppOpen.png", nonVisible = true, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronAdmobAppOpen extends AndroidNonvisibleComponent {
    private static final String a = "AppOpenManager";
    private static final String b = "ca-app-pub-3940256099942544/3419835294";

    /* renamed from: a, reason: collision with other field name */
    private Context f831a;

    /* renamed from: a, reason: collision with other field name */
    private AppOpenAd f832a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f833a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f834b;
    private String c;

    public NiotronAdmobAppOpen(ComponentContainer componentContainer) {
        super(componentContainer.$form());
        this.f832a = null;
        this.c = "";
        this.f834b = true;
        this.f831a = componentContainer.$context();
    }

    @SimpleProperty
    @DesignerProperty
    public void AdUnitId(String str) {
        if (str != "") {
            this.c = str;
        } else {
            this.f833a = true;
        }
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = "boolean")
    public void TestMode(boolean z) {
        this.f833a = z;
    }

    @SimpleProperty
    public void Orientation(@Options(AdmobAppOpenOrientation.class) int i) {
        if (i == 0) {
            this.f834b = true;
        } else if (i == 1) {
            this.f834b = false;
        }
    }

    @SimpleFunction
    public void LoadAd() {
        AppOpenAd.load(this.f831a, this.f833a ? b : this.c, a(), this.f834b ? 1 : 2, new AppOpenAd.AppOpenAdLoadCallback() { // from class: com.google.appinventor.components.runtime.NiotronAdmobAppOpen.1
            public void onAdLoaded(AppOpenAd appOpenAd) {
                super.onAdLoaded(NiotronAdmobAppOpen.this.f832a);
                NiotronAdmobAppOpen.this.f832a = appOpenAd;
                NiotronAdmobAppOpen.this.AdLoaded();
            }

            public void onAdFailedToLoad(LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                NiotronAdmobAppOpen.this.AdFailedToLoad(loadAdError.getMessage());
            }
        });
    }

    @SimpleFunction
    public void ShowAd() {
        this.f832a.setFullScreenContentCallback(new FullScreenContentCallback() { // from class: com.google.appinventor.components.runtime.NiotronAdmobAppOpen.2
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                super.onAdFailedToShowFullScreenContent(adError);
                NiotronAdmobAppOpen.this.AdFailedToShowFullScreenContent(adError.getMessage());
            }

            public void onAdShowedFullScreenContent() {
                super.onAdShowedFullScreenContent();
                NiotronAdmobAppOpen.this.AdShowedFullScreenContent();
            }

            public void onAdDismissedFullScreenContent() {
                super.onAdDismissedFullScreenContent();
                NiotronAdmobAppOpen.this.AdDismissedFullScreenContent();
            }

            public void onAdImpression() {
                super.onAdImpression();
                NiotronAdmobAppOpen.this.AdImpression();
            }

            public void onAdClicked() {
                super.onAdClicked();
                NiotronAdmobAppOpen.this.AdClicked();
            }
        });
        this.f832a.show((Activity) this.f831a);
    }

    @SimpleEvent
    public void AdLoaded() {
        EventDispatcher.dispatchEvent(this, "AdLoaded", new Object[0]);
    }

    @SimpleEvent
    public void AdFailedToLoad(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", str);
    }

    @SimpleEvent
    public void AdFailedToShowFullScreenContent(String str) {
        EventDispatcher.dispatchEvent(this, "AdFailedToShowFullScreenContent", str);
    }

    @SimpleEvent
    public void AdShowedFullScreenContent() {
        EventDispatcher.dispatchEvent(this, "AdShowedFullScreenContent", new Object[0]);
    }

    @SimpleEvent
    public void AdDismissedFullScreenContent() {
        EventDispatcher.dispatchEvent(this, "AdDismissedFullScreenContent", new Object[0]);
    }

    @SimpleEvent
    public void AdImpression() {
        EventDispatcher.dispatchEvent(this, "AdImpression", new Object[0]);
    }

    @SimpleEvent
    public void AdClicked() {
        EventDispatcher.dispatchEvent(this, "AdClicked", new Object[0]);
    }

    private AdRequest a() {
        return new AdRequest.Builder().build();
    }
}
