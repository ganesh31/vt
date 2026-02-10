package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* renamed from: com.facebook.ads.redexgen.X.Nj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0648Nj {
    public static AbstractC0647Ni A00(final C0651Nm c0651Nm, @Nullable Bundle bundle, boolean z) {
        AbstractC0647Ni sn;
        C1C c1cA0h = c0651Nm.A04().A0h();
        double dA00 = C0645Ng.A00(c1cA0h);
        boolean zA0N = c0651Nm.A04().A0h().A0N();
        final boolean zA06 = C0645Ng.A06(c0651Nm.A00(), c0651Nm.A01(), dA00);
        AbstractC00900f abstractC00900fA00 = C00910g.A00(c0651Nm.A05(), c0651Nm.A06(), "", KT.A00(c0651Nm.A04().A0h().A0F().A05()), new HashMap());
        boolean z2 = !TextUtils.isEmpty(c1cA0h.A0D().A08());
        if (IK.A1Q(c0651Nm.A05())) {
            c0651Nm.A05().A0A().AFp(c0651Nm.A02(), c0651Nm.A04().A0m(), z2);
        }
        if (zA0N && (abstractC00900fA00 instanceof FC)) {
            sn = new SG(c0651Nm);
        } else if (z2) {
            sn = new AnonymousClass93(c0651Nm);
        } else if (!z2 && IK.A1z(c0651Nm.A05())) {
            sn = new SR(c0651Nm, zA06) { // from class: com.facebook.ads.redexgen.X.94
                public static final int A02 = Resources.getSystem().getDisplayMetrics().widthPixels;
                public final View A00;
                public final boolean A01;

                {
                    super(c0651Nm, true);
                    this.A01 = zA06;
                    this.A00 = c0651Nm.A02();
                    A0g();
                    if (this.A01) {
                        addView(c0651Nm.A02(), new RelativeLayout.LayoutParams(-1, -1));
                    } else {
                        FrameLayout frameLayout = new FrameLayout(c0651Nm.A05());
                        RelativeLayout.LayoutParams insideContainerParams = new RelativeLayout.LayoutParams(-1, -1);
                        insideContainerParams.addRule(2, getAdDetailsView().getId());
                        frameLayout.setLayoutParams(insideContainerParams);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 17;
                        layoutParams.setMargins(AbstractC0647Ni.A07, 0, AbstractC0647Ni.A07, 0);
                        frameLayout.addView(this.A00, layoutParams);
                        addView(frameLayout);
                    }
                    if (this.A00 != null && IK.A13(getAdContextWrapper())) {
                        this.A00.setOnClickListener(new ViewOnClickListenerC0652Nn(this));
                    }
                    getAdDetailsView().bringToFront();
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
                public final boolean A02() {
                    return this.A01 && super.A02();
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
                public final boolean A0D() {
                    return this.A01 && super.A02();
                }

                @Override // com.facebook.ads.redexgen.X.SR, com.facebook.ads.redexgen.X.AbstractC0647Ni
                public final void A0c(C1C c1c, String str, double d, @Nullable Bundle bundle2) {
                    super.A0c(c1c, str, d, bundle2);
                    if (!this.A01 && d > 0.0d) {
                        int mediaHeight = (int) ((A02 - (AbstractC0647Ni.A07 * 2)) / d);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, mediaHeight);
                        layoutParams.gravity = 17;
                        int i = AbstractC0647Ni.A07;
                        int mediaHeight2 = AbstractC0647Ni.A07;
                        layoutParams.setMargins(i, 0, mediaHeight2, 0);
                        this.A00.setLayoutParams(layoutParams);
                    }
                }

                @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
                public final boolean A0d() {
                    return this.A01;
                }
            };
        } else if (zA06) {
            sn = new SQ(c0651Nm, c0651Nm.A00() == 2);
        } else {
            sn = new SN(c0651Nm, C0645Ng.A04(dA00));
        }
        if (z) {
            sn.A0c(c1cA0h, c0651Nm.A04().A0m(), dA00, bundle);
        }
        return sn;
    }
}
