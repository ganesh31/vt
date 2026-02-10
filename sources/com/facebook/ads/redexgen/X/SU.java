package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* loaded from: assets/audience_network.dex */
public class SU extends Q9 {
    public final /* synthetic */ C0642Nd A00;

    public SU(C0642Nd c0642Nd) {
        this.A00 = c0642Nd;
    }

    @Override // com.facebook.ads.redexgen.X.Q9
    public final void A02() {
        if (!this.A00.A0H.A07()) {
            this.A00.A0H.A05();
            if (!TextUtils.isEmpty(this.A00.A0E.A0m())) {
                this.A00.A0G.A9H(this.A00.A0E.A0m(), new NA().A03(this.A00.A0c).A02(this.A00.A0H).A04(this.A00.A0E.A0J()).A05());
                this.A00.A0F.A0E().A2Z();
                AnonymousClass29.A00(this.A00.A0E.A0I());
                this.A00.A0I.A3t(this.A00.A0J.A6t());
            }
        }
    }
}
