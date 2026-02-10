package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum IT {
    A07,
    A08,
    A05,
    A06,
    A04,
    A03;

    public static byte[] A00;
    public static String[] A01 = {"CoeI5qxpy1nzBU2HqPuBP2EjNKXl", "2QVULSr2cnp6GdJqlDXRW8b5XXXh3hMX", "813w1lpmsq", "162t", "yQveOSeoJgK3GG", "9w5E8CzY6m1n4hygXrseg7VRB7EsZT51", "L2DlJsKGhh650sdNsXzHdsi3nonkomMk", "9e896LaDKrRwUGEGxpikTCFLA2EDc0Ve"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{0, -5, 3, 6, -1, -2, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, -70, -67, -75, -75, -73, -68, -75, Ev3Constants.Opcode.WRITE16, -70, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILE, -73, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READY, -75, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_SPEED, -99, -99, -101, -102, -73, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -75, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -75, Ev3Constants.Opcode.OUTPUT_STEP_SPEED};
        if (A01[2].length() == 4) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[1] = "Y6chWCHiEHN0DdaKB8VVwvMQijKJ1yIC";
        strArr[6] = "jbJMvCo49VWYI4oJAoDoWItgvmTGViMF";
    }

    static {
        A01();
    }
}
