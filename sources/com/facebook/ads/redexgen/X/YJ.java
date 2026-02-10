package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class YJ extends AbstractRunnableC0552Jo {
    public final /* synthetic */ YF A00;
    public final /* synthetic */ JA A01;

    public YJ(YF yf, JA ja) {
        this.A00 = yf;
        this.A01 = ja;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0552Jo
    public final void A01() {
        if (this.A00.A01.A06() != null) {
            this.A00.A01.A06().onError(this.A00.A01.A07(), KW.A00(this.A01));
        }
    }
}
