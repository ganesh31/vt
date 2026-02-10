package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class ST extends K1 {
    public static byte[] A01;
    public static String[] A02 = {"tqjsEEcJIl5fnT50RexN0Ul8jJNRcJH3", "bcHaNcoWvApI2nKaudb7K7xtbFjWkSY2", "iyPpS1SdU0ZqVBkmFeVqNLta6ZFg9Iqa", "UBClilIqx1CzUaWBAcSFWImK7oEyUnNj", "3QGuHwFl80gr6moaepv76MMeXXWdVHzR", "LTxBQzMWcHhaEkgA4RYqwBVdVGvYrVKd", "khQutPcnm0RXwnjsvW5BsBwBtMJWmKup", "vMJICmQj5dYIJdPu1hKuz0wH7PDNWSqy"};
    public final /* synthetic */ C0642Nd A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 100);
            String[] strArr = A02;
            if (strArr[3].charAt(18) == strArr[1].charAt(18)) {
                throw new RuntimeException();
            }
            A02[6] = "0Kfb69VsCmdvaLaP4iTMNX4D6n507IHd";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ16, 22, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT16, 22, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT8, 22, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32};
    }

    static {
        A02();
    }

    public ST(C0642Nd c0642Nd) {
        this.A00 = c0642Nd;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A08) {
            this.A00.A0M.ACz(A00(0, 24, 82));
        }
    }
}
