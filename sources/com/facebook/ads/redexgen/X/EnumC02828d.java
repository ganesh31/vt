package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC02828d {
    A02,
    A04,
    A03;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, 35, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF};
    }

    static {
        A01();
    }
}
