package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.aE, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0983aE extends K1 {
    public final /* synthetic */ C0982aD A00;
    public final /* synthetic */ C02998v A01;

    public C0983aE(C0982aD c0982aD, C02998v c02998v) {
        this.A00 = c0982aD;
        this.A01 = c02998v;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A00.A00.A09();
        if (this.A00.A00.A0A != null) {
            this.A01.setAdViewabilityChecker(this.A00.A00.A0A);
            this.A00.A00.A0A.A0U();
        }
    }
}
