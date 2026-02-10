package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Rx, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0765Rx implements InterfaceC0566Kd {
    public final /* synthetic */ int A00;
    public final /* synthetic */ K1 A01;
    public final /* synthetic */ AbstractC0762Ru A02;

    public C0765Rx(AbstractC0762Ru abstractC0762Ru, int i, K1 k1) {
        this.A02 = abstractC0762Ru;
        this.A00 = i;
        this.A01 = k1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0566Kd
    public final void AAa() throws Throwable {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0566Kd
    public final void ACC(float f) {
        this.A02.A07.setProgress(100.0f * (1.0f - (f / this.A00)));
    }
}
