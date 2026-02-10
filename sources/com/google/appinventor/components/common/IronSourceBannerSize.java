package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum IronSourceBannerSize implements OptionList<Integer> {
    StandardBanner(0),
    LargeBanner(1),
    RectangleBanner(2),
    SmartBanner(3);

    private static final Map<Integer, IronSourceBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f44a;

    static {
        for (IronSourceBannerSize ironSourceBannerSize : values()) {
            a.put(ironSourceBannerSize.toUnderlyingValue(), ironSourceBannerSize);
        }
    }

    IronSourceBannerSize(Integer num) {
        this.f44a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f44a;
    }

    public static IronSourceBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
