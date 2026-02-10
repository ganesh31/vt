package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C02426i extends LE {
    public final /* synthetic */ C0554Jq A00;

    public C02426i(C0554Jq c0554Jq) {
        this.A00 = c0554Jq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(LJ lj) {
        if (this.A00.A01 == null || lj.A00().getAction() != 0) {
            return;
        }
        this.A00.A04.removeCallbacksAndMessages(null);
        this.A00.A07(new PV(this));
    }
}
