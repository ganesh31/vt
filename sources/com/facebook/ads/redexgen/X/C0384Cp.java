package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Cp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0384Cp {
    public static byte[] A05;
    public int A00;
    public String A01;
    public final int A02;
    public final int A03;
    public final String A04;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{12, 24, 26, 17, 26, 13, 30, 11, 26, Ev3Constants.Opcode.MOVE8_16, 26, 8, Ev3Constants.Opcode.MOVE16_32, 27, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, 18, 10, 12, 11, Ev3Constants.Opcode.SELECTF, 29, 26, Ev3Constants.Opcode.SELECTF, 28, 30, 19, 19, 26, 27, Ev3Constants.Opcode.SELECTF, 29, 26, 25, 16, 13, 26, Ev3Constants.Opcode.SELECTF, 13, 26, 11, 13, 22, 26, 9, 22, 17, 24, Ev3Constants.Opcode.SELECTF, 22, 27, 12, Ev3Constants.Opcode.CP_NEQ16};
    }

    public C0384Cp(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }

    public C0384Cp(int i, int i2, int i3) {
        String strA00;
        if (i != Integer.MIN_VALUE) {
            strA00 = i + A00(0, 1, 31);
        } else {
            strA00 = A00(0, 0, 77);
        }
        this.A04 = strA00;
        this.A02 = i2;
        this.A03 = i3;
        this.A00 = Integer.MIN_VALUE;
    }

    private void A01() {
        if (this.A00 != Integer.MIN_VALUE) {
        } else {
            throw new IllegalStateException(A00(1, 53, 67));
        }
    }

    public final int A03() {
        A01();
        return this.A00;
    }

    public final String A04() {
        A01();
        return this.A01;
    }

    public final void A05() {
        int i = this.A00;
        this.A00 = i == Integer.MIN_VALUE ? this.A02 : i + this.A03;
        this.A01 = this.A04 + this.A00;
    }
}
