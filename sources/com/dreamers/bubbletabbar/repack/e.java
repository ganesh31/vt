package com.dreamers.bubbletabbar.repack;

import android.graphics.Typeface;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.Component;

/* loaded from: classes.dex */
public final class e {
    final int a;
    final float b;
    final float c;
    final float d;
    final float e;
    final float f;
    final float g;
    final Typeface h;

    public e() {
        this((byte) 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private /* synthetic */ e(byte b) {
        float fA = h.a(5);
        float fA2 = h.a(15);
        float fA3 = h.a(10);
        float fA4 = h.a(20);
        float fA5 = h.a();
        float fA6 = h.a(25);
        Typeface typeface = Typeface.DEFAULT;
        n.a((Object) typeface, "DEFAULT");
        this(Component.COLOR_GRAY, fA, fA2, fA3, fA4, fA5, fA6, typeface);
    }

    public e(int i, float f, float f2, float f3, float f4, float f5, float f6, Typeface typeface) {
        n.b(typeface, PropertyTypeConstants.PROPERTY_TYPE_TYPEFACE);
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = f6;
        this.h = typeface;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && n.a(Float.valueOf(this.b), Float.valueOf(eVar.b)) && n.a(Float.valueOf(this.c), Float.valueOf(eVar.c)) && n.a(Float.valueOf(this.d), Float.valueOf(eVar.d)) && n.a(Float.valueOf(this.e), Float.valueOf(eVar.e)) && n.a(Float.valueOf(this.f), Float.valueOf(eVar.f)) && n.a(Float.valueOf(this.g), Float.valueOf(eVar.g)) && n.a(this.h, eVar.h);
    }

    public final int hashCode() {
        return (((((((((((((this.a * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + Float.floatToIntBits(this.f)) * 31) + Float.floatToIntBits(this.g)) * 31) + this.h.hashCode();
    }

    public final String toString() {
        return "BubbleTabBarAttributes(disabledIconColor=" + this.a + ", iconPadding=" + this.b + ", horizontalPadding=" + this.c + ", verticalPadding=" + this.d + ", iconSize=" + this.e + ", titleSize=" + this.f + ", cornerRadius=" + this.g + ", typeface=" + this.h + ')';
    }
}
