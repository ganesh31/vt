package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum ScaleUnits implements OptionList<Integer> {
    Metric(1),
    Imperial(2);

    private static final Map<Integer, ScaleUnits> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f81a;

    static {
        for (ScaleUnits scaleUnits : values()) {
            a.put(scaleUnits.toUnderlyingValue(), scaleUnits);
        }
    }

    ScaleUnits(Integer num) {
        this.f81a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f81a;
    }

    public static ScaleUnits fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
