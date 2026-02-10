package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Cr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0386Cr {
    public final int A00;
    public final long A01;

    public C0386Cr(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public static C0386Cr A00(BW bw, C0492Hc c0492Hc) throws InterruptedException, IOException {
        bw.ADP(c0492Hc.A00, 0, 8);
        c0492Hc.A0Y(0);
        int iA08 = c0492Hc.A08();
        long size = c0492Hc.A0K();
        return new C0386Cr(iA08, size);
    }
}
