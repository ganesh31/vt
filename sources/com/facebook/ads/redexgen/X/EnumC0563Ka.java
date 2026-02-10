package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Ka, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC0563Ka {
    A04,
    A03,
    A02;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-68, Ev3Constants.Opcode.ARRAY, -68, -57, -68, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -65, -68, Ev3Constants.Opcode.WRITE16, -72, -73, -13, -8, -13, -2, -13, -21, -10, -13, 4, -13, -8, -15, 24, 25, 30, Ev3Constants.Opcode.XOR16, 19, 24, 19, 30, 19, 11, 22, 19, Ev3Constants.Opcode.AND8, 15, 14};
    }

    static {
        A01();
    }
}
