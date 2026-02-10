package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC02325v {
    A09,
    A05,
    A03,
    A07,
    A08,
    A06,
    A04,
    A0A;

    public static byte[] A00;
    public static String[] A01 = {"BGUY0sC2OmxA2doDHn0327", "P6odxXFdazI3wRxxaautCDOJnE5IXOEL", "YpgtdpkYY", "Rp0aJS5Umkn5PDWDdKEfRtTObnscQr7T", "72Qmn9vtGlfGU4IOG4pO1VGPznnZLp8H", "vlDJQFOxj", "KU9ywI5o6izvQy", "g1Go6XqGfOZw81oZCaqZo9FmGWFOGKat"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 127);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-32, -27, -18, -31, -33, -16, Ev3Constants.Opcode.OR16, 14, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, 20, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_WRITE, -23, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, 17, 3, 16, 20, 7, 1, 3, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND, -33, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, -20, Ev3Constants.Opcode.MAILBOX_CLOSE, -21, -20};
        if (A01[2].length() == 8) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[0] = "DvjmlCDZrG7ugg1eBxWx0Q";
        strArr[5] = "Ich4sOWHv";
    }

    static {
        A01();
    }
}
