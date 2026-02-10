package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mi, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0621Mi implements View.OnClickListener {
    public final /* synthetic */ C0625Mm A00;

    public ViewOnClickListenerC0621Mi(C0625Mm c0625Mm) {
        this.A00 = c0625Mm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A08.canGoBack()) {
                return;
            }
            this.A00.A08.goBack();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
