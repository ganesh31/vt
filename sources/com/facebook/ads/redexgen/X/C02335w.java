package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02335w {
    public final long A00;
    public final EnumC02325v A01;
    public final String A02;
    public final boolean A03;

    public C02335w(String str, boolean z, EnumC02325v enumC02325v) {
        this(str, z, enumC02325v, System.currentTimeMillis());
    }

    public C02335w(String str, boolean z, EnumC02325v enumC02325v, long j) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC02325v;
        this.A00 = j;
    }

    public static C02335w A00() {
        return new C02335w("", true, EnumC02325v.A06, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC02325v A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
