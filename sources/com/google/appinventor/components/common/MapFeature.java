package com.google.appinventor.components.common;

import com.google.appinventor.components.runtime.util.MapFactory;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum MapFeature implements OptionList<String> {
    Circle(MapFactory.MapFeatureType.TYPE_CIRCLE),
    LineString(MapFactory.MapFeatureType.TYPE_LINESTRING),
    Marker(MapFactory.MapFeatureType.TYPE_MARKER),
    Polygon(MapFactory.MapFeatureType.TYPE_POLYGON),
    Rectangle(MapFactory.MapFeatureType.TYPE_RECTANGLE);

    private static final Map<String, MapFeature> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final String f48a;

    static {
        for (MapFeature mapFeature : values()) {
            a.put(mapFeature.toUnderlyingValue(), mapFeature);
        }
    }

    MapFeature(String str) {
        this.f48a = str;
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return this.f48a;
    }

    public static MapFeature fromUnderlyingValue(String str) {
        return a.get(str);
    }
}
