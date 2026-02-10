package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class KQ extends Exception {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 104);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.COM_SET, -4, -4, -12, -7, -14, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.MAILBOX_CLOSE, -7, -18, 6, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -10, 0, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -5, -4, 1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -10, -5, 0, 1, -18, -7, -7, -14, -15};
    }

    public KQ() {
        super(A00(0, 28, 37));
    }
}
