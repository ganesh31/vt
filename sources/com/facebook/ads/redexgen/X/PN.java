package com.facebook.ads.redexgen.X;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kawa.Telnet;

/* loaded from: assets/audience_network.dex */
public enum PN {
    A06(A00(TypedValues.CycleType.TYPE_WAVE_PHASE, 41, 50)),
    A07(A00(466, 56, 61)),
    A08(A00(522, 44, 29)),
    A09(A00(566, 37, 13)),
    A04(A00(302, 40, 62)),
    A0A(A00(342, 45, 88)),
    A05(A00(387, 38, 60)),
    A0C(A00(655, 53, 121)),
    A0B(A00(TypedValues.MotionType.TYPE_EASING, 52, 10)),
    A03(A00(Telnet.WONT, 50, 8));

    public static byte[] A01;
    public String A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 119);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.RL8, -4, -17, 1, -21, -4, -18, -17, -18, 9, 0, -13, -18, -17, -7, 9, -21, -19, -2, -13, 0, -13, -2, 3, 9, -18, -17, -3, -2, -4, -7, 3, -17, -18, 25, 12, 30, 8, 25, 11, 12, 11, Ev3Constants.Opcode.AND32, 29, 16, 11, 12, 22, Ev3Constants.Opcode.AND32, 8, 11, Ev3Constants.Opcode.AND32, 10, 19, 16, 10, 18, 10, -3, 15, -7, 10, -4, -3, -4, 23, 14, 1, -4, -3, 7, 23, -5, 4, 7, 11, -3, -4, Ev3Constants.Opcode.RL8, 31, Ev3Constants.Opcode.MOVE8_16, 27, Ev3Constants.Opcode.RL8, 30, 31, 30, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, 35, 30, 31, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_16, 29, Ev3Constants.Opcode.XOR16, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, 31, Ev3Constants.Opcode.RL32, 31, 39, 26, Ev3Constants.Opcode.RL8, 22, 39, 25, 26, 25, Ev3Constants.Opcode.MOVE16_8, 43, 30, 25, 26, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_8, 24, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, 26, Ev3Constants.Opcode.XOR16, 26, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, 30, Ev3Constants.Opcode.XOR16, 29, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, 39, 26, Ev3Constants.Opcode.RL8, 22, 39, 25, 28, 15, Ev3Constants.Opcode.OR16, 11, 28, 14, 15, 14, Ev3Constants.Opcode.XOR16, 32, 19, 14, 15, 25, Ev3Constants.Opcode.XOR16, 15, 24, 14, Ev3Constants.Opcode.XOR16, 11, 13, 30, 19, 32, 19, 30, 35, 4, -9, 9, -13, 4, -10, -9, -10, 17, 8, -5, -10, -9, 1, 17, -9, 4, 4, 1, 4, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_FALSE, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.MOVE8_32, 28, Ev3Constants.Opcode.RL16, 31, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL32, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR16, 28, Ev3Constants.Opcode.AND8, 39, 32, 31, Ev3Constants.Opcode.OR16, 20, Ev3Constants.Opcode.AND32, 16, Ev3Constants.Opcode.OR16, 19, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR32, 20, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND16, 20, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, 18, 18, 20, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, -30, -18, -20, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -27, -32, -30, -28, -31, -18, -18, -22, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -32, -29, -14, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -15, -28, -10, -32, -15, -29, -28, -29, -34, -11, -24, -29, -28, -18, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -32, -30, -13, -24, -11, -24, -13, -8, -34, -29, -28, -14, -13, -15, -18, -8, -28, -29, 24, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, -29, 27, 22, 24, 26, 23, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND8, 32, -29, 22, 25, Ev3Constants.Opcode.XOR8, -29, 39, 26, Ev3Constants.Opcode.RL8, 22, 39, 25, 26, 25, 20, 43, 30, 25, 26, Ev3Constants.Opcode.AND8, -29, 22, 25, 20, 24, Ev3Constants.Opcode.OR16, 30, 24, 32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, -3, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_32, -3, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_TRUE, -3, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_32, -3, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.OR32, 32, -31, 25, 20, 22, 24, 21, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, 30, -31, 20, 23, Ev3Constants.Opcode.AND32, -31, Ev3Constants.Opcode.AND16, 24, Ev3Constants.Opcode.XOR32, 20, Ev3Constants.Opcode.AND16, 23, 24, 23, 18, Ev3Constants.Opcode.XOR16, 28, 23, 24, Ev3Constants.Opcode.OR32, -31, 22, 31, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND32, 24, 23, 12, 24, 22, Ev3Constants.Opcode.COM_WRITEFILE, 15, 10, 12, 14, 11, 24, 24, 20, Ev3Constants.Opcode.COM_WRITEFILE, 10, 13, 28, Ev3Constants.Opcode.COM_WRITEFILE, 27, 14, 32, 10, 27, 13, 14, 13, 8, 31, 18, 13, 14, 24, Ev3Constants.Opcode.COM_WRITEFILE, 12, 24, 22, 25, 21, 14, 29, 14, 13, 23, 35, Ev3Constants.Opcode.OR16, -30, 26, 21, 23, 25, 22, 35, 35, 31, -30, 21, 24, 39, -30, Ev3Constants.Opcode.AND32, 25, 43, 21, Ev3Constants.Opcode.AND32, 24, 25, 24, 19, Ev3Constants.Opcode.XOR32, 29, 24, 25, 35, -30, 23, 35, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, 32, 25, Ev3Constants.Opcode.XOR8, 25, 24, -30, 43, 29, Ev3Constants.Opcode.XOR8, 28, 35, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, -30, Ev3Constants.Opcode.AND32, 25, 43, 21, Ev3Constants.Opcode.AND32, 24, -9, 3, 1, Ev3Constants.Opcode.ARRAY_WRITE, -6, -11, -9, -7, -10, 3, 3, -1, Ev3Constants.Opcode.ARRAY_WRITE, -11, -8, 7, Ev3Constants.Opcode.ARRAY_WRITE, 6, -7, 11, -11, 6, -8, -7, -8, -13, 10, -3, -8, -7, 3, Ev3Constants.Opcode.ARRAY_WRITE, -7, 2, -8, -13, -11, -9, 8, -3, 10, -3, 8, 13, -25, -13, -15, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -22, -27, -25, -23, -26, -13, -13, -17, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -27, -24, -9, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -10, -23, -5, -27, -10, -24, -23, -24, -29, -6, -19, -24, -23, -13, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -23, -10, -10, -13, -10, -28, -16, -18, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -25, -30, -28, -26, -29, -16, -16, -20, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -30, -27, -12, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -13, -26, -8, -30, -13, -27, -26, -27, -32, -9, -22, -27, -26, -16, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -12, -26, -13, -9, -26, -13, -32, -13, -26, -8, -30, -13, -27, -32, -25, -30, -22, -19, -26, -27, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, 30, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, 30, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, 30, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECTF, 30, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ};
    }

    static {
        A01();
    }

    PN(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }

    public final String A03(String str) {
        return this.A00 + A00(0, 1, 123) + str;
    }
}
