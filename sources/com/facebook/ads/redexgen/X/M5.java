package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public class M5 implements View.OnClickListener {
    public final /* synthetic */ C0792Sy A00;

    public M5(C0792Sy c0792Sy) {
        this.A00 = c0792Sy;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A07.AB1();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
