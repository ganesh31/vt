package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.46, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class AnonymousClass46 {
    public static byte[] A06;
    public static String[] A07 = {"xh4Y4QcmM1wa5ldyXwFix7", "nmU7", "oStcn17TrhEMCT80qINsWqFBzeEgJkSk", "ejnuP30nVsgr2lyZF", "TwVj4lrjiRaSjHpnKGXYnUPcFE6raeBX", "wQpR2en2jkfHgW4", "pxsGGNitIZPjAkQbFzIWarOMOhpj3cU0", "7"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC02024r A04;
    public AbstractC02024r A05;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 94);
            if (A07[0].length() == 11) {
                throw new RuntimeException();
            }
            A07[4] = "AHVWCXL94tyjuu8jVJzYXjJpXDntUCwP";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.FILE, 6, 18, 15, 13, -8, Ev3Constants.Opcode.MAILBOX_CLOSE, -103, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_GET, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_READY, -18, -30, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE32_16, 10, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.MOVE16_8, -1, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_POLARITY, -5, -10, -33, Ev3Constants.Opcode.ARRAY_APPEND, -70, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 2, -3, -25, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE8, -15, -22, -9, -16, -18, Ev3Constants.Opcode.COM_WRITEDATA, -9, -17, -8, 4, -8, -11, -19, Ev3Constants.Opcode.COM_READDATA, -8, -11, -19, -18, -5, Ev3Constants.Opcode.FILENAME};
    }

    static {
        A01();
    }

    public AnonymousClass46(AbstractC02024r abstractC02024r, AbstractC02024r abstractC02024r2) {
        this.A05 = abstractC02024r;
        this.A04 = abstractC02024r2;
    }

    public AnonymousClass46(AbstractC02024r abstractC02024r, AbstractC02024r abstractC02024r2, int i, int i2, int i3, int i4) {
        this(abstractC02024r, abstractC02024r2);
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
    }

    public final String toString() {
        return A00(40, 21, 43) + this.A05 + A00(16, 12, 100) + this.A04 + A00(0, 8, 66) + this.A00 + A00(8, 8, 15) + this.A01 + A00(28, 6, 41) + this.A02 + A00(34, 6, 48) + this.A03 + '}';
    }
}
