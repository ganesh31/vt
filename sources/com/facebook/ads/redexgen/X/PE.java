package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum PE {
    A06(0),
    A08(1),
    A09(2),
    A03(3),
    A05(4),
    A07(5),
    A04(6),
    A0A(7),
    A0B(10);

    public static byte[] A01;
    public final int A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.ARRAY, -74, -70, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STOP, -100, -101, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -73, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -72, -69, -67, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -66, -66, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -70, -71};
    }

    static {
        A01();
    }

    PE(int i) {
        this.A00 = i;
    }
}
