package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.7I, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public enum C7I {
    A08,
    A0B,
    A0G,
    A05,
    A0F,
    A0E,
    A0H,
    A04,
    A0C,
    A06,
    A09,
    A0I,
    A07,
    A0A,
    A0D,
    A03;

    public static byte[] A00;
    public static String[] A01 = {"ErY0P3cLXtwrTQQ8AaevOJsLoOIjf8Vw", "5r0t8dyi", "9auVm36bokeF7hBifK", "Yb4G3rkI5nMioq4UjOOwWhO2qlazISB5", "UwkWzl2MRtUAPiPmZ2pCt01Egbad", "smzz0KdPRXZYPP4XACCeK52FLPVIfRsV", "AKjKXgMsYucWUUC1InTc", "yyhqIOp1fbaB9n9gzG"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[1].length() == 7) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[5] = "N6xF9rR52YV8YEOBA61RWKACjwLFpOal";
            strArr[0] = "9lI84e7XMJCEHu7uA5OKUKZwzRXjipC4";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 41);
            i4++;
        }
    }

    public static void A01() {
        A00 = new byte[]{-97, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.BP2, -105, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.RANDOM, -103, -99, -110, -104, -105, Ev3Constants.Opcode.OUTPUT_READ, -103, Ev3Constants.Opcode.BP2, -101, Ev3Constants.Opcode.BP2, -106, Ev3Constants.Opcode.RANDOM, -99, Ev3Constants.Opcode.RANDOM, -101, -105, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_RESET, -98, -101, -107, -101, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -98, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_TEST, -105, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -108, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POLARITY, -96, -106, -69, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_WRITE, -65, -71, -65, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILENAME, -69, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, -72, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, -70, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, -57, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_SPEED, -97, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -69, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -69, -98, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_READY, -96, -29, -25, -22, -26, -29, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, -18, -7, -17, -22, -22, -33, -20, -7, Ev3Constants.Opcode.MAILBOX_READY, -23, -17, -24, -34, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP0, -101, -110, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.BP0, -127, -67, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ8, -74, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.FILENAME, -65, -75, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_START, -75, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -104, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.TIMER_READ_US, -100, Ev3Constants.Opcode.BP3, -104, Ev3Constants.Opcode.READ32, -67, Ev3Constants.Opcode.READF, -57, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ32, -69, -67, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE32, -71, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY, -71, -70, Ev3Constants.Opcode.ARRAY_APPEND, -67, Ev3Constants.Opcode.COM_SET, -57, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READY, -65, -70, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -68, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -71, -65, -72, Ev3Constants.Opcode.OUTPUT_STEP_SPEED};
    }

    static {
        A01();
    }
}
