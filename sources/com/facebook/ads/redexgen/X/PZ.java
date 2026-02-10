package com.facebook.ads.redexgen.X;

import android.view.View;

/* loaded from: assets/audience_network.dex */
public class PZ implements View.OnClickListener {
    public final /* synthetic */ C0551Jn A00;

    public PZ(C0551Jn c0551Jn) {
        this.A00 = c0551Jn;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A03.A04(EnumC0521Ih.A0d, null);
            this.A00.A02.A0E().A30();
            if (this.A00.A00 != null) {
                if (this.A00.A07()) {
                    this.A00.A00.setVolume(1.0f);
                } else {
                    this.A00.A00.setVolume(0.0f);
                }
                this.A00.A09();
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
