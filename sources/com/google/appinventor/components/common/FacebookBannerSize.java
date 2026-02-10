package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum FacebookBannerSize implements OptionList<Integer> {
    StandardBanner(0),
    MediumBanner(1),
    LargeBanner(2);

    private static final Map<Integer, FacebookBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f33a;

    static {
        for (FacebookBannerSize facebookBannerSize : values()) {
            a.put(facebookBannerSize.toUnderlyingValue(), facebookBannerSize);
        }
    }

    FacebookBannerSize(Integer num) {
        this.f33a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f33a;
    }

    public static FacebookBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
