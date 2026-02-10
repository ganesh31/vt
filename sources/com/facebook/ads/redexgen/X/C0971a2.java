package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.a2, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0971a2 implements InterfaceC02225l {
    public final /* synthetic */ F6 A00;

    public C0971a2(F6 f6) {
        this.A00 = f6;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAD() {
        this.A00.A0C.set(true);
        this.A00.A01.ACQ(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAE() {
        this.A00.A01.ACT(this.A00, AdError.CACHE_ERROR);
    }
}
