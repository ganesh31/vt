package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: assets/audience_network.dex */
public class PV extends AnimatorListenerAdapter {
    public final /* synthetic */ C02426i A00;

    public PV(C02426i c02426i) {
        this.A00 = c02426i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A00.A04.postDelayed(new C0558Ju(this), 2000L);
    }
}
