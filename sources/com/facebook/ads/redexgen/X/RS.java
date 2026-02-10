package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* loaded from: assets/audience_network.dex */
public class RS extends Q9 {
    public final /* synthetic */ C7E A00;

    public RS(C7E c7e) {
        this.A00 = c7e;
    }

    @Override // com.facebook.ads.redexgen.X.Q9
    public final void A02() {
        if (!this.A00.A0E.A07()) {
            C7E c7e = this.A00;
            c7e.setImpressionRecordingFlag(c7e.A0E);
            if (!TextUtils.isEmpty(this.A00.A0A)) {
                ((T9) ((T9) this.A00)).A0C.A9H(this.A00.A0A, new NA().A03(this.A00.A09).A02(this.A00.A0E).A04(((T9) ((T9) this.A00)).A0A.A0J()).A05());
                this.A00.A0D.A0E().A2Z();
                AnonymousClass29.A00(this.A00.A03.A0I());
            }
        }
    }
}
