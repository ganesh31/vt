package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class YG extends AbstractRunnableC0552Jo {
    public final /* synthetic */ YF A00;

    public YG(YF yf) {
        this.A00 = yf;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0552Jo
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onLoggingImpression(this.A00.A01.A07());
        }
    }
}
