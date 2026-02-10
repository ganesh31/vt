package com.facebook.ads.redexgen.X;

import androidx.work.WorkRequest;

/* loaded from: assets/audience_network.dex */
public class W5 implements InterfaceC0357Be {
    public final /* synthetic */ W4 A00;

    public W5(W4 w4) {
        this.A00 = w4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final long A6Y() {
        return this.A00.A0B.A03(this.A00.A07);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final C0356Bd A7a(long granule) {
        if (granule != 0) {
            long jA04 = this.A00.A0B.A04(granule);
            W4 w4 = this.A00;
            return new C0356Bd(new C0358Bf(granule, w4.A00(w4.A09, jA04, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)));
        }
        return new C0356Bd(new C0358Bf(0L, this.A00.A09));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final boolean A8v() {
        return true;
    }
}
