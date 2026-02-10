package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class S7 implements OL {
    public static byte[] A01;
    public static String[] A02 = {"0PGepnyvQncL93SwwJBKfYdUcygiJGu5", "mA1Oa6p2jIMu30EggfbRnzpoMhUl4ssl", "uwNPSbrm", "iNgEEx1gRKfrkJTOWqECaM4K08S9ZrIg", "vqVg9oljZl3AjvyleCGqLOYkhmYrxu", "amhtUlMIP3hZuFCKepG62aSokShv2UYv", "BTFyXEOVMEP0nOw0jY0q9zOCSLZ2OeYc", "tcCWg0XVw1JTHEC59N6ZXoklrHSl9wSv"};
    public final /* synthetic */ C02998v A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 51);
            String[] strArr = A02;
            if (strArr[0].charAt(0) == strArr[7].charAt(0)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "WujDwNVbN3bAuExlfya79vhQsxgnNgQM";
            strArr2[5] = "dVRJVduTnq2Mgx4vxcEM2Hhpe9jWwRq5";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQ16, 127, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, 127, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQF};
    }

    static {
        A01();
    }

    public S7(C02998v c02998v) {
        this.A00 = c02998v;
    }

    @Override // com.facebook.ads.redexgen.X.OL
    public final void ACB() {
        C0895Xb context = C7M.A00();
        if (context != null) {
            context.A07().A9C(A00(10, 8, 19), C02717s.A2d, new C02727t(A00(0, 10, 63)));
        }
    }
}
