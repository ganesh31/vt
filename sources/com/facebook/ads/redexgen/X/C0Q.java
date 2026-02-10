package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.0Q, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public enum C0Q {
    A0M(0),
    A0J(1),
    A08(2),
    A0H(3),
    A0I(4),
    A07(5),
    A0G(6),
    A0B(7),
    A09(8),
    A0D(9),
    A0E(10),
    A0C(11),
    A0L(12),
    A04(13),
    A0F(14),
    A0A(15),
    A05(16),
    A06(17),
    A0K(18),
    A0N(19);

    public static byte[] A01;
    public static String[] A02 = {"gZn0YqQsyH3LboqGd", "6iEgNNIPZgZDIlTtX4b9VIYTNqcrnf4m", "XAoGi5mGaFQZFqWDdkVsCV3Av2NgJGYo", "KNn7BidFAgrMQUXMp", "TFPIQvVTE4U7hjn2v090srkxUrTQUx3T", "U5RMGFHSAmwAw", "0XKBrb3At6dwoT0wmD89VHK9vq2VdTUa", "idRv"};
    public final int A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-19, -16, 11, -11, -6, -1, 1, -14, -14, -11, -17, -11, -15, -6, 0, 11, 2, -11, -1, -11, -18, -8, -15, 11, -19, -2, -15, -19, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITEF, -22, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, -22, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_REMOVE, -34, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, -11, -33, -23, -11, -28, -27, -22, -11, -33, -28, -11, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_WRITE, -22, -33, -20, -33, -22, -17, 28, 31, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND8, 29, 39, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -8, -30, -20, -8, -24, Ev3Constants.Opcode.MAILBOX_TEST, -20, -19, -21, -18, Ev3Constants.Opcode.MAILBOX_READY, -19, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, 32, 35, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_8, 32, Ev3Constants.Opcode.MOVE8_16, 35, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE16, -24, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READY, -24, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, -11, -8, 19, 3, -6, -6, 7, -9, 6, -7, -7, 2, 19, -10, 3, 8, 8, 3, 1, -6, -3, 24, 8, -1, -1, 12, -4, 11, -2, -2, 7, 24, 1, 8, 11, 2, 19, 8, 7, 13, -6, 5, 5, 18, -9, -6, 21, 5, -4, -4, 9, -7, 8, -5, -5, 4, 21, 10, 5, 6, 17, 20, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, 25, 21, 39, 17, 18, 25, 28, 25, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, 25, 19, 27, Ev3Constants.Opcode.INIT_BYTES, 20, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, 17, Ev3Constants.Opcode.AND8, 25, 31, 30, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, 39, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_F, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, -27, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_GET, -18, -26, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_GET, -34, -26, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEDATA, -34, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, -14, -29, -12, -25, -16, -10, 1, -21, -11, 1, -16, -9, -18, -18, -2, -18, -3, -16, -16, -7, 10, -7, -6, -1, 10, -12, -7, -1, -16, -3, -20, -18, -1, -12, 1, -16, -28, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, -26, Ev3Constants.Opcode.MAILBOX_CLOSE, -6, -19, -23, -5, 3, -14, -13, -8, 3, -9, -20, -13, -5, -14};
    }

    static {
        A01();
    }

    C0Q(int i) {
        this.A00 = i;
    }

    public final int A02() {
        return this.A00;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static C0Q[] valuesCustom() {
        C0Q[] c0qArr = (C0Q[]) values().clone();
        String[] strArr = A02;
        if (strArr[0].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[7] = "Wh9W";
        strArr2[5] = "B2LYMxTEPLD3A";
        return c0qArr;
    }
}
