package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02818c {
    public static byte[] A02;
    public static String[] A03 = {"x3S2W4LbSFe5E5feiuJV3xvLrDJW5MIT", "c6l", "kksKjEgnZRd2qIBKnSBjD5FFw", "r4XHqvELKUQNiUGngs8vqNM0Mk3b9MGe", "kvUI2sJVOm05aD2rNLnp8ceY2vExoctW", "R5zC7nE0u0bj6wUda1FjOq7V7", "PNiW5N8GwPzy1zueKCYWrY6DC52FHCY", "sp7WuMlrQg67lkIbNPhafgU9zVWwTylU"};
    public final int A00;
    public final int A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.OUTPUT_START, -57, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.UI_WRITE, -97, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_RESET, -75, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.TIMER_READ, -108, -104, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.READF};
    }

    static {
        A01();
    }

    public C02818c() {
        this(-1, -1);
    }

    public C02818c(int i, int i2) {
        if (i < -1) {
            throw new IllegalArgumentException(String.format(Locale.US, A00(35, 14, 31), Integer.valueOf(i)));
        }
        if (i >= 0 && i2 < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, A00(49, 23, 26), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        if (i == -1 && i2 != -1) {
            throw new IllegalArgumentException(String.format(Locale.US, A00(72, 24, 68), Integer.valueOf(i2)));
        }
        this.A00 = i;
        this.A01 = i2;
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }

    public final int A04(C02818c c02818c) {
        int i = this.A00;
        int i2 = c02818c.A00;
        if (i != i2) {
            return i - i2;
        }
        return this.A01 - c02818c.A01;
    }

    public final C02818c A05(int i) {
        int i2 = this.A01;
        if (i + i2 >= 0) {
            return new C02818c(this.A00, i2 + i);
        }
        throw new IllegalArgumentException(String.format(Locale.US, A00(0, 35, 63), Integer.valueOf(i), Integer.valueOf(this.A01)));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C02818c)) {
            return false;
        }
        C02818c c02818c = (C02818c) obj;
        int i = c02818c.A00;
        int i2 = this.A00;
        if (A03[4].charAt(2) != 'U') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[2] = "8FF357LC7LaQaiaU3dBgrFv1B";
        strArr[5] = "tq4t252ij5wfM6c4Cr38q8OJQ";
        return i == i2 && c02818c.A01 == this.A01;
    }

    public final int hashCode() {
        return (this.A00 * 2) + (this.A01 * 3);
    }
}
