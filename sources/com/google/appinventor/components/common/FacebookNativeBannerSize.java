package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum FacebookNativeBannerSize implements OptionList<Integer> {
    AdSizeHeight50(0),
    AdSizeHeight100(1),
    AdSizeHeight120(2);

    private static final Map<Integer, FacebookNativeBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f35a;

    static {
        for (FacebookNativeBannerSize facebookNativeBannerSize : values()) {
            a.put(facebookNativeBannerSize.toUnderlyingValue(), facebookNativeBannerSize);
        }
    }

    FacebookNativeBannerSize(Integer num) {
        this.f35a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f35a;
    }

    public static FacebookNativeBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
