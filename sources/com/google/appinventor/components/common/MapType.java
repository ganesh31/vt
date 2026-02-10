package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum MapType implements OptionList<Integer> {
    Road(1),
    Aerial(2),
    Terrain(3);

    private static final Map<Integer, MapType> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final Integer f50a;

    static {
        for (MapType mapType : values()) {
            a.put(mapType.toUnderlyingValue(), mapType);
        }
    }

    MapType(Integer num) {
        this.f50a = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.appinventor.components.common.OptionList
    public Integer toUnderlyingValue() {
        return this.f50a;
    }

    public static MapType fromUnderlyingValue(Integer num) {
        return a.get(num);
    }
}
