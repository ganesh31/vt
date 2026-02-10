package com.google.appinventor.components.runtime;

import android.content.Context;
import android.view.View;
import com.chartboost.sdk.Banner.BannerSize;
import com.chartboost.sdk.ChartboostBanner;
import com.chartboost.sdk.ChartboostBannerListener;
import com.chartboost.sdk.Events.ChartboostCacheError;
import com.chartboost.sdk.Events.ChartboostCacheEvent;
import com.chartboost.sdk.Events.ChartboostClickError;
import com.chartboost.sdk.Events.ChartboostClickEvent;
import com.chartboost.sdk.Events.ChartboostShowError;
import com.chartboost.sdk.Events.ChartboostShowEvent;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.Options;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.common.ChartboostBannerSize;
import com.google.appinventor.components.common.ComponentCategory;

@DesignerComponent(category = ComponentCategory.MONETIZATION, description = "Chartboost ads banner component. <br> SDK Version: 8.3.0", iconName = "images/niotronChartboostBanner.png", nonVisible = false, version = 1)
@SimpleObject
/* loaded from: classes.dex */
public final class NiotronChartboostBanner extends AndroidViewComponent {
    public Context context;
    public android.widget.LinearLayout viewGroup;

    public NiotronChartboostBanner(ComponentContainer componentContainer) {
        super(componentContainer);
        this.context = componentContainer.$context();
        this.viewGroup = new android.widget.LinearLayout(this.context);
        componentContainer.$add(this);
    }

    @SimpleFunction(description = "Load ad")
    public void LoadBanner(String str, @Options(ChartboostBannerSize.class) int i) {
        BannerSize bannerSize;
        if (i == 1) {
            bannerSize = BannerSize.STANDARD;
        } else if (i == 2) {
            bannerSize = BannerSize.MEDIUM;
        } else {
            bannerSize = BannerSize.LEADERBOARD;
        }
        Context context = this.context;
        if (str.isEmpty()) {
            str = "Default";
        }
        View chartboostBanner = new ChartboostBanner(context, str, bannerSize, new ChartboostBannerListener() { // from class: com.google.appinventor.components.runtime.NiotronChartboostBanner.1
            public void onAdCached(ChartboostCacheEvent chartboostCacheEvent, ChartboostCacheError chartboostCacheError) {
                NiotronChartboostBanner.this.AdCached();
            }

            public void onAdShown(ChartboostShowEvent chartboostShowEvent, ChartboostShowError chartboostShowError) {
                NiotronChartboostBanner.this.AdShown();
            }

            public void onAdClicked(ChartboostClickEvent chartboostClickEvent, ChartboostClickError chartboostClickError) {
                NiotronChartboostBanner.this.AdClicked();
            }
        });
        chartboostBanner.show();
        this.viewGroup.removeAllViews();
        this.viewGroup.addView(chartboostBanner);
    }

    @SimpleEvent(description = "Ad cached")
    public void AdCached() {
        EventDispatcher.dispatchEvent(this, "AdCached", new Object[0]);
    }

    @SimpleEvent(description = "Ad shown")
    public void AdShown() {
        EventDispatcher.dispatchEvent(this, "AdShown", new Object[0]);
    }

    @SimpleEvent(description = "Ad clicked")
    public void AdClicked() {
        EventDispatcher.dispatchEvent(this, "AdClicked", new Object[0]);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.viewGroup;
    }
}
