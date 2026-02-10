package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum ColorSensorMode implements OptionList<String> {
    Reflected("reflected", 0),
    Ambient("ambient", 1),
    Color("color", 2);

    private static final Map<String, ColorSensorMode> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final int f22a;

    /* renamed from: a, reason: collision with other field name */
    private final String f23a;

    static {
        for (ColorSensorMode colorSensorMode : values()) {
            a.put(colorSensorMode.toUnderlyingValue(), colorSensorMode);
        }
    }

    ColorSensorMode(String str, int i) {
        this.f23a = str;
        this.f22a = i;
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return this.f23a;
    }

    public Integer toInt() {
        return Integer.valueOf(this.f22a);
    }

    public static ColorSensorMode fromUnderlyingValue(String str) {
        return a.get(str);
    }
}
