package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum PF {
    A06(101),
    A09(102),
    A0A(103),
    A07(104),
    A08(105),
    A05(106),
    A04(107),
    A03(108);

    public static byte[] A01;
    public final int A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{9, 30, 1, 18, 5, 20, 15, 31, 4, 9, 18, 2, 3, 18, 9, 8, 30, 25, 31, 2, 20, 8, 31, 0, 19, 4, 21, 14, 30, 5, 8, 19, 31, 7, 5, 28, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_F, 35, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16, 23, 28, 14, 6, 15, 16, 29, 28, 22, 6, 16, 23, 13, 28, 11, 10, 13, 16, 13, 16, 24, 21, 6, 23, 30, 13, 6, 27, 12, 13, 13, 22, 23, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, 43, Ev3Constants.Opcode.AND8, 43, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16};
    }

    static {
        A01();
    }

    PF(int i) {
        this.A00 = i;
    }

    public final int A02() {
        return this.A00;
    }
}
