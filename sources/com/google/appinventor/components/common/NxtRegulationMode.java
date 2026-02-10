package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum NxtRegulationMode implements OptionList<Integer> {
    Disabled(0),
    Speed(1),
    Synchronization(2);

    private static final Map<Integer, NxtRegulationMode> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final int f64a;

    static {
        for (NxtRegulationMode nxtRegulationMode : values()) {
            a.put(nxtRegulationMode.toUnderlyingValue(), nxtRegulationMode);
        }
    }

    NxtRegulationMode(int i) {
        this.f64a = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return Integer.valueOf(this.f64a);
    }

    public static NxtRegulationMode fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
