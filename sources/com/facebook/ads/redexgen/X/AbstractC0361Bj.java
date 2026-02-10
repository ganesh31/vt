package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0361Bj {
    public final InterfaceC0360Bh A00;

    public abstract void A0B(C0492Hc c0492Hc, long j) throws C9Y;

    public abstract boolean A0C(C0492Hc c0492Hc) throws C9Y;

    public AbstractC0361Bj(InterfaceC0360Bh interfaceC0360Bh) {
        this.A00 = interfaceC0360Bh;
    }

    public final void A00(C0492Hc c0492Hc, long j) throws C9Y {
        if (A0C(c0492Hc)) {
            A0B(c0492Hc, j);
        }
    }
}
