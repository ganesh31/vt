package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum OV {
    A0A(A01(310, 10, 13)),
    A0E(A01(351, 24, 96)),
    A03(A01(244, 13, 76)),
    A06(A01(281, 18, 105)),
    A05(A01(262, 19, 19)),
    A0D(A01(341, 10, 39)),
    A0F(A01(375, 3, 12)),
    A04(A01(257, 5, 2)),
    A09(A01(304, 6, 81)),
    A0H(A01(388, 10, 14)),
    A0M(A01(457, 15, 119)),
    A07(A01(299, 5, 1)),
    A0G(A01(378, 10, 20)),
    A0C(A01(331, 10, 83)),
    A0N(A01(472, 10, 4)),
    A0K(A01(ErrorMessages.ERROR_NXT_CANNOT_DETECT_LIGHT, 10, 38)),
    A0J(A01(ErrorMessages.ERROR_NXT_INVALID_MOTOR_PORT, 11, 121)),
    A0P(A01(482, 12, 102)),
    A0L(A01(446, 11, 11)),
    A0B(A01(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 11, 93)),
    A08(A01(428, 18, 20)),
    A0I(A01(398, 9, 16)),
    A0O(A01(0, 0, 107));

    public static byte[] A01;
    public final String A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 92);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-21, -12, -9, -5, -19, 7, -22, -6, -9, -1, -5, -19, -6, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, -27, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -67, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -74, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -75, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -65, -66, -66, -71, -72, -25, -16, -29, -28, -18, -25, 1, -28, -29, -27, -19, 1, -28, -9, -10, -10, -15, -16, Ev3Constants.Opcode.MAILBOX_OPEN, -27, -27, -30, -27, -12, 3, -6, -6, 1, -15, 0, -13, -13, -4, 22, Ev3Constants.Opcode.AND16, 30, 30, 21, 28, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, -18, Ev3Constants.Opcode.COM_WRITEDATA, -29, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_WRITE, -69, Ev3Constants.Opcode.READ8, -66, Ev3Constants.Opcode.FILENAME, -65, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.FILE, -68, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READY, 20, 21, 16, 17, 43, Ev3Constants.Opcode.OR32, 21, 16, 17, 27, 21, 25, 28, 30, 17, 31, 31, 21, 27, 26, 25, 14, Ev3Constants.Opcode.OR32, 27, 16, 21, Ev3Constants.Opcode.RL8, 14, 17, Ev3Constants.Opcode.RL8, 31, 18, 29, 28, 31, Ev3Constants.Opcode.OR16, 22, 27, 20, -22, -19, -27, -30, -22, -23, Ev3Constants.Opcode.MAILBOX_READ, -12, -21, -34, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -28, -33, Ev3Constants.Opcode.COM_REMOVE, -24, -16, Ev3Constants.Opcode.COM_WRITEFILE, -26, -33, -33, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_CLOSE, -24, -23, -34, -25, -8, -27, -30, -25, -28, -31, Ev3Constants.Opcode.COM_WRITEDATA, -26, -28, Ev3Constants.Opcode.COM_REMOVE, -16, -25, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, -32, -20, -24, Ev3Constants.Opcode.MAILBOX_CLOSE, -11, -5, -14, -27, -32, -31, -21, 28, 15, 11, 14, Ev3Constants.Opcode.XOR16, 29, 30, 28, 19, 24, 17, -2, -15, 3, -19, -2, -16, 11, -17, -5, -7, -4, -8, -15, 0, -15, -75, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.ARRAY, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, -34, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READ16, -29, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, 11, 20, 23, 27, 13, 7, 10, 26, 23, 31, 27, 13, 26, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_OPEN, -30, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, -28, -29, -29, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITEF, 19, Ev3Constants.Opcode.OR32, 27, 27, 18, 25, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OR16, 26, 39, 29, Ev3Constants.Opcode.AND16, 30, 24, 31, 27, 43, Ev3Constants.Opcode.INIT_BYTES, 23, 24, 19, 20, 14, Ev3Constants.Opcode.AND16, 24, 19, 20, 30, -20, -16, -13, -11, -24, -10, -10, -20, -14, -15, Ev3Constants.Opcode.XOR8, 29, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, 31, Ev3Constants.Opcode.AND8, 27, 29, 32, 27, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, 35, 27, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, 43, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_CLOSE, -27, -28, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITEF, -26, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, -33, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITEF, -31, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READY, -33, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_LT8, -14, -18, -29, -5, -31, -8, -21, -26, -25, -15, -32, -30, Ev3Constants.Opcode.COM_TEST, -29, Ev3Constants.Opcode.COM_TEST, -34, -28, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_REMOVE, -27, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READY, -29, Ev3Constants.Opcode.COM_GET, -30, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, -34, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READY, -65, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, 43, Ev3Constants.Opcode.MOVE16_32, 39, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR16};
    }

    static {
        A02();
    }

    OV(String str) {
        this.A00 = str;
    }

    public static OV A00(String str) {
        for (OV ov : values()) {
            if (ov.A00.equalsIgnoreCase(str)) {
                return ov;
            }
        }
        return A0O;
    }
}
