package com.facebook.ads.redexgen.X;

import android.view.animation.Animation;

/* renamed from: com.facebook.ads.redexgen.X.Rm, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0754Rm extends LK {
    public final /* synthetic */ C0753Rl A00;

    public C0754Rm(C0753Rl c0753Rl) {
        this.A00 = c0753Rl;
    }

    @Override // com.facebook.ads.redexgen.X.LK, android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        LL.A0H(this.A00.A01);
        this.A00.A00.ABN();
    }
}
