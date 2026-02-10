package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.a4, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0973a4 implements InterfaceC02225l {
    public final /* synthetic */ F6 A00;
    public final /* synthetic */ boolean A01;

    public C0973a4(F6 f6, boolean z) {
        this.A00 = f6;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAD() {
        if (!IK.A1L(this.A00.A04) || !this.A01) {
            this.A00.A0C.set(true);
            this.A00.A01.ACQ(this.A00);
        } else {
            F6 f6 = this.A00;
            f6.A06 = ON.A01(f6.A04, (C0436Eu) this.A00.A03, 0, new C0974a5(this));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAE() {
        this.A00.A01.ACT(this.A00, AdError.CACHE_ERROR);
    }
}
