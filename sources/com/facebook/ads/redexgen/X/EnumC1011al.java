package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.al, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC1011al {
    A02,
    A05,
    A03,
    A04;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ32, 21, 25, 1, 26, 29, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.JR_EQ8, 127, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF};
    }

    static {
        A01();
    }
}
