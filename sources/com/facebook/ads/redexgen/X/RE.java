package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class RE extends K1 {
    public final /* synthetic */ RA A00;

    public RE(RA ra) {
        this.A00 = ra;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A03) {
            C8U c8u = this.A00.A0B;
            final int currentPositionInMillis = this.A00.getCurrentPositionInMillis();
            c8u.A02(new PP(currentPositionInMillis) { // from class: com.facebook.ads.redexgen.X.6y
            });
            this.A00.A07.postDelayed(this, this.A00.A00);
        }
    }
}
