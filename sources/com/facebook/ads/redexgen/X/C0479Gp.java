package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Gp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0479Gp extends IOException {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.ARRAY_READ, -70, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MEMORY_USAGE, -70, -72, Ev3Constants.Opcode.READ16, -70, -71, Ev3Constants.Opcode.JR_LTEQ16};
    }

    public C0479Gp(Throwable th) {
        super(A00(2, 11, 64) + th.getClass().getSimpleName() + A00(0, 2, 15) + th.getMessage(), th);
    }
}
