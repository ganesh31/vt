package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: assets/audience_network.dex */
public enum R2 {
    A03(A01(35, 4, 104)),
    A04(A01(39, 4, 113));

    public static byte[] A01;
    public String A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-99, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STOP, -22, 15, 23, 2, 13, 10, 5, Ev3Constants.Opcode.ARRAY, 20, 6, 19, 23, 6, 19, Ev3Constants.Opcode.ARRAY, 19, 6, 20, 17, 16, 15, 20, 6, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILENAME, 20, -34, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, -29, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F};
    }

    static {
        A02();
    }

    R2(String str) {
        this.A00 = str;
    }

    public static R2 A00(String str) {
        for (R2 r2 : values()) {
            if (r2.A00.equals(str)) {
                return r2;
            }
        }
        throw new IllegalArgumentException(String.format(Locale.US, A01(4, 27, 75), str));
    }
}
