package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Oo, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0678Oo implements View.OnClickListener {
    public final /* synthetic */ C0679Op A00;

    public ViewOnClickListenerC0678Oo(C0679Op c0679Op) {
        this.A00 = c0679Op;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A05.performClick();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
