package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class IJ {
    public static byte[] A00;
    public static String[] A01 = {"z7fl6yLDnX", "I6ms8PC1R", "9l2yniCsNs", "ncU3wODxdj", "6", "W2f8yLUdf", "uAQeVH6Pts8Oja8tshXK2PPYPpxDyirV", "v"};

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 46);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, 19, 22, 28, 5, Ev3Constants.Opcode.RL16, 7, 1, 23, Ev3Constants.Opcode.RL16, 20, 16, Ev3Constants.Opcode.CP_LT32, 19, Ev3Constants.Opcode.RL16, 27, 22, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ16, 27, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ8};
        String[] strArr = A01;
        if (strArr[3].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "p5GsoscRd";
        strArr2[5] = "RXaFE6KJ1";
    }

    static {
        A03();
    }

    public static long A00(Context context) {
        return IK.A0P(context).A2J(A02(29, 25, 4), -1L);
    }

    public static long A01(Context context) {
        return IK.A0P(context).A2J(A02(131, 31, 5), -1L);
    }

    public static boolean A04(Context context) {
        return IK.A0P(context).A2N(A02(54, 39, 15), true);
    }

    public static boolean A05(Context context) {
        return IK.A0P(context).A2N(A02(0, 29, 11), false);
    }

    public static boolean A06(Context context) {
        return IK.A0P(context).A2N(A02(93, 16, 92), false);
    }

    public static boolean A07(Context context) {
        return IK.A0P(context).A2N(A02(109, 22, 1), false);
    }
}
