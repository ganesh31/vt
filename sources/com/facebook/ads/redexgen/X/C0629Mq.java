package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Mq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0629Mq {
    public static byte[] A08;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final String A07;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{5, 14, 12, Ev3Constants.Opcode.MOVEF_32, 2, 14, 15, 21, 4, 15, 21, Ev3Constants.Opcode.MOVEF_32, 13, 14, 0, 5, 4, 5, Ev3Constants.Opcode.MOVEF_32, 12, 18, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, 15, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, 15, Ev3Constants.Opcode.MOVEF_16, 35, 24, 31, 24, 5, 24, 16, 29, Ev3Constants.Opcode.RL32, 4, 3, 29, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ8, 16, 19, 29, 24, 35, 15, 8, 29, 14, 8, 35, 17, 15, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_F, 43, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND8, 23, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, 23, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, 4, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, 4, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR8};
    }

    public C0629Mq(String str, long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.A07 = str;
        this.A01 = j;
        this.A03 = j2;
        this.A04 = j3;
        this.A00 = j4;
        this.A05 = j5;
        this.A02 = j6;
        this.A06 = j7;
    }

    public final Map<String, String> A02() {
        HashMap map = new HashMap(7);
        map.put(A00(36, 11, 96), this.A07);
        map.put(A00(21, 15, 65), String.valueOf(this.A01));
        map.put(A00(61, 13, 109), String.valueOf(this.A03));
        map.put(A00(74, 15, 33), String.valueOf(this.A04));
        map.put(A00(0, 21, 112), String.valueOf(this.A00));
        map.put(A00(89, 15, 89), String.valueOf(this.A05));
        map.put(A00(47, 14, 58), String.valueOf(this.A02));
        map.put(A00(104, 17, 74), String.valueOf(this.A06));
        return map;
    }
}
