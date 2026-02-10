package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C03209q {
    public final long A00;
    public final long A01;
    public static final C03209q A04 = new C03209q(0, 0);
    public static final C03209q A02 = new C03209q(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final C03209q A06 = new C03209q(Long.MAX_VALUE, 0);
    public static final C03209q A05 = new C03209q(0, Long.MAX_VALUE);
    public static final C03209q A03 = A04;

    public C03209q(long j, long j2) {
        HD.A03(j >= 0);
        HD.A03(j2 >= 0);
        this.A01 = j;
        this.A00 = j2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C03209q c03209q = (C03209q) obj;
        return this.A01 == c03209q.A01 && this.A00 == c03209q.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
