package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Rs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0760Rs implements InterfaceC0666Ob {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0758Rq A01;

    public C0760Rs(C0758Rq c0758Rq, int i) {
        this.A01 = c0758Rq;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0666Ob
    public final void ACv(int i) {
        C0758Rq.A00(this.A01, i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0666Ob
    public final void ACz(String str) {
        this.A01.A0B.A0E().A2o(str);
        this.A01.A0F.A3t(this.A01.A0H.A6g());
        this.A01.A09();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0666Ob
    public final void AD1() {
        this.A01.A0O(false, this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0666Ob
    public final void AD8(C02546y c02546y) {
        this.A01.A0N(c02546y);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0666Ob
    public final void AFk(float f) {
        this.A01.A0G.setProgress(100.0f * f);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0666Ob
    public final void AFl() {
        this.A01.A0D();
    }
}
