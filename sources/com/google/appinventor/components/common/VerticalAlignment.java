package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum VerticalAlignment implements OptionList<Integer> {
    Top(1),
    Center(2),
    Bottom(3);

    private static final Map<Integer, VerticalAlignment> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final int f97a;

    static {
        for (VerticalAlignment verticalAlignment : values()) {
            a.put(verticalAlignment.toUnderlyingValue(), verticalAlignment);
        }
    }

    VerticalAlignment(int i) {
        this.f97a = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return Integer.valueOf(this.f97a);
    }

    public static VerticalAlignment fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
