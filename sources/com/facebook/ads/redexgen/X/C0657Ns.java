package com.facebook.ads.redexgen.X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: com.facebook.ads.redexgen.X.Ns, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0657Ns extends AnimatorListenerAdapter {
    public final /* synthetic */ SG A00;
    public final /* synthetic */ boolean A01;

    public C0657Ns(SG sg, boolean z) {
        this.A00 = sg;
        this.A01 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.A00.A0F.setTranslationY(0.0f);
        this.A00.A0H();
        if (this.A01 || this.A00.A0D == null) {
            return;
        }
        this.A00.A0D.destroy();
    }
}
