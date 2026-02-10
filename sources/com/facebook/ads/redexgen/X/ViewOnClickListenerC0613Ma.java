package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ma, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0613Ma implements View.OnClickListener {
    public final /* synthetic */ C0786Ss A00;

    public ViewOnClickListenerC0613Ma(C0786Ss c0786Ss) {
        this.A00 = c0786Ss;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.A86();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
