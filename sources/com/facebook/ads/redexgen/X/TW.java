package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class TW extends K1 {
    public final /* synthetic */ C0567Ke A00;

    public TW(C0567Ke c0567Ke) {
        this.A00 = c0567Ke;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A00.A06()) {
            this.A00.A02();
            this.A00.A05.postDelayed(this, this.A00.A02);
        }
    }
}
