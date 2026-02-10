package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Nf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0644Nf implements View.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC0768Sa A00;
    public final /* synthetic */ String A01;

    public ViewOnClickListenerC0644Nf(ViewOnClickListenerC0768Sa viewOnClickListenerC0768Sa, String str) {
        this.A00 = viewOnClickListenerC0768Sa;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A09(this.A01);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
