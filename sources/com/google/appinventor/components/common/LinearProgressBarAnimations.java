package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum LinearProgressBarAnimations implements OptionList<Integer> {
    Disjoint(1),
    Contiguous(0);

    private static final Map<Integer, LinearProgressBarAnimations> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f46a;

    static {
        for (LinearProgressBarAnimations linearProgressBarAnimations : values()) {
            a.put(linearProgressBarAnimations.toUnderlyingValue(), linearProgressBarAnimations);
        }
    }

    LinearProgressBarAnimations(Integer num) {
        this.f46a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f46a;
    }

    public static LinearProgressBarAnimations fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
