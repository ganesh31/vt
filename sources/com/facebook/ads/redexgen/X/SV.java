package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class SV implements InterfaceC0566Kd {
    public final /* synthetic */ C0642Nd A00;

    public SV(C0642Nd c0642Nd) {
        this.A00 = c0642Nd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0566Kd
    public final void AAa() {
        this.A00.A0M.ACv(this.A00.A0C);
        this.A00.A0M.AD1();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0566Kd
    public final void ACC(float f) {
        this.A00.A0M.AFk(((this.A00.A0C - f) + this.A00.A0P.getDuration()) / this.A00.A0B);
    }
}
