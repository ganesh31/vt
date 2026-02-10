package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* loaded from: assets/audience_network.dex */
public class ZZ extends K1 {
    public final /* synthetic */ C0978a9 A00;
    public final /* synthetic */ C01261q A01;
    public final /* synthetic */ C0434Es A02;

    public ZZ(C0434Es c0434Es, C01261q c01261q, C0978a9 c0978a9) {
        this.A02 = c0434Es;
        this.A01 = c01261q;
        this.A00 = c0978a9;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.A00 = null;
        JA jaA00 = JA.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0E().A4c(jaA00.A03().getErrorCode(), jaA00.A04());
        this.A02.A06.A0G(jaA00);
    }
}
