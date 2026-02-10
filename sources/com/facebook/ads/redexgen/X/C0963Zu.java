package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Zu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0963Zu implements N9 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC0962Zt A01;
    public final /* synthetic */ C0808Tp A02;

    public C0963Zu(AbstractC0962Zt abstractC0962Zt, int i, C0808Tp c0808Tp) {
        this.A01 = abstractC0962Zt;
        this.A00 = i;
        this.A02 = c0808Tp;
    }

    @Override // com.facebook.ads.redexgen.X.N9
    public final void ABA(boolean z) {
        if (this.A00 == 0) {
            this.A02.A1Z(this.A01.A04);
        }
        this.A02.A1c(z, true);
    }
}
