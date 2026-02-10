package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum J1 {
    A06(-1, 100, 1, 0),
    A07(-1, 120, 2, 1),
    A08(-1, 300, 3, 2),
    A09(-1, 400, 4, 3),
    A0A(-1, 50, 5, 4),
    A0B(-1, -1, 6, 5);

    public static byte[] A04;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-110, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.COM_READ, -110, -98, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.ARRAY, -66, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TEST, -65, -68, Ev3Constants.Opcode.FILE, -66, -65, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, -24, -67, -71, -71, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -98, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQF, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TEST, -70, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_READY, -65, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TEST};
    }

    static {
        A02();
    }

    J1(int i, int i2, int i3, int i4) {
        this.A03 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A00 = i4;
    }

    public static J1 A00(int i) {
        for (J1 j1 : values()) {
            if (j1.A00 == i) {
                return j1;
            }
        }
        return null;
    }

    public final int A03() {
        return this.A01;
    }

    public final int A04() {
        return this.A02;
    }

    public final int A05() {
        return this.A03;
    }
}
