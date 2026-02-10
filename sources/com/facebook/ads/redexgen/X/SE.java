package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* loaded from: assets/audience_network.dex */
public class SE implements N9 {
    public final WeakReference<AbstractC03018x> A00;

    public SE(AbstractC03018x abstractC03018x) {
        this.A00 = new WeakReference<>(abstractC03018x);
    }

    @Override // com.facebook.ads.redexgen.X.N9
    public final void ABA(boolean z) {
        AbstractC03018x cardLayout = this.A00.get();
        if (cardLayout != null) {
            cardLayout.A06 = z;
            cardLayout.A03();
        }
    }
}
