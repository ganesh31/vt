package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.Zl, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0954Zl implements InterfaceC02225l {
    public final /* synthetic */ C01131d A00;
    public final /* synthetic */ C0896Xc A01;
    public final /* synthetic */ boolean A02;

    public C0954Zl(C01131d c01131d, C0896Xc c0896Xc, boolean z) {
        this.A00 = c01131d;
        this.A01 = c0896Xc;
        this.A02 = z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAD() {
        if (!IK.A1I(this.A01) || !this.A02) {
            this.A00.A04.AA7();
        } else {
            C01131d c01131d = this.A00;
            c01131d.A02 = ON.A01(this.A01, c01131d.A03, 1, new C0955Zm(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAE() {
        this.A00.A04.AA6(AdError.CACHE_ERROR);
    }
}
