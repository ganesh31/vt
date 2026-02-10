package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC01301u {
    A03,
    A07,
    A06,
    A08,
    A09,
    A04,
    A05;

    public static byte[] A00;
    public static String[] A01 = {"qS0jzzy053U49Su1PxhqxbWBiRBDhrlz", "Xt2DRLlKFdB95NsINvyqeyDnMxOOuDLx", "yf08nX9dIZfcKypKRld4zDkH94BCZAU7", "tfbakkmOh5dxCJghzZjKfCWWzPpI", "7IyHNSQ2TJBMgpMVEgH3C5YFRcP1ce7U", "xEQSxTjWMbA9c974QplA5JGviijwmXcM", "x69Rlf5MxzDhXyXzxEdLcnVcx3iMgH2Y", "aVnA9Ux0owpYjW5hlcDkLBIQBKS6Kuco"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STOP, -74, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_START, -57, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READ8, -57, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.UI_WRITE, 127, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.COM_READ, -108, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_GET};
        if (A01[1].charAt(25) == 'M') {
            throw new RuntimeException();
        }
        A01[1] = "ORHYqq2J4PQNu3tNdzrtPOmYFobQNh7q";
    }

    static {
        A01();
    }
}
