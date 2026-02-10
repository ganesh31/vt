package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Jj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC0548Jj {
    A0B,
    A09,
    A08,
    A0A,
    A07,
    A0E,
    A0D,
    A0C,
    A02,
    A05,
    A04,
    A06,
    A03;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-101, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -98, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, -14, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.MEMORY_USAGE, -70, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -71, -75, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.READF, -75, -70, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, -65, Ev3Constants.Opcode.FILE, -75, Ev3Constants.Opcode.FILE, -75, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -72, Ev3Constants.Opcode.WRITEF, -28, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE32, -22, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.COM_SET, -31, Ev3Constants.Opcode.COM_READY, -66, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, -69, -57, Ev3Constants.Opcode.ARRAY_READ, -67, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE8, -65, Ev3Constants.Opcode.COM_READDATA, -69, Ev3Constants.Opcode.WRITE8, -66, -65, -66, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, -66, -65, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_POLARITY, -74, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.FILE, -73, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, -24, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, -33, Ev3Constants.Opcode.WRITE32, -24, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_TEST, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEDATA, -57, Ev3Constants.Opcode.COM_WRITEDATA, -57, -65, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE8, -65, Ev3Constants.Opcode.COM_WRITEDATA, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -57, Ev3Constants.Opcode.READF, -65, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_READ, -100, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POLARITY, -104, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POLARITY, -100, Ev3Constants.Opcode.OUTPUT_POLARITY, -100, -108, -97, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -108, Ev3Constants.Opcode.OUTPUT_POLARITY, -100, Ev3Constants.Opcode.OUTPUT_TEST, -104, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STOP, -97, -108, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -108, -107, -97, -104, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQF, -32, Ev3Constants.Opcode.COM_GET, -27, Ev3Constants.Opcode.WRITEF, -32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, -19, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, -31, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_READ, -22, Ev3Constants.Opcode.MAILBOX_CLOSE, -17, Ev3Constants.Opcode.MAILBOX_WRITE, -22, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READY, -9, -24, -28, Ev3Constants.Opcode.MAILBOX_WRITE, -15, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -28, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, -110, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.UI_WRITE};
    }

    static {
        A01();
    }
}
