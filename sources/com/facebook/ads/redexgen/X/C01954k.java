package com.facebook.ads.redexgen.X;

import android.view.animation.Interpolator;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C01954k {
    public static byte[] A07;
    public static String[] A08 = {"mhxsSpCIE", "HPHd8ajTElCt4xjey", "7Zb31Oi", "DD", "BNYok10xEf4gIs6uNCWHihSbJqoYG9kt", "IDmLc2m45tKSy5LkWISCl9o5476O0eoP", "nkkzGeiOD1wUj3jYejs7CProiVmlcOmv", "T15Acsoxou"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public Interpolator A05;
    public boolean A06;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A07 = new byte[]{Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR, 6, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, 6, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, 6, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT8, 6, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, 10, 6, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, 6, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, 6, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ32, 6, Ev3Constants.Opcode.CP_LTF, 6, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, 6, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, 8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR8, 12, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL16, 30, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.JR_EQ16, 32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ16, 35, Ev3Constants.Opcode.MOVE32_8, 32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT16, 21, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ16, 21, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, 21, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, 21, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ32, 21, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, 21, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, 21, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, 27, 21, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ8, 21, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, 21, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR, 21, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, 21, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_FALSE, 21, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ32, 21, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_FALSE, 21, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, 21, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8};
    }

    static {
        A02();
    }

    public C01954k(int i, int i2) {
        this(i, i2, Integer.MIN_VALUE, null);
    }

    public C01954k(int i, int i2, int i3, Interpolator interpolator) {
        this.A04 = -1;
        this.A06 = false;
        this.A00 = 0;
        this.A02 = i;
        this.A03 = i2;
        this.A01 = i3;
        this.A05 = interpolator;
    }

    private void A01() {
        if (this.A05 == null || this.A01 >= 1) {
            if (this.A01 >= 1) {
                return;
            } else {
                throw new IllegalStateException(A00(76, 41, 110));
            }
        }
        throw new IllegalStateException(A00(0, 64, 5));
    }

    public final void A03(int i) {
        this.A04 = i;
    }

    public final void A04(int i, int i2, int i3, Interpolator interpolator) {
        this.A02 = i;
        this.A03 = i2;
        this.A01 = i3;
        this.A05 = interpolator;
        this.A06 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A05(com.facebook.ads.redexgen.X.E9 r7) {
        /*
            r6 = this;
            int r0 = r6.A04
            r5 = 0
            if (r0 < 0) goto L10
            int r1 = r6.A04
            r0 = -1
            r6.A04 = r0
            r7.A1T(r1)
            r6.A06 = r5
            return
        L10:
            boolean r3 = r6.A06
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C01954k.A08
            r0 = 0
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto Lb4
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C01954k.A08
            java.lang.String r1 = "212KLvw"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "ScHRjLy9POjuhpXgs"
            r0 = 1
            r2[r0] = r1
            if (r3 == 0) goto Lb1
            r6.A01()
            android.view.animation.Interpolator r0 = r6.A05
            if (r0 != 0) goto La3
            int r4 = r6.A01
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C01954k.A08
            r0 = 5
            r1 = r1[r0]
            r0 = 7
            char r1 = r1.charAt(r0)
            r0 = 109(0x6d, float:1.53E-43)
            if (r1 == r0) goto L88
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C01954k.A08
            java.lang.String r1 = "zRXbG2Pg2WQl47tw6BDwFwXd2KU4dPOe"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "nOulwAzWUzM6mtcilc92MTdFBYoxfopf"
            r0 = 4
            r2[r0] = r1
            if (r4 != r3) goto L97
        L59:
            com.facebook.ads.redexgen.X.4q r2 = r7.A08
            int r1 = r6.A02
            int r0 = r6.A03
            r2.A0A(r1, r0)
        L62:
            int r0 = r6.A00
            int r0 = r0 + 1
            r6.A00 = r0
            int r1 = r6.A00
            r0 = 10
            if (r1 <= r0) goto L85
            r2 = 64
            r1 = 12
            r0 = 121(0x79, float:1.7E-43)
            java.lang.String r3 = A00(r2, r1, r0)
            r2 = 117(0x75, float:1.64E-43)
            r1 = 104(0x68, float:1.46E-43)
            r0 = 22
            java.lang.String r0 = A00(r2, r1, r0)
            android.util.Log.e(r3, r0)
        L85:
            r6.A06 = r5
        L87:
            return
        L88:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C01954k.A08
            java.lang.String r1 = "ZgMLwAgsg"
            r0 = 0
            r2[r0] = r1
            java.lang.String r1 = "4bf8d9ADjt"
            r0 = 7
            r2[r0] = r1
            if (r4 != r3) goto L97
            goto L59
        L97:
            com.facebook.ads.redexgen.X.4q r3 = r7.A08
            int r2 = r6.A02
            int r1 = r6.A03
            int r0 = r6.A01
            r3.A0B(r2, r1, r0)
            goto L62
        La3:
            com.facebook.ads.redexgen.X.4q r4 = r7.A08
            int r3 = r6.A02
            int r2 = r6.A03
            int r1 = r6.A01
            android.view.animation.Interpolator r0 = r6.A05
            r4.A0C(r3, r2, r1, r0)
            goto L62
        Lb1:
            r6.A00 = r5
            goto L87
        Lb4:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C01954k.A05(com.facebook.ads.redexgen.X.E9):void");
    }

    public final boolean A06() {
        return this.A04 >= 0;
    }
}
