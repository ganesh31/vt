package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class Y1 extends AbstractRunnableC0552Jo {
    public final /* synthetic */ Y0 A00;

    public Y1(Y0 y0) {
        this.A00 = y0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0552Jo
    public final void A01() {
        if (this.A00.A01.A00.A00() != null) {
            this.A00.A01.A00.A00().onAdsLoaded();
        }
    }
}
