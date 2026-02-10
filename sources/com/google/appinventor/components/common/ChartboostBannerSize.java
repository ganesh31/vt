package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum ChartboostBannerSize implements OptionList<Integer> {
    Standard(1),
    Medium(2),
    Leaderboard(3);

    private static final Map<Integer, ChartboostBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f18a;

    static {
        for (ChartboostBannerSize chartboostBannerSize : values()) {
            a.put(chartboostBannerSize.toUnderlyingValue(), chartboostBannerSize);
        }
    }

    ChartboostBannerSize(Integer num) {
        this.f18a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f18a;
    }

    public static ChartboostBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
