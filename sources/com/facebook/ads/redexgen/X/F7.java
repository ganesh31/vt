package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* loaded from: assets/audience_network.dex */
public class F7 extends AbstractC0947Ze {
    public final /* synthetic */ int A00;
    public final /* synthetic */ F6 A01;
    public final /* synthetic */ C0959Zq A02;
    public final /* synthetic */ C0436Eu A03;
    public final /* synthetic */ C0896Xc A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7(F6 f6, boolean z, C0896Xc c0896Xc, C0436Eu c0436Eu, C0959Zq c0959Zq, int i) {
        super(z);
        this.A01 = f6;
        this.A04 = c0896Xc;
        this.A03 = c0436Eu;
        this.A02 = c0959Zq;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ze
    public final void A00() {
        this.A01.A01.ACT(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0947Ze
    public final void A01(boolean z) {
        F6.A0D = null;
        if (z) {
            this.A04.A00().AEm(this.A03.A0m(), this.A02.A0f());
        }
        if (this.A00 == 0) {
            this.A01.A0C.set(true);
            this.A01.A01.ACQ(this.A01);
        }
        this.A01.A0B(this.A04, this.A02, this.A00 + 1);
    }
}
