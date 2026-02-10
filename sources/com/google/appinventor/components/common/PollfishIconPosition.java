package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum PollfishIconPosition implements OptionList<String> {
    BottomLeft("BottomLeft"),
    BottomRight("BottomRight"),
    TopLeft("TopLeft"),
    TopRight("TopRight"),
    MiddleLeft("MiddleLeft"),
    MiddleRight("MiddleRight");

    private static final Map<String, PollfishIconPosition> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final String f77a;

    static {
        for (PollfishIconPosition pollfishIconPosition : values()) {
            a.put(pollfishIconPosition.toUnderlyingValue(), pollfishIconPosition);
        }
    }

    PollfishIconPosition(String str) {
        this.f77a = str;
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return this.f77a;
    }

    public static PollfishIconPosition fromUnderlyingValue(String str) {
        return a.get(str);
    }
}
