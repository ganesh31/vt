package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0622Mj implements View.OnClickListener {
    public final /* synthetic */ C0625Mm A00;

    public ViewOnClickListenerC0622Mj(C0625Mm c0625Mm) {
        this.A00 = c0625Mm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A08.canGoForward()) {
                return;
            }
            this.A00.A08.goForward();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
