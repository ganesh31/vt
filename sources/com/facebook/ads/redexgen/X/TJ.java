package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class TJ implements InterfaceC0633Mu {
    public final /* synthetic */ InterfaceC0596Lj A00;
    public final /* synthetic */ TH A01;

    public TJ(TH th, InterfaceC0596Lj interfaceC0596Lj) {
        this.A01 = th;
        this.A00 = interfaceC0596Lj;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ABt(String str) {
        this.A01.A0A.setProgress(100);
        this.A01.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ABv(String str) throws SecurityException {
        this.A01.A05 = true;
        this.A01.A09.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ACD(int i) {
        if (this.A01.A05) {
            this.A01.A0A.setProgress(i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ACI(String str) {
        this.A01.A09.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ACK() {
        this.A00.AAR(14);
    }
}
