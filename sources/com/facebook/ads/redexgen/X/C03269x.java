package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C03269x {
    public final int A00;
    public final ER A01;

    public C03269x(int i, ER er) {
        this.A00 = i;
        this.A01 = er;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C03269x c03269x = (C03269x) obj;
        return this.A00 == c03269x.A00 && this.A01.equals(c03269x.A01);
    }

    public final int hashCode() {
        return (this.A00 * 31) + this.A01.hashCode();
    }
}
