package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* renamed from: com.facebook.ads.redexgen.X.Rb, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0743Rb extends Q9 {
    public final /* synthetic */ C7G A00;

    public C0743Rb(C7G c7g) {
        this.A00 = c7g;
    }

    @Override // com.facebook.ads.redexgen.X.Q9
    public final void A02() {
        if (!this.A00.A0H.A07()) {
            C7G c7g = this.A00;
            c7g.setImpressionRecordingFlag(c7g.A0H);
            if (!TextUtils.isEmpty(this.A00.A0C)) {
                ((T9) ((T9) this.A00)).A0C.A9H(this.A00.A0C, new NA().A03(this.A00.A0B).A02(this.A00.A0H).A04(((T9) ((T9) this.A00)).A0A.A0J()).A05());
                this.A00.A0G.A0E().A2Z();
                AnonymousClass29.A00(this.A00.A04.A0I());
            }
        }
    }
}
