package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum IU {
    A03,
    A02;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, 39, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16};
    }

    static {
        A01();
    }
}
