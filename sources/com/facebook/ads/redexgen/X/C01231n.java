package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01231n {
    public static byte[] A00;
    public static String[] A01 = {"kdNZsDbIr2FjUgQ6", "G4tbE8YXKkBHtbRzjHgF1iVs8BhQX3ki", "rgsd1nh14jUfY0oEDkCzVbJlkUwrdBXO", "6d8i19T6TQ9xRiUYh6SOmARBfT83lkdi", "2FsjHYpAfMpiihTdUse", "xtyrzkpFCSmXtl0pVvZtRxgukiiALNOU", "PnjWz3Ubzat8tEiN6RTB47L4MZQANY1H", "IONaBzwOxfylvpW8Ch"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[6].charAt(12) != strArr[5].charAt(12)) {
                break;
            }
            A01[2] = "wyIfRhN1EoOdsBbK5VRzuRP5Lc7uqmgb";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 100);
            if (A01[0].length() == 15) {
                break;
            }
            String[] strArr2 = A01;
            strArr2[3] = "fUzr4JaNgjTtoWHz8k6HkVts9HpSP1Qi";
            strArr2[1] = "zuQx1GaumRIGoFj6MrcQJkCLkICnzrhi";
            bArrCopyOfRange[i4] = b;
            i4++;
        }
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.OUTPUT_READ, -30, -18, -25, -26};
    }

    static {
        A01();
    }

    public static void A02(C0896Xc c0896Xc, AbstractC0961Zs abstractC0961Zs, boolean z, InterfaceC01211l interfaceC01211l) {
        if (!IK.A1a(c0896Xc)) {
            C6M c6m = new C6M(c0896Xc);
            C1X c1xA06 = abstractC0961Zs.A0h().A0D().A06();
            c6m.A0d(new C0522Ii(abstractC0961Zs.A0m(), c0896Xc.A09()));
            if (c1xA06 == null) {
                interfaceC01211l.ABz(AdError.CACHE_ERROR);
                return;
            }
            if (c1xA06.A0J()) {
                interfaceC01211l.AC0();
                if (A01[2].charAt(7) != '1') {
                    throw new RuntimeException();
                }
                A01[0] = "84TqyqDRqUmJCVM8";
                return;
            }
            C6I c6i = new C6I(c1xA06.A0E(), abstractC0961Zs.A0L(), abstractC0961Zs.A0K());
            c6i.A04 = true;
            if (IK.A1T(c0896Xc)) {
                c6i.A03 = A00(0, 5, 22);
            }
            int i = C01201k.A00[c1xA06.A09().ordinal()];
            if (i == 1 || i == 2) {
                c6m.A0X(c6i);
            }
            c6m.A0b(new C6K(abstractC0961Zs.A0k().A01(), -1, -1, abstractC0961Zs.A0L(), abstractC0961Zs.A0K()));
            c6m.A0b(new C6K(c1xA06.A0D(), -1, -1, abstractC0961Zs.A0L(), abstractC0961Zs.A0K()));
            c6m.A0W(new C0949Zg(c0896Xc, interfaceC01211l, c6m, c1xA06, z), new C6F(abstractC0961Zs.A0L(), abstractC0961Zs.A0K()));
            return;
        }
        interfaceC01211l.AC0();
    }
}
