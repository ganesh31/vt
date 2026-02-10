package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum AppnextBannerSize implements OptionList<Integer> {
    Banner(1),
    LargeBanner(2),
    MediumRectangle(3);

    private static final Map<Integer, AppnextBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f14a;

    static {
        for (AppnextBannerSize appnextBannerSize : values()) {
            a.put(appnextBannerSize.toUnderlyingValue(), appnextBannerSize);
        }
    }

    AppnextBannerSize(Integer num) {
        this.f14a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f14a;
    }

    public static AppnextBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
