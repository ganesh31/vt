package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public class QN {
    public static byte[] A07;
    public QE A05;
    public int A04 = 60000;
    public int A03 = 100;
    public int A00 = 10000;
    public int A02 = 8000;
    public int A01 = 3;
    public Map<String, String> A06 = new HashMap();

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{Ev3Constants.Opcode.MOVE8_16, 29, 4, 21, 17, 9, 17, Ev3Constants.Opcode.SELECT8, 14, 25, 8, 14, 21, 25, 15, Ev3Constants.Opcode.SELECT8, 17, 9, 15, 8, Ev3Constants.Opcode.SELECT8, 30, 25, Ev3Constants.Opcode.SELECT8, 30, 25, 8, 11, 25, 25, 18, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT8, 29, 18, 24, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT8};
    }

    public final QN A02(int i) {
        this.A00 = i;
        return this;
    }

    public final QN A03(int i) {
        if (i >= 1 && i <= 18) {
            this.A01 = i;
            return this;
        }
        throw new IllegalArgumentException(A00(0, 40, 56));
    }

    public final QN A04(int i) {
        this.A02 = i;
        return this;
    }

    public final QN A05(int i) {
        this.A03 = i;
        return this;
    }

    public final QN A06(int i) {
        this.A04 = i;
        return this;
    }

    public final QN A07(QE qe) {
        this.A05 = qe;
        return this;
    }

    public final QN A08(Map<String, String> requestHeaders) {
        this.A06 = requestHeaders;
        return this;
    }

    public final QO A09() {
        return new QO(this.A04, this.A00, this.A02, this.A03, this.A01, this.A06, this.A05);
    }
}
