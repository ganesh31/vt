package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public class MN implements View.OnClickListener {
    public final /* synthetic */ C0788Su A00;

    public MN(C0788Su c0788Su) {
        this.A00 = c0788Su;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.ABj(C2F.A03);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
