package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC00870c {
    A09(A00(103, 5, 27)),
    A07(A00(90, 5, 74)),
    A03(A00(54, 8, 22)),
    A08(A00(95, 8, 13)),
    A04(A00(62, 10, 107)),
    A06(A00(81, 9, 102)),
    A05(A00(72, 9, 56));

    public static byte[] A01;
    public final String A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{19, 17, 2, 31, 5, 3, 21, 28, 23, 0, 31, 12, 27, 10, 17, 1, 26, 23, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, 22, 1, 30, 13, 4, 27, 22, 23, 29, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_16, 6, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.MOVE32_F, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE32_8, 11, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, 17, 21, 25, 31, 29, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT32};
    }

    static {
        A01();
    }

    EnumC00870c(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }
}
