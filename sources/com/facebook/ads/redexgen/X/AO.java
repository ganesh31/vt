package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class AO extends Exception {
    public static byte[] A01;
    public static String[] A02 = {"LLL1AZ8LOai", "2B7qWnr6lboK1kzNzncdoP0B0brMv5Si", "Q6PB2WDRc4LRgt1IrB9ncLf4ycwP07EY", "7CWVV5CGm74gAvba93StX50LTK78ikzM", "ynv3Ef9TkO7iFkFcQiaLVAQ", "TH7Ylqo7zGIsqo5phZR", "ycuhnMWtVGGkzzPjnxpnYEgK0npEXwg2", "tZyIzHWr5GKf5F95sWHTJWAqY8lomPh4"};
    public final int A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[0].length() == 27) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[2] = "6WQS05Wn9adH8q8wYpq1YrK9XoQHj10A";
            strArr[3] = "Vk4pv7cTpcIIvcYbjBZcz8uea28NHwOt";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 95);
            i4++;
        }
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_READ, -100, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -33, -34, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEFILE, -104, Ev3Constants.Opcode.WRITE32, 2, -15, -10, -4, -31, -1, -18, -16, -8, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -10, -5, -10, 1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -13, -18, -10, -7, -14, -15, -57, Ev3Constants.Opcode.OUTPUT_TIME_POWER};
    }

    static {
        A01();
    }

    public AO(int i, int i2, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(A00(12, 24, 46));
        sb.append(i);
        sb.append(A00(3, 9, 17));
        sb.append(i2);
        String strA00 = A00(1, 2, 68);
        sb.append(strA00);
        sb.append(i3);
        sb.append(strA00);
        sb.append(i4);
        sb.append(A00(0, 1, 29));
        super(sb.toString());
        this.A00 = i;
    }
}
