package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum NativeAdSize implements OptionList<Integer> {
    Medium(0),
    Small(1);

    private static final Map<Integer, NativeAdSize> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f54a;

    static {
        for (NativeAdSize nativeAdSize : values()) {
            a.put(nativeAdSize.toUnderlyingValue(), nativeAdSize);
        }
    }

    NativeAdSize(Integer num) {
        this.f54a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f54a;
    }

    public static NativeAdSize fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
