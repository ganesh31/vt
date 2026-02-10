package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class TK implements C5D {
    public final /* synthetic */ TH A00;

    public TK(TH th) {
        this.A00 = th;
    }

    @Override // com.facebook.ads.redexgen.X.C5D
    public final boolean A8b() {
        if (this.A00.A0B.canGoBack()) {
            this.A00.A0B.goBack();
            return true;
        }
        return false;
    }
}
