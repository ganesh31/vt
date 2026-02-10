package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class D2 extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 110);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, 2, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, 2, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, 2, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, 2, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, 2, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ16};
    }

    public D2(Throwable th) {
        super(A00(0, 39, 116), th);
    }
}
