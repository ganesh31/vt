package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Pc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0692Pc implements View.OnClickListener {
    public final /* synthetic */ C6G A00;

    public ViewOnClickListenerC0692Pc(C6G c6g) {
        this.A00 = c6g;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.getVideoView() != null) {
                if (this.A00.A02 != null) {
                    this.A00.A02.A04(EnumC0521Ih.A0p, null);
                }
                this.A00.A01.A0E().A2u();
                int i = C0693Pd.A00[this.A00.getVideoView().getState().ordinal()];
                if (i == 1 || i == 2 || i == 3 || i == 4) {
                    this.A00.getVideoView().A0b(PK.A04, 12);
                } else if (i == 5) {
                    this.A00.getVideoView().A0e(true, 8);
                }
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
