package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.RequiresApi;

@RequiresApi(19)
/* renamed from: com.facebook.ads.redexgen.X.0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C00880d extends C01161g {
    @Override // com.facebook.ads.redexgen.X.EI, com.facebook.ads.redexgen.X.C3D
    public final void A0C(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    @Override // com.facebook.ads.redexgen.X.C3D
    public final boolean A0J(View view) {
        return view.isAttachedToWindow();
    }
}
