package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum L9 {
    A08(0),
    A07(0),
    A06(1),
    A03(2),
    A04(3),
    A05(4);

    public static byte[] A01;
    public final int A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -96, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STOP, -67, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.MAILBOX_READY, -34, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, -18, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, -27, -70, Ev3Constants.Opcode.WRITE16, -26, -24, Ev3Constants.Opcode.MAILBOX_TEST, -30, -27, -34, -8, -30, -25, -19, -34, -21, -25, -34, -19, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_START, -99, -34, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_OPEN, -32, Ev3Constants.Opcode.COM_WRITEFILE};
    }

    static {
        A01();
    }

    L9(int i) {
        this.A00 = i;
    }
}
