package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum AdManagerAdSize implements OptionList<Integer> {
    Banner(0),
    LargeBanner(1),
    MediumRectangle(2),
    FullBanner(3),
    LeaderBoard(4);

    private static final Map<Integer, AdManagerAdSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f2a;

    static {
        for (AdManagerAdSize adManagerAdSize : values()) {
            a.put(adManagerAdSize.toUnderlyingValue(), adManagerAdSize);
        }
    }

    AdManagerAdSize(Integer num) {
        this.f2a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f2a;
    }

    public static AdManagerAdSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
