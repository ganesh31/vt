package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class UI implements InterfaceC0526Im {
    public static byte[] A04;
    public static String[] A05 = {"Y66c6k3Hy3UvBBfpHck", "fJ4NdAtGEgbYsoLarolV0m2U2ouke5wB", "RcyYmVgVLeSkKDa12w3", "KskJyNeVQ7IEAjxWCckPmucmu9amULkO", "1ed8Y", "R", "mHN6PRZU6o6WB3AjYfdaJfhjKiNadrGW", "OPv53LJXnFYa9uQB3GUlIx9f3blXJ2fU"};
    public static final String A06;

    @Nullable
    public UJ A00;

    @Nullable
    public C1030b9<IQ, IV> A01;
    public final C0895Xb A02;
    public final C1024b3 A03 = C1024b3.A01();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A05[1].charAt(19) != 'V') {
                throw new RuntimeException();
            }
            A05[1] = "obfng8wQuS9GtxnUf86VO2yIawxGqzEf";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 105);
            i4++;
        }
    }

    public static void A02() {
        A04 = new byte[]{-29, -9, -12, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -4, -12, -13, -8, -16, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -14, 1, -12, -16, 3, -8, 5, -12, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, 5, -8, -12, 6, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -8, 2, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -3, 4, -5, -5, -67, -57, -32, -28, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_TEST, -27, -26, Ev3Constants.Opcode.COM_WRITEFILE, -28, Ev3Constants.Opcode.MAILBOX_TEST, -32, Ev3Constants.Opcode.MAILBOX_WRITE, -110, Ev3Constants.Opcode.COM_GET, -110, -32, -25, -34, -34, -110, Ev3Constants.Opcode.COM_TEST, -28, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, -26, Ev3Constants.Opcode.MAILBOX_TEST, -24, Ev3Constants.Opcode.COM_WRITEFILE, -110, -24, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEFILE, -23, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, 6, 25, 21, 39, 32, 31, 25, 30, Ev3Constants.Opcode.AND8, -12, 17, Ev3Constants.Opcode.AND8, 17, Ev3Constants.Opcode.COM_READY, 25, 35, Ev3Constants.Opcode.COM_READY, 30, Ev3Constants.Opcode.AND16, 28, 28, Ev3Constants.Opcode.COM_READDATA, 4, -10, -12, 0, -1, -11, -16, -12, -7, -14, -1, -1, -10, -3};
    }

    static {
        A02();
        A06 = UI.class.getSimpleName();
    }

    public UI(C0895Xb c0895Xb) {
        this.A02 = c0895Xb;
    }

    private void A01() {
        this.A02.A07().A9C(A00(89, 14, 40), 3600, new C02727t(A00(67, 22, 71)));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0526Im
    public final void AAg() {
        C1030b9<IQ, IV> c1030b9 = this.A01;
        if (c1030b9 != null) {
            c1030b9.A03.A00();
        } else {
            A01();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0526Im
    public final void ADA() {
        C1030b9<IQ, IV> c1030b9 = this.A01;
        if (c1030b9 != null) {
            c1030b9.A03.A03();
        } else {
            A01();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0526Im
    public final void AFe(@Nullable View view) {
        if (this.A01 == null) {
            this.A02.A07().A9C(A00(89, 14, 40), 3600, new C02727t(A00(32, 35, 9)));
            return;
        }
        this.A03.A04(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0526Im
    public final void AFp(@Nullable View view, String str, boolean z) {
        AFq(view, str, z, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0526Im
    public final void AFq(@Nullable View view, String str, boolean z, boolean z2) {
        AFr(view, str, z, z2, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0526Im
    public final void AFr(@Nullable View view, String str, boolean z, boolean z2, boolean z3) {
        if (view != null) {
            this.A00 = new UJ(view);
            this.A03.A06(this.A00, view);
            if (z2) {
                UJ uj = this.A00;
                String[] strArr = A05;
                if (strArr[0].length() != strArr[2].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A05;
                strArr2[0] = "hwPcHACCkDldKsuu7a1";
                strArr2[2] = "KVS16a9OP0E0NreE4Vx";
                uj.A03();
            }
            this.A01 = C1030b9.A00(new IQ(this.A02, view, str, z, z3), new IV(), A06).A05(new UK(new UH())).A06();
            this.A03.A05(view, this.A01);
            return;
        }
        this.A02.A07().A9C(A00(89, 14, 40), 3600, new C02727t(A00(0, 32, 38)));
    }
}
