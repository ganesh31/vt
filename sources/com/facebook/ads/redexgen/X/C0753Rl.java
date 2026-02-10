package com.facebook.ads.redexgen.X;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;

/* renamed from: com.facebook.ads.redexgen.X.Rl, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0753Rl extends K1 {
    public final /* synthetic */ InterfaceC0668Od A00;
    public final /* synthetic */ C0669Oe A01;

    public C0753Rl(C0669Oe c0669Oe, InterfaceC0668Od interfaceC0668Od) {
        this.A01 = c0669Oe;
        this.A00 = interfaceC0668Od;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C0754Rm(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
