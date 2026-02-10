package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum FileScope implements OptionList<String> {
    App,
    Asset,
    Cache,
    Legacy,
    Private,
    Shared;

    private static final Map<String, FileScope> a = new HashMap();

    static {
        for (FileScope fileScope : values()) {
            a.put(fileScope.toUnderlyingValue(), fileScope);
        }
    }

    public static FileScope fromUnderlyingValue(String str) {
        return a.get(str);
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return name();
    }
}
