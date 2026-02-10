package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.73, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public enum AnonymousClass73 {
    A09,
    A07,
    A08,
    A06,
    A05,
    A03,
    A04,
    A0B,
    A02,
    A0A;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, -66, -69, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -67, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_EQF, -68, -57, Ev3Constants.Opcode.WRITE16, -70, Ev3Constants.Opcode.ARRAY_APPEND, -67, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, -72, Ev3Constants.Opcode.OUTPUT_READY, -67, Ev3Constants.Opcode.COM_READ, -106, -100, -74, -71, -72, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -31, -24, -33, -33, -108, -106, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MATH, -104, Ev3Constants.Opcode.MATH, -102, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.FILENAME};
    }

    static {
        A01();
    }
}
