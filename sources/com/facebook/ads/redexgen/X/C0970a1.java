package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.a1, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0970a1 implements InterfaceC01211l {
    public final /* synthetic */ F6 A00;

    public C0970a1(F6 f6) {
        this.A00 = f6;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01211l
    public final void ABz(AdError adError) {
        this.A00.A01.ACT(this.A00, adError);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01211l
    public final void AC0() {
        this.A00.A0C.set(true);
        this.A00.A01.ACQ(this.A00);
    }
}
