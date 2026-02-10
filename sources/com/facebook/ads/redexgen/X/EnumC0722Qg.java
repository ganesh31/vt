package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Qg, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC0722Qg {
    A09(A00(145, 13, 65), EnumC0724Qi.A02, true),
    A08(A00(128, 17, 7), EnumC0724Qi.A03, true),
    A07(A00(114, 14, 69), EnumC0724Qi.A03, false),
    A0A(A00(171, 23, 11), EnumC0724Qi.A03, false),
    A0B(A00(158, 13, 70), EnumC0724Qi.A03, true),
    A06(A00(97, 17, 110), EnumC0724Qi.A03, false);

    public static byte[] A03;
    public static String[] A04 = {"5nlxAwyA", "XE2Zsycz8fD7h8FgdoKIBt2o6qMFmPIY", "ofhaw7uVp81FR8wRHHXoQVmraV", "Aw6MVAVF6astqfly", "IHvRq", "3UILp2hbsByEPqyl", "Bb0lGURQLUOEhbLX0rukWyrGFqKWpMNP", "bqLym"};
    public EnumC0724Qi A00;
    public String A01;
    public boolean A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[0].length() == 21) {
                throw new RuntimeException();
            }
            A04[6] = "L2okF1EslEaalsNeHTyc5h4gzS7LeSXc";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 64);
            i4++;
        }
    }

    public static void A01() {
        A03 = new byte[]{Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -68, Ev3Constants.Opcode.READ16, -66, -71, -75, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -72, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -72, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -71, -24, -25, -29, -10, -9, -12, -25, 1, -27, -15, -16, -24, -21, -23, -102, -106, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READ_US, -105, Ev3Constants.Opcode.TIMER_READ_US, -104, -98, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.KEEP_ALIVE, -103, -100, -105, Ev3Constants.Opcode.BP3, -98, -99, -57, Ev3Constants.Opcode.ARRAY_READ, -72, -70, -68, Ev3Constants.Opcode.ARRAY_APPEND, -68, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.FILE, -69, Ev3Constants.Opcode.READ32, -6, -4, -17, -16, -17, -2, -19, -14, -17, -18, 9, -21, -18, 9, -4, -17, -3, -6, -7, -8, -3, -17, -3, -71, -69, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -67, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.READ8, -66, -69, -75, -68, 16, 23, 18, 18, 19, 32, 13, Ev3Constants.Opcode.OR32, 29, 25, 19, 28, 13, 23, 28, 20, 29, -21, -22, -26, -7, -6, -9, -22, -28, -24, -12, -13, -21, -18, -20, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -75, -69, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -74, -71, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_READ, -69, -70, -15, -19, -30, -28, -26, -18, -26, -17, -11, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -22, -27, -12, -10, -8, -21, -20, -21, -6, -23, -18, -27, -5, -8, -14, -7, -69, -67, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -65, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.JR_GTEQ8, -67, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -66, -69, -70, -71, -66, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -66};
    }

    static {
        A01();
    }

    EnumC0722Qg(String str, EnumC0724Qi enumC0724Qi, boolean z) {
        this.A01 = str;
        this.A00 = enumC0724Qi;
        this.A02 = z;
    }

    public final EnumC0724Qi A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A01;
    }

    public final boolean A04() {
        return this.A02;
    }
}
