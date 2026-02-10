package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class HH {
    public static byte[] A00;
    public static String[] A01 = {"hLuAeVo", "xAd", "BycTw1zmUt42SK9Tl7PmiYbTXOv2h", "PsetfG6yciY5a2BvCaZ", "D9JCYa2SYwqlcDmoI8QxkPMLQh1jrwYx", "z42CWN0IsG1EBL", "CLFdSzfEbp5p3IaxEHP", "w1O1Tcjq0FMnxE"};
    public static final byte[] A02;
    public static final int[] A03;
    public static final int[] A04;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 120);
            String[] strArr = A01;
            if (strArr[6].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[1] = "Dt6";
            strArr2[2] = "OnDLvfdZPAa4wnGN2lHsysDkDPPP1";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, 3, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ32, 3, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, 3, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT8, 29, 3, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, 0, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ8, 35, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTF, 26, 0};
        String[] strArr = A01;
        if (strArr[0].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "c3c";
        strArr2[2] = "iYeoIjHtwrae0f23gr6EBkw9G0Kfv";
    }

    static {
        A05();
        A02 = new byte[]{0, 0, 0, 1};
        A04 = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
        A03 = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static int A00(C0491Hb c0491Hb) {
        int iA04 = c0491Hb.A04(5);
        if (iA04 == 31) {
            int audioObjectType = c0491Hb.A04(6);
            return audioObjectType + 32;
        }
        return iA04;
    }

    public static int A01(C0491Hb c0491Hb) {
        int iA04 = c0491Hb.A04(4);
        if (iA04 == 15) {
            int frequencyIndex = c0491Hb.A04(24);
            return frequencyIndex;
        }
        HD.A03(iA04 < 13);
        int frequencyIndex2 = A04[iA04];
        return frequencyIndex2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> A02(com.facebook.ads.redexgen.X.C0491Hb r8, boolean r9) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.HH.A02(com.facebook.ads.redexgen.X.Hb, boolean):android.util.Pair");
    }

    public static Pair<Integer, Integer> A03(byte[] bArr) throws C9Y {
        return A02(new C0491Hb(bArr), false);
    }

    public static void A06(C0491Hb c0491Hb, int i, int i2) {
        c0491Hb.A08(1);
        if (c0491Hb.A0F()) {
            c0491Hb.A08(14);
        }
        boolean zA0F = c0491Hb.A0F();
        String[] strArr = A01;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "nlb";
        strArr2[2] = "S8LKkeIYdF4OoMAzerSloF9wgi0dm";
        if (i2 != 0) {
            if (i == 6 || i == 20) {
                c0491Hb.A08(3);
            }
            if (zA0F) {
                if (i == 22) {
                    String[] strArr3 = A01;
                    if (strArr3[0].length() != strArr3[4].length()) {
                        String[] strArr4 = A01;
                        strArr4[6] = "BiS0DBnBbJBeAmhr68B";
                        strArr4[3] = "FFiJeWYvMIC9W9Y4RTY";
                        c0491Hb.A08(16);
                    } else {
                        String[] strArr5 = A01;
                        strArr5[7] = "qOSfS5LOAo7Xl2";
                        strArr5[5] = "vocqRDobCtB3dP";
                        c0491Hb.A08(16);
                    }
                }
                if (i == 17 || i == 19 || i == 20 || i == 23) {
                    c0491Hb.A08(3);
                }
                c0491Hb.A08(1);
                return;
            }
            return;
        }
        throw new UnsupportedOperationException();
    }

    public static byte[] A07(int i, int i2, int i3) {
        return new byte[]{(byte) (((i << 3) & 248) | ((i2 >> 1) & 7)), (byte) (((i2 << 7) & 128) | ((i3 << 3) & 120))};
    }

    public static byte[] A08(byte[] bArr, int i, int i2) {
        byte[] bArr2 = A02;
        byte[] bArr3 = new byte[bArr2.length + i2];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i, bArr3, A02.length, i2);
        return bArr3;
    }
}
