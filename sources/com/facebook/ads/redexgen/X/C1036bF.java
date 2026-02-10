package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.bF, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1036bF {
    public static byte[] A00;
    public static String[] A01 = {"gK21opX6pdVXzizTr5B569byzifByDT1", "VXUYBRMamhge5PldHXwCUhQsvqUwyGaK", "A9eN1weHgCPL1SkQ3ZXjYtrHuOy08x6Y", "MZbjV39kBt4hAqLFGwVFLXlTEV84r4gZ", "MdBS2JQ6", "f1VlKL6T46QLbXXjKJzzCBeajzTILabi", "uaXBHv2Fpyp6t9CjlnIdC1IJtF0IP5s0", "SVJaljzXeB5Am8n"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 57);
            String[] strArr = A01;
            if (strArr[1].charAt(18) == strArr[2].charAt(18)) {
                throw new RuntimeException();
            }
            A01[4] = "X228u0Qr";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-69, -67, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_GET, -71, Ev3Constants.Opcode.READ16, -68, Ev3Constants.Opcode.ARRAY_APPEND, -65, -67, Ev3Constants.Opcode.WRITE32, -71, Ev3Constants.Opcode.ARRAY_READ, -66, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_GET, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, -25, -24, Ev3Constants.Opcode.MAILBOX_WRITE, -30, Ev3Constants.Opcode.MAILBOX_WRITE, -26, Ev3Constants.Opcode.COM_GET, -25, Ev3Constants.Opcode.MAILBOX_WRITE, -24, -24, -26, -15, -15, -28, -18, -20, -13, -12, -9, -22, -23, 6, 19, 19, 16, 19, 0, 4, 16, 5, 6, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE8, -25, -6, -27, -25, -14, -10, -21, -15, -16, 22, 15, Ev3Constants.Opcode.OR16, 13, 16, 23, 18, 16, 9, 27, 7, 11, 23, 22, 28, 26, 23, 20, 20, 13, 26, -70, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, -69, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, -73, Ev3Constants.Opcode.FILE, -73, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -97, -73, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_RESET, -74, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_SPEED, -73, -24, -32, -31, -34, -29, -24, -14, -32, -31, -21, -28, -29, -34, -31, -8, -34, -26, -22, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, -68, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -68, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -65, -68, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -57, -72, -73, -29, -19, Ev3Constants.Opcode.MAILBOX_WRITE, -22, -17, Ev3Constants.Opcode.MAILBOX_READY, -26, -29, Ev3Constants.Opcode.MAILBOX_CLOSE, 10, 13, -1, 2, -3, 18, 7, 11, 3, -3, 11, 17, -67, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, -70, -65, -72, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.MEMORY_USAGE, -74, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, -66, -67, Ev3Constants.Opcode.ARRAY_WRITE, -70, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READ8, -57, -72, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITEF, -66, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MEMORY_USAGE, -70, Ev3Constants.Opcode.COM_WRITEDATA, -72, Ev3Constants.Opcode.WRITE8, -66, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_POLARITY, -100, -98, -96, Ev3Constants.Opcode.OUTPUT_READ, -96, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -102, Ev3Constants.Opcode.OUTPUT_POWER, -97, 6, 2, -9, -7, -5, 3, -5, 4, 10, -11, 10, 15, 6, -5, Ev3Constants.Opcode.AND16, 24, 20, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -97, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -97, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -103, Ev3Constants.Opcode.OUTPUT_STOP, -98, -71, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -75, -67, Ev3Constants.Opcode.OUTPUT_SPEED, -72, Ev3Constants.Opcode.OUTPUT_POSITION, -71, -69, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -70, -2, -10, -12, -5, -22, -3, -16, -20, -2, -6, -7, Ev3Constants.Opcode.READ32, 35, 22, 18, Ev3Constants.Opcode.AND8, 12, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 29, 18, -24, Ev3Constants.Opcode.MAILBOX_TEST, -27, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_TEST, -34, Ev3Constants.Opcode.MAILBOX_TEST, -26, -21};
    }

    static {
        A01();
    }
}
