package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum AdcolonyBannerSize implements OptionList<Integer> {
    Banner(1),
    MediumRectangle(2),
    Leaderboard(3),
    Skyscraper(4);

    private static final Map<Integer, AdcolonyBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f4a;

    static {
        for (AdcolonyBannerSize adcolonyBannerSize : values()) {
            a.put(adcolonyBannerSize.toUnderlyingValue(), adcolonyBannerSize);
        }
    }

    AdcolonyBannerSize(Integer num) {
        this.f4a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f4a;
    }

    public static AdcolonyBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
