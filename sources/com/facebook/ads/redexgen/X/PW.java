package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: assets/audience_network.dex */
public class PW extends AnimatorListenerAdapter {
    public final /* synthetic */ C0554Jq A00;

    public PW(C0554Jq c0554Jq) {
        this.A00 = c0554Jq;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.A00.A00.setVisibility(8);
    }
}
