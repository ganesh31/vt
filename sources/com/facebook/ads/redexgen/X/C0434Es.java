package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Es, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0434Es extends AbstractC0943Za {
    public C0434Es(C0896Xc c0896Xc, C01251p c01251p) {
        super(c0896Xc, c01251p);
    }

    private InterfaceC01070x A00(Runnable runnable) {
        return new ZY(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0L() {
        C0978a9 interstitialAdapter = (C0978a9) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0N(InterfaceC00970n interfaceC00970n, C8A c8a, AnonymousClass88 anonymousClass88, C01261q c01261q) {
        C0978a9 c0978a9 = (C0978a9) interfaceC00970n;
        ZZ zz = new ZZ(this, c01261q, c0978a9);
        A0E().postDelayed(zz, c8a.A05().A05());
        c0978a9.A0A(this.A0B, A00(zz), c01261q, this.A07.A0A, this.A07.A04, this.A07.A05, this.A07.A02);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    /* renamed from: A0V, reason: merged with bridge method [inline-methods] */
    public final AbstractC0961Zs A0F() {
        return ((C0978a9) this.A01).A09();
    }
}
