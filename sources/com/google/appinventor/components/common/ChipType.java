package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum ChipType implements OptionList<String> {
    Choice("choice"),
    Action("action"),
    Entry("entry"),
    Filter("filter");

    private static final Map<String, ChipType> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final String f20a;

    static {
        for (ChipType chipType : values()) {
            a.put(chipType.toUnderlyingValue(), chipType);
        }
    }

    ChipType(String str) {
        this.f20a = str;
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return this.f20a;
    }

    public static ChipType fromUnderlyingValue(String str) {
        return a.get(str);
    }
}
