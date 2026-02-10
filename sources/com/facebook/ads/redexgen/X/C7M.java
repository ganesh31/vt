package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.7M, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C7M {
    public static final AtomicReference<C0895Xb> A00 = new AtomicReference<>();

    @Nullable
    public static C0895Xb A00() {
        return A00.get();
    }

    public static void A01(C0895Xb c0895Xb) {
        if (c0895Xb == null) {
            return;
        }
        A00.compareAndSet(null, c0895Xb);
    }
}
