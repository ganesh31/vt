package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum NxtMotorPort implements OptionList<String> {
    PortA("A", 0),
    PortB("B", 1),
    PortC("C", 2);

    private static final Map<String, NxtMotorPort> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final int f61a;

    /* renamed from: a, reason: collision with other field name */
    private final String f62a;

    static {
        for (NxtMotorPort nxtMotorPort : values()) {
            String underlyingValue = nxtMotorPort.toUnderlyingValue();
            a.put(underlyingValue, nxtMotorPort);
            a.put(underlyingValue.toLowerCase(), nxtMotorPort);
        }
    }

    NxtMotorPort(String str, int i) {
        this.f62a = str;
        this.f61a = i;
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return this.f62a;
    }

    public Integer toInt() {
        return Integer.valueOf(this.f61a);
    }

    public static NxtMotorPort fromUnderlyingValue(String str) {
        return a.get(str);
    }
}
