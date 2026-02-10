package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* loaded from: assets/audience_network.dex */
public final class NJ {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.2L] */
    public static C2L A00(final C0651Nm c0651Nm, final C0808Tp c0808Tp, final String str, final C03109g c03109g) {
        final boolean z = true;
        return new C9D(c0651Nm, c0808Tp, z, str, c03109g) { // from class: com.facebook.ads.redexgen.X.2L

            @Nullable
            public ViewOnClickListenerC0768Sa A00;

            @Nullable
            public C0677On A01;
            public final InterfaceC0514Ia A02 = this.A0I.A05().A01().A09();
            public final C0808Tp A03;
            public final C03109g A04;
            public final String A05;
            public static final int A07 = (int) (Kk.A02 * (-4.0f));
            public static final int A06 = (int) (Kk.A02 * 6.0f);

            {
                this.A03 = c0808Tp;
                this.A05 = str;
                this.A04 = c03109g;
                this.A03.A1K(this);
            }

            @Override // com.facebook.ads.redexgen.X.SF
            public void setupNativeCtaExtension(C0677On c0677On) {
                this.A01 = c0677On;
                int iA0L = IK.A0L(this.A0I.A05());
                C1L c1lA01 = this.A03.A0z().A0g().A01();
                this.A00 = new ViewOnClickListenerC0768Sa(this.A0I.A05(), this.A03.A0z().A0G(), c1lA01, this.A02, C0637My.getDummyListener(), this.A04.A0c(), this.A03.A19());
                this.A00.setCta(c0677On.A03().A0F(), this.A05, new HashMap());
                this.A03.A1K(this.A00);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                if (iA0L == 1) {
                    layoutParams.addRule(12);
                    ViewOnClickListenerC0768Sa viewOnClickListenerC0768Sa = this.A00;
                    int i = A06;
                    int extensionVariant = c1lA01.A09(false);
                    LL.A0P(viewOnClickListenerC0768Sa, i, 5, extensionVariant);
                    ((C9D) this).A06.addView(this.A00, layoutParams);
                    return;
                }
                if (iA0L != 2) {
                    return;
                }
                int extensionVariant2 = ((C9D) this).A06.getId();
                layoutParams.addRule(3, extensionVariant2);
                int extensionVariant3 = A07;
                layoutParams.setMargins(0, extensionVariant3, 0, 0);
                addView(this.A00, 0, layoutParams);
                ((C9D) this).A06.bringToFront();
            }
        };
    }

    public static C9D A01(C0651Nm c0651Nm, String str, C0745Rd c0745Rd) {
        return new C9D(c0651Nm, true, str, c0745Rd);
    }
}
