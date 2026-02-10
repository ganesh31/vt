package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.7H, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public enum C7H {
    A04,
    A05,
    A0J,
    A0C,
    A0E,
    A06,
    A0B,
    A08,
    A0M,
    A0F,
    A0G,
    A03,
    A07,
    A09,
    A0K,
    A0N,
    A0I,
    A0A,
    A0H,
    A0L,
    A0D;

    public static byte[] A00;
    public static String[] A01 = {"SXlbL1CY1HnlFue4Epuvc3q4430g41ka", "Q7EHaqXEYxiQEOiIyqjopxzkHRhZVKtw", "xNF", "uYQgnyI7xn5N5GOR4jmA1ry4yxIflSMQ", "rwtSlkdLuH5KaJR0oY6wYi8G8Rc4X5Yb", "KhrHqa8env5LHobs7dTfjp4HGZPf1i5f", "07o3NElFbIdfTqORF47AUY47", "YWtiaLPvBkX5SyS9ALyLBNGqlxgBLMMn"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[1].charAt(11) == strArr[7].charAt(11)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "W4gBMubxKiZM5LLivtLPs396PBqN8ReM";
            strArr2[0] = "lPif8zo0BCGymIa9nsJJXRn9Vdfcrwfz";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 99);
            i4++;
        }
    }

    public static void A01() {
        byte[] bArr = {Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTF, 127, 20, 25, 25, 26, 19, 23, 24, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_16, 21, 2, 2, 31, 2, 15, 18, 15, 9, 31, 30, 11, 8, 6, 15, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, 11, 12, 22, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, 28, 13, 15, 7, 13, 11, 9, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, 20, 25, 16, 5, 22, 1, 18, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16};
        String[] strArr = A01;
        if (strArr[4].charAt(5) == strArr[0].charAt(5)) {
            throw new RuntimeException();
        }
        A01[6] = "Uq";
        A00 = bArr;
    }

    static {
        A01();
    }
}
