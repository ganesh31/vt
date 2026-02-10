package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* renamed from: com.facebook.ads.redexgen.X.1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01111b implements Serializable {
    public static final long serialVersionUID = 42;

    @Nullable
    public final String A00;

    @Nullable
    public final String A01;
    public final String A02;
    public final String A03;

    public C01111b(C01101a c01101a) {
        this.A02 = c01101a.A02;
        this.A03 = c01101a.A03;
        this.A01 = c01101a.A01;
        this.A00 = c01101a.A00;
    }

    @Nullable
    public final String A00() {
        return this.A00;
    }

    @Nullable
    public final String A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }
}
