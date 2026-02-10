package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class SO implements InterfaceC0566Kd {
    public final /* synthetic */ AnonymousClass93 A00;

    public SO(AnonymousClass93 anonymousClass93) {
        this.A00 = anonymousClass93;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0566Kd
    public final void AAa() {
        this.A00.A07 = false;
        if (this.A00.A04 != null) {
            this.A00.A04.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0566Kd
    public final void ACC(float f) {
        if (this.A00.A04 != null) {
            float percentage = 100.0f * (1.0f - (f / this.A00.getAdInfo().A0G().A00()));
            this.A00.A04.setProgressImmediate(percentage);
        }
    }
}
