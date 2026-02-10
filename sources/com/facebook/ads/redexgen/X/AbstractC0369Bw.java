package com.facebook.ads.redexgen.X;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;
import java.util.Arrays;
import kawa.Telnet;

/* renamed from: com.facebook.ads.redexgen.X.Bw, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0369Bw {
    public static byte[] A01;
    public static String[] A02 = {"2XyxPCiilzljguSsu4pGvmSFqHuWkoJe", "g", "wMW4OPeJECh2ZkwoYiApXMXnqUEtQuPd", "GR", "EhJM0Q80CeiIJrlXNLqbcFQzRLxkFlf7", "fAR2mqBd5uVx168qVX1Rgp4rBcKV4sud", "wZX2QCQ2RNkLqVcCCrLrgFB2S", "I3UDOxEYE9hNMyKmBrAakA4JcdpMHPAe"};
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public static final int A0V;
    public static final int A0W;
    public static final int A0X;
    public static final int A0Y;
    public static final int A0Z;
    public static final int A0a;
    public static final int A0b;
    public static final int A0c;
    public static final int A0d;
    public static final int A0e;
    public static final int A0f;
    public static final int A0g;
    public static final int A0h;
    public static final int A0i;
    public static final int A0j;
    public static final int A0k;
    public static final int A0l;
    public static final int A0m;
    public static final int A0n;
    public static final int A0o;
    public static final int A0p;
    public static final int A0q;
    public static final int A0r;
    public static final int A0s;
    public static final int A0t;
    public static final int A0u;
    public static final int A0v;
    public static final int A0w;
    public static final int A0x;
    public static final int A0y;
    public static final int A0z;
    public static final int A10;
    public static final int A11;
    public static final int A12;
    public static final int A13;
    public static final int A14;
    public static final int A15;
    public static final int A16;
    public static final int A17;
    public static final int A18;
    public static final int A19;
    public static final int A1A;
    public static final int A1B;
    public static final int A1C;
    public static final int A1D;
    public static final int A1E;
    public static final int A1F;
    public static final int A1G;
    public static final int A1H;
    public static final int A1I;
    public static final int A1J;
    public static final int A1K;
    public static final int A1L;
    public static final int A1M;
    public static final int A1N;
    public static final int A1O;
    public static final int A1P;
    public static final int A1Q;
    public static final int A1R;
    public static final int A1S;
    public static final int A1T;
    public static final int A1U;
    public static final int A1V;
    public static final int A1W;
    public static final int A1X;
    public final int A00;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {Ev3Constants.Opcode.CP_GT32, 9, 20, Ev3Constants.Opcode.CP_LTEQF, 15, 15, 22, 23, 32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ32, 0, 13, 0, 2, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ16, 35, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, 30, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_8, 20, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ8, 13, 15, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, 14, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.MOVEF_32, 43, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_F, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MEMORY_WRITE, 23, 7, 0, 16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, 17, 5, 26, 22, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ32, 1, 12, 31, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, 32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, 22, 30, 19, 31, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 18, 15, Ev3Constants.Opcode.CP_GTF, 30, 13, 16, Ev3Constants.Opcode.CP_LTEQ8, 22, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, 18, 17, 17, 10, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_GTEQF, 127, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, 0, 18, 26, 9, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ16, 16, 0, 11, 10, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.JR_GTEQ32, 0, 22, 29, 16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ32, 25, 3, 14, 18, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQF, 10, 22, 14, 13, 28, 27, Ev3Constants.Opcode.SELECT8, 11, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND16, 43, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, 5, 2, 6, 6, 31, 24, 31, 15, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, 7, 0, 7, 14, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, 7, 0, 14, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR8, 43, 39, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, 20, 18, 21, 14, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INIT_BYTES, 13, 28, 12, 25, 3, 3, 31, 18, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, 24, 17, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INFO};
        if (A02[1].length() != 1) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[0] = "9urlqVBgzNu2lPEtqyYfCO2dhYlEYkJ4";
        strArr[5] = "Fy8yYmAF0GIgc5OhzJupzMhc6ob0RfIG";
        A01 = bArr;
    }

    static {
        A04();
        A0V = C0508Hs.A08(A03(112, 4, 104));
        A07 = C0508Hs.A08(A03(16, 4, 34));
        A08 = C0508Hs.A08(A03(20, 4, 29));
        A0Y = C0508Hs.A08(A03(124, 4, 48));
        A0X = C0508Hs.A08(A03(120, 4, 89));
        A0t = C0508Hs.A08(A03(208, 4, 121));
        A0E = C0508Hs.A08(A03(44, 4, 90));
        A0c = C0508Hs.A08(A03(140, 4, 100));
        A0l = C0508Hs.A08(A03(176, 4, 79));
        A04 = C0508Hs.A08(A03(0, 4, 84));
        A1W = C0508Hs.A08(A03(364, 4, 5));
        A0b = C0508Hs.A08(A03(136, 4, 42));
        A15 = C0508Hs.A08(A03(256, 4, 73));
        A05 = C0508Hs.A08(A03(8, 4, 113));
        A0F = C0508Hs.A08(A03(48, 4, 107));
        A0N = C0508Hs.A08(A03(80, 4, 38));
        A0I = C0508Hs.A08(A03(60, 4, 125));
        A0J = C0508Hs.A08(A03(64, 4, 67));
        A0L = C0508Hs.A08(A03(72, 4, 23));
        A0M = C0508Hs.A08(A03(76, 4, 4));
        A0K = C0508Hs.A08(A03(68, 4, 123));
        A0H = C0508Hs.A08(A03(56, 4, 111));
        A1I = C0508Hs.A08(A03(308, 4, 62));
        A1J = C0508Hs.A08(A03(312, 4, 30));
        A1N = C0508Hs.A08(A03(328, 4, 53));
        A1O = C0508Hs.A08(A03(332, 4, 80));
        A13 = C0508Hs.A08(A03(248, 4, 90));
        A0k = C0508Hs.A08(A03(172, 4, 39));
        A0o = C0508Hs.A08(A03(188, 4, 47));
        A1M = C0508Hs.A08(A03(324, 4, 116));
        A0e = C0508Hs.A08(A03(148, 4, 110));
        A0i = C0508Hs.A08(A03(164, 4, 21));
        A17 = C0508Hs.A08(A03(264, 4, 119));
        A09 = C0508Hs.A08(A03(24, 4, 103));
        A0Z = C0508Hs.A08(A03(128, 4, 46));
        A0T = C0508Hs.A08(A03(104, 4, 30));
        A0j = C0508Hs.A08(A03(168, 4, 9));
        A1L = C0508Hs.A08(A03(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 4, 54));
        A0n = C0508Hs.A08(A03(184, 4, 107));
        A0g = C0508Hs.A08(A03(156, 4, 75));
        A1K = C0508Hs.A08(A03(TypedValues.AttributesType.TYPE_PATH_ROTATE, 4, 115));
        A0O = C0508Hs.A08(A03(84, 4, 7));
        A0P = C0508Hs.A08(A03(88, 4, 63));
        A0d = C0508Hs.A08(A03(144, 4, 23));
        A0W = C0508Hs.A08(A03(116, 4, 20));
        A1B = C0508Hs.A08(A03(280, 4, 20));
        A0s = C0508Hs.A08(A03(204, 4, 82));
        A14 = C0508Hs.A08(A03(Telnet.WONT, 4, 5));
        A10 = C0508Hs.A08(A03(236, 4, 39));
        A0z = C0508Hs.A08(A03(232, 4, 83));
        A1H = C0508Hs.A08(A03(304, 4, 108));
        A0S = C0508Hs.A08(A03(100, 4, 122));
        A0R = C0508Hs.A08(A03(96, 4, 51));
        A0U = C0508Hs.A08(A03(108, 4, 71));
        A0v = C0508Hs.A08(A03(216, 4, 67));
        A0u = C0508Hs.A08(A03(212, 4, 46));
        A0y = C0508Hs.A08(A03(228, 4, 53));
        A12 = C0508Hs.A08(A03(244, 4, 26));
        A1R = C0508Hs.A08(A03(344, 4, 70));
        A11 = C0508Hs.A08(A03(240, 4, 67));
        A0q = C0508Hs.A08(A03(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION, 4, 53));
        A03 = C0508Hs.A08(A03(4, 4, 107));
        A1S = C0508Hs.A08(A03(348, 4, 5));
        A0m = C0508Hs.A08(A03(180, 4, 80));
        A1E = C0508Hs.A08(A03(292, 4, 45));
        A1C = C0508Hs.A08(A03(284, 4, 106));
        A0D = C0508Hs.A08(A03(40, 4, 18));
        A1A = C0508Hs.A08(A03(276, 4, 92));
        A1D = C0508Hs.A08(A03(288, 4, 68));
        A1F = C0508Hs.A08(A03(296, 4, 68));
        A18 = C0508Hs.A08(A03(268, 4, 104));
        A0C = C0508Hs.A08(A03(36, 4, 11));
        A1P = C0508Hs.A08(A03(336, 4, 120));
        A1X = C0508Hs.A08(A03(368, 4, 56));
        A19 = C0508Hs.A08(A03(272, 4, 70));
        A0A = C0508Hs.A08(A03(28, 4, 54));
        A0w = C0508Hs.A08(A03(220, 4, 8));
        A0x = C0508Hs.A08(A03(224, 4, 50));
        A1Q = C0508Hs.A08(A03(340, 4, 72));
        A0h = C0508Hs.A08(A03(ComponentConstants.TEXTBOX_PREFERRED_WIDTH, 4, 96));
        A0a = C0508Hs.A08(A03(132, 4, 124));
        A0f = C0508Hs.A08(A03(152, 4, 22));
        A0p = C0508Hs.A08(A03(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 4, 35));
        A0G = C0508Hs.A08(A03(52, 4, 122));
        A0Q = C0508Hs.A08(A03(92, 4, 28));
        A16 = C0508Hs.A08(A03(260, 4, 95));
        A1G = C0508Hs.A08(A03(300, 4, 101));
        A0r = C0508Hs.A08(A03(200, 4, 21));
        A1T = C0508Hs.A08(A03(352, 4, 55));
        A1U = C0508Hs.A08(A03(356, 4, 24));
        A1V = C0508Hs.A08(A03(360, 4, 54));
        A0B = C0508Hs.A08(A03(32, 4, 98));
        A06 = C0508Hs.A08(A03(12, 4, 81));
    }

    public AbstractC0369Bw(int i) {
        this.A00 = i;
    }

    public static int A00(int i) {
        return 16777215 & i;
    }

    public static int A01(int i) {
        return (i >> 24) & 255;
    }

    public static String A02(int i) {
        return A03(0, 0, 81) + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public String toString() {
        return A02(this.A00);
    }
}
