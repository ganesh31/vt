package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum ApplovinBannerSize implements OptionList<Integer> {
    StandardBanner(0),
    LeaderBanner(1),
    MRECBanner(2);

    private static final Map<Integer, ApplovinBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f12a;

    static {
        for (ApplovinBannerSize applovinBannerSize : values()) {
            a.put(applovinBannerSize.toUnderlyingValue(), applovinBannerSize);
        }
    }

    ApplovinBannerSize(Integer num) {
        this.f12a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f12a;
    }

    public static ApplovinBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
