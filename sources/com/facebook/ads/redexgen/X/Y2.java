package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class Y2 extends AbstractRunnableC0552Jo {
    public final /* synthetic */ C0919Xz A00;
    public final /* synthetic */ JA A01;

    public Y2(C0919Xz c0919Xz, JA ja) {
        this.A00 = c0919Xz;
        this.A01 = ja;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0552Jo
    public final void A01() {
        if (this.A00.A00.A00() != null) {
            this.A00.A00.A00().onAdError(KW.A00(this.A01));
        }
    }
}
