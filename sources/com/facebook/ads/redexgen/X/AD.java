package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class AD extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{35, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.INIT_BYTES, 35, Ev3Constants.Opcode.CP_LT8, 7, 12, 5, 10, 10, 1, 8, 23, Ev3Constants.Opcode.CP_LT8, 13, 10, Ev3Constants.Opcode.CP_LT8, 1, 10, 7, 11, 0, 13, 10, 3, Ev3Constants.Opcode.CP_LT8, 18, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR16, 35, 43, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTF};
    }

    public AD(int i, int i2, int i3) {
        super(A00(27, 18, 32) + i + A00(0, 5, 100) + i2 + A00(5, 22, 3) + i3);
    }
}
