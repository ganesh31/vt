package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class YF extends AbstractC00980o {
    public static byte[] A03;

    @Nullable
    public View A00;
    public final C5A A01;
    public final C0411Dv A02;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-23, 7, 20, 20, 21, 26, Ev3Constants.Opcode.FILENAME, 22, 24, 11, 25, 11, 20, 26, Ev3Constants.Opcode.FILENAME, 20, 27, 18, 18, Ev3Constants.Opcode.FILENAME, 7, 10, -4, 15, 11, 29};
    }

    public YF(C5A c5a) {
        this.A02 = c5a.A09();
        this.A01 = c5a;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0C() {
        this.A02.A0E().A3e();
        C0556Js.A00(new YH(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0D() {
        this.A02.A0E().A3h();
        C0556Js.A00(new YG(this));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0E(View view) {
        if (view != null) {
            this.A02.A0E().A3g();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if (this.A00 instanceof C0775Sh) {
                JH.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            C0435Et controller = this.A01.A08();
            if (controller != null) {
                controller.A0H();
            }
            C0556Js.A00(new YI(this));
            C5A c5a = this.A01;
            c5a.A0B(c5a.A07(), this.A00);
            if (Build.VERSION.SDK_INT >= 18 && IK.A10(this.A01.A07().getContext())) {
                final N8 n8 = new N8();
                this.A01.A0D(n8);
                n8.A0C(this.A01.getPlacementId());
                n8.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0G() != null) {
                    n8.A09(this.A01.A08().A0G().A0C());
                }
                View view2 = this.A00;
                if (view2 instanceof C0775Sh) {
                    n8.A0A(((C0775Sh) view2).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.facebook.ads.redexgen.X.5J
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view3) {
                        if (this.A00.A00 != null) {
                            n8.setBounds(0, 0, this.A00.A00.getWidth(), this.A00.A00.getHeight());
                            n8.A0D(!r1.A0E());
                        }
                        return true;
                    }
                });
                this.A00.getOverlay().add(n8);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, 113));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0F(InterfaceC00970n interfaceC00970n) {
        this.A02.A0E().A3f(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0G(JA ja) {
        this.A02.A0E().A2b(LC.A01(this.A01.A04()), ja.A03().getErrorCode(), ja.A04());
        C0556Js.A00(new YJ(this, ja));
    }
}
