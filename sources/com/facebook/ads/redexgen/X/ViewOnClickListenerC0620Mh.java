package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0620Mh implements View.OnClickListener {
    public final /* synthetic */ C0625Mm A00;

    public ViewOnClickListenerC0620Mh(C0625Mm c0625Mm) {
        this.A00 = c0625Mm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.A04 == null) {
                return;
            }
            this.A00.A04.AAW();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
