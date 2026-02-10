package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kawa.Telnet;

/* renamed from: com.facebook.ads.redexgen.X.Sx, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0791Sx implements MC {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 115);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, 127, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_32, 127, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, 127, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, 127, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_16, 10, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, 35, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, 15, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT32, 15, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, 15, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, 15, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, 15, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, 29, 17, 19, Ev3Constants.Opcode.CP_NEQ8, 24, 31, 29, 27, 28, 17, 17, 21, Ev3Constants.Opcode.CP_NEQ8, 31, 26, 13, Ev3Constants.Opcode.CP_NEQ8, 23, 16, 10, 27, 12, 13, 10, 23, 10, 23, 31, 18, Ev3Constants.Opcode.CP_NEQ8, 12, 27, 9, 31, 12, 26, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OR32, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, 39, 28, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, 28, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, 10, 6, 4, Ev3Constants.Opcode.CP_LTF, 15, 8, 10, 12, 11, 6, 6, 2, Ev3Constants.Opcode.CP_LTF, 8, 13, 26, Ev3Constants.Opcode.CP_LTF, 0, 7, 29, 12, 27, 26, 29, 0, 29, 0, 8, 5, Ev3Constants.Opcode.CP_LTF, 27, 12, 30, 8, 27, 13, Ev3Constants.Opcode.MOVE16_32, 26, 12, 27, 31, 12, 27, Ev3Constants.Opcode.MOVE16_32, 26, 28, 10, 10, 12, 26, 26};
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A5c() {
        return A00(164, 36, 13);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6A() {
        return A00(0, 37, 34);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6b() {
        return A00(72, 45, 38);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6g() {
        return A00(37, 35, 119);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A6t() {
        return A00(117, 47, 82);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A7M() {
        return AdPlacementType.INTERSTITIAL.toString();
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A7d() {
        return A00(200, 51, 48);
    }

    @Override // com.facebook.ads.redexgen.X.MC
    public final String A7e() {
        return A00(Telnet.WILL, 51, 26);
    }
}
