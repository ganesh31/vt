package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.VungleBannerSize;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Banners;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.error.VungleException;

@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Vungle ads banner component. <br> SDK Version: 6.12.0", iconName = "images/niotronVungleBanner.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronVungleBanner extends AndroidViewComponent {
    private Activity a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1291a;

    /* renamed from: a, reason: collision with other field name */
    private android.widget.LinearLayout f1292a;

    /* renamed from: a, reason: collision with other field name */
    private String f1293a;

    public NiotronVungleBanner(ComponentContainer componentContainer) {
        super(componentContainer);
        this.f1293a = "";
        Activity activity$context = componentContainer.$context();
        this.f1291a = activity$context;
        this.a = activity$context;
        this.f1292a = new android.widget.LinearLayout(this.f1291a);
        componentContainer.$add(this);
    }

    @SimpleProperty(description = "Your Vungle Ads Placement Id")
    @DesignerProperty(defaultValue = "", editorType = "string")
    public void PlacementId(String str) {
        this.f1293a = str;
    }

    @SimpleFunction
    public void LoadAd(@Options(VungleBannerSize.class) int i) {
        AdConfig.AdSize adSize;
        if (i == 0) {
            adSize = AdConfig.AdSize.BANNER;
        } else if (i == 1) {
            adSize = AdConfig.AdSize.BANNER_SHORT;
        } else {
            adSize = AdConfig.AdSize.BANNER_LEADERBOARD;
        }
        Banners.loadBanner(this.f1293a, adSize, new LoadAdCallback() { // from class: com.google.appinventor.components.runtime.NiotronVungleBanner.1
            public void onAdLoad(String str) {
                NiotronVungleBanner.this.AdLoaded(str);
            }

            public void onError(String str, VungleException vungleException) {
                NiotronVungleBanner.this.AdFailedToLoad(str, vungleException.toString());
            }
        });
    }

    @SimpleFunction
    public void PlayAd(@Options(VungleBannerSize.class) int i) {
        AdConfig.AdSize adSize;
        if (i == 0) {
            adSize = AdConfig.AdSize.BANNER;
        } else if (i == 1) {
            adSize = AdConfig.AdSize.BANNER_SHORT;
        } else {
            adSize = AdConfig.AdSize.BANNER_LEADERBOARD;
        }
        if (Banners.canPlayAd(this.f1293a, adSize)) {
            View banner = Banners.getBanner(this.f1293a, adSize, new PlayAdCallback() { // from class: com.google.appinventor.components.runtime.NiotronVungleBanner.2
                public void creativeId(String str) {
                }

                public void onAdEnd(String str, boolean z, boolean z2) {
                }

                public void onAdRewarded(String str) {
                }

                public void onAdStart(String str) {
                    NiotronVungleBanner.this.AdStarted(str);
                }

                public void onAdViewed(String str) {
                    NiotronVungleBanner.this.AdViewed(str);
                }

                public void onAdEnd(String str) {
                    NiotronVungleBanner.this.AdEnded(str);
                }

                public void onAdClick(String str) {
                    NiotronVungleBanner.this.AdClicked(str);
                }

                public void onAdLeftApplication(String str) {
                    NiotronVungleBanner.this.AdLeftApplication(str);
                }

                public void onError(String str, VungleException vungleException) {
                    NiotronVungleBanner.this.AdFailedToPlay(str, vungleException.toString());
                }
            });
            this.f1292a.removeAllViews();
            this.f1292a.addView(banner);
        }
    }

    @SimpleEvent
    public void AdLeftApplication(String str) {
        EventDispatcher.dispatchEvent(this, "AdLeftApplication", str);
    }

    @SimpleEvent
    public void AdClicked(String str) {
        EventDispatcher.dispatchEvent(this, "AdClicked", str);
    }

    @SimpleEvent
    public void AdViewed(String str) {
        EventDispatcher.dispatchEvent(this, "AdViewed", str);
    }

    @SimpleEvent
    public void AdFailedToLoad(String str, String str2) {
        EventDispatcher.dispatchEvent(this, "AdFailedToLoad", str, str2);
    }

    @SimpleEvent
    public void AdFailedToPlay(String str, String str2) {
        EventDispatcher.dispatchEvent(this, "AdFailedToPlay", str, str2);
    }

    @SimpleEvent
    public void AdLoaded(String str) {
        EventDispatcher.dispatchEvent(this, "AdLoaded", str);
    }

    @SimpleEvent
    public void AdStarted(String str) {
        EventDispatcher.dispatchEvent(this, "AdStarted", str);
    }

    @SimpleEvent
    public void AdEnded(String str) {
        EventDispatcher.dispatchEvent(this, "AdEnded", str);
    }

    @SimpleFunction
    public boolean CanPlayAd(@Options(VungleBannerSize.class) int i) {
        AdConfig.AdSize adSize;
        if (i == 0) {
            adSize = AdConfig.AdSize.BANNER;
        } else if (i == 1) {
            adSize = AdConfig.AdSize.BANNER_SHORT;
        } else {
            adSize = AdConfig.AdSize.BANNER_LEADERBOARD;
        }
        return Banners.canPlayAd(this.f1293a, adSize);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.f1292a;
    }
}
