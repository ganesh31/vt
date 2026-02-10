package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum GyroSensorMode implements OptionList<String> {
    Angle("angle", 0),
    Rate("rate", 1);

    private static final Map<String, GyroSensorMode> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final int f38a;

    /* renamed from: a, reason: collision with other field name */
    private final String f39a;

    static {
        for (GyroSensorMode gyroSensorMode : values()) {
            a.put(gyroSensorMode.toUnderlyingValue(), gyroSensorMode);
        }
    }

    GyroSensorMode(String str, int i) {
        this.f39a = str;
        this.f38a = i;
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return this.f39a;
    }

    public Integer toInt() {
        return Integer.valueOf(this.f38a);
    }

    public static GyroSensorMode fromUnderlyingValue(String str) {
        return a.get(str);
    }
}
