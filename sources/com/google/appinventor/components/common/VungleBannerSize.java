package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum VungleBannerSize implements OptionList<Integer> {
    Banner(0),
    BannerShort(1),
    BannerLeaderboard(2);

    private static final Map<Integer, VungleBannerSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f99a;

    static {
        for (VungleBannerSize vungleBannerSize : values()) {
            a.put(vungleBannerSize.toUnderlyingValue(), vungleBannerSize);
        }
    }

    VungleBannerSize(Integer num) {
        this.f99a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f99a;
    }

    public static VungleBannerSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
