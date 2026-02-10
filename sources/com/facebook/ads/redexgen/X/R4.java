package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class R4 extends C8V<C02546y> {
    public final /* synthetic */ AnonymousClass75 A00;

    public R4(AnonymousClass75 anonymousClass75) {
        this.A00 = anonymousClass75;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C02546y c02546y) {
        int iA00 = c02546y.A00();
        int currentPositionMS = this.A00.A00;
        if (currentPositionMS > 0) {
            int currentPositionMS2 = this.A00.A0B.getDuration();
            if (iA00 == currentPositionMS2) {
                int duration = this.A00.A0B.getDuration();
                int currentPositionMS3 = this.A00.A00;
                if (duration > currentPositionMS3) {
                    return;
                }
            }
        }
        this.A00.A0e(iA00);
    }

    @Override // com.facebook.ads.redexgen.X.C8V
    public final Class<C02546y> A01() {
        return C02546y.class;
    }
}
