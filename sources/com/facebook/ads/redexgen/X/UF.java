package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class UF extends K1 {
    public final /* synthetic */ UE A00;

    public UF(UE ue) {
        this.A00 = ue;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A00.A0C = false;
        if (this.A00.A0B.getQueue().isEmpty()) {
            this.A00.A0B.execute(this.A00.A0A);
        }
    }
}
