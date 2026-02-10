package com.facebook.ads.redexgen.X;

import androidx.annotation.RequiresApi;

/* loaded from: assets/audience_network.dex */
public class SZ extends K1 {
    public final /* synthetic */ NM A00;

    public SZ(NM nm) {
        this.A00 = nm;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    @RequiresApi(api = 16)
    public final void A06() {
        if (this.A00.isPressed()) {
            this.A00.postDelayed(this, r2.A07);
        } else {
            this.A00.setPressed(true);
            NM nm = this.A00;
            nm.postOnAnimationDelayed(nm.A09, 250L);
        }
    }
}
