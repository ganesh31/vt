package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum R1 {
    A03(A00(10, 4, 24)),
    A04(A00(14, 6, 108));

    public static byte[] A01;
    public String A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-22, -19, -16, -16, -70, -75, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_START, -71, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, -29, -29, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_8};
    }

    static {
        A01();
    }

    R1(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }
}
