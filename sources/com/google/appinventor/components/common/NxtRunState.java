package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum NxtRunState implements OptionList<Integer> {
    Disabled(0),
    Running(32),
    RampUp(16),
    RampDown(64);

    private static final Map<Integer, NxtRunState> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final int f66a;

    static {
        for (NxtRunState nxtRunState : values()) {
            a.put(nxtRunState.toUnderlyingValue(), nxtRunState);
        }
    }

    NxtRunState(int i) {
        this.f66a = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return Integer.valueOf(this.f66a);
    }

    public static NxtRunState fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
