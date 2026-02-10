package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public class NP implements View.OnClickListener {
    public final /* synthetic */ NS A00;

    public NP(NS ns) {
        this.A00 = ns;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A04.ABc();
            if (this.A00.A00 != null) {
                LL.A0L(this.A00.A00);
            }
            for (View view2 : this.A00.A06) {
                LL.A0N(view2, 0);
            }
            LL.A0J(this.A00);
            if (this.A00.A05 == null) {
                return;
            }
            LL.A0N(this.A00.A05, 0);
            this.A00.A05.A0b(PK.A02, 14);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
