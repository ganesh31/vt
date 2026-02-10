package com.google.appinventor.components.common;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public enum ScreenAnimation implements OptionList<String> {
    Default("default"),
    Fade("fade"),
    Zoom("zoom"),
    SlideHorizontal("slidehorizontal"),
    SlideVertical("slidevertical"),
    None("none");

    private static final Map<String, ScreenAnimation> a = new HashMap();

    /* renamed from: a, reason: collision with other field name */
    private final String f83a;

    static {
        for (ScreenAnimation screenAnimation : values()) {
            a.put(screenAnimation.toUnderlyingValue(), screenAnimation);
        }
    }

    ScreenAnimation(String str) {
        this.f83a = str;
    }

    @Override // com.google.appinventor.components.common.OptionList
    public String toUnderlyingValue() {
        return this.f83a;
    }

    public static ScreenAnimation fromUnderlyingValue(String str) {
        return a.get(str);
    }
}
