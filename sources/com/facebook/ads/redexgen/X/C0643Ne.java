package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.facebook.ads.redexgen.X.Ne, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0643Ne {
    public static final int A00 = LL.A00();

    public static void A00(C0896Xc c0896Xc, ViewGroup viewGroup, String str) {
        new AsyncTaskC0773Sf(viewGroup, c0896Xc).A07(str);
        View view = new View(c0896Xc);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LL.A0R(view, c0896Xc);
        viewGroup.addView(view, 0);
    }
}
