package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public class MT implements View.OnClickListener {
    public final /* synthetic */ ML A00;
    public final /* synthetic */ C0787St A01;

    public MT(C0787St c0787St, ML ml) {
        this.A01 = c0787St;
        this.A00 = ml;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.A90();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
