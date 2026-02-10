package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* renamed from: com.facebook.ads.redexgen.X.Hl, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0501Hl implements Comparator<C0502Hm> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C0502Hm c0502Hm, C0502Hm c0502Hm2) {
        if (c0502Hm.A00 < c0502Hm2.A00) {
            return -1;
        }
        return c0502Hm2.A00 < c0502Hm.A00 ? 1 : 0;
    }
}
