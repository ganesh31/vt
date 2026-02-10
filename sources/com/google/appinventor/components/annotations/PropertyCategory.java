package com.google.appinventor.components.annotations;

/* loaded from: classes.dex */
public enum PropertyCategory {
    BEHAVIOR("Behavior"),
    APPEARANCE("Appearance"),
    DEPRECATED("Deprecated"),
    UNSET("Unspecified");


    /* renamed from: a, reason: collision with other field name */
    private String f0a;

    PropertyCategory(String str) {
        this.f0a = str;
    }

    public String getName() {
        return this.f0a;
    }
}
