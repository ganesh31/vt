package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Oq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0680Oq implements View.OnClickListener {
    public final /* synthetic */ C0683Ot A00;

    public ViewOnClickListenerC0680Oq(C0683Ot c0683Ot) {
        this.A00 = c0683Ot;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A02.ACi(this.A00.A01);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
