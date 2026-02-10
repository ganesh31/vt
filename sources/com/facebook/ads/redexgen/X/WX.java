package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.reflect.Constructor;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WX implements BY {
    public static byte[] A06;
    public static final Constructor<? extends BV> A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05 = 1;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQF, 1, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, 1, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, 1, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_16, -11, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTF, -11, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVEF_8, -11, 27, Ev3Constants.Opcode.OR16, 22, 24, -11, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTF, 24, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, -29, 27, 22, 24, 26, 23, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND8, 32, -29, 22, 25, Ev3Constants.Opcode.XOR8, -29, 30, 35, Ev3Constants.Opcode.XOR16, 26, 39, 35, 22, Ev3Constants.Opcode.OR16, -29, 26, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, 22, Ev3Constants.Opcode.RL32, 26, 39, -25, -29, 26, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, -29, 27, Ev3Constants.Opcode.OR16, 22, 24, -29, -5, Ev3Constants.Opcode.OR16, 22, 24, -6, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, 39, 22, 24, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, 39};
    }

    static {
        A01();
        Constructor<? extends BV> constructor = null;
        try {
            constructor = Class.forName(A00(74, 59, 61)).asSubclass(BV.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException(A00(0, 34, 105), e);
        }
        A07 = constructor;
    }

    @Override // com.facebook.ads.redexgen.X.BY
    public final synchronized BV[] A4L() {
        BV[] bvArr;
        bvArr = new BV[A07 == null ? 12 : 13];
        bvArr[0] = new WI(this.A01);
        bvArr[1] = new W8(this.A00);
        bvArr[2] = new W6(this.A03);
        bvArr[3] = new WF(this.A02);
        bvArr[4] = new C0860Vs();
        bvArr[5] = new C0863Vv();
        bvArr[6] = new VZ(this.A05, this.A04);
        bvArr[7] = new WP();
        bvArr[8] = new W0();
        bvArr[9] = new C0850Vf();
        bvArr[10] = new VX();
        bvArr[11] = new WS();
        if (A07 != null) {
            try {
                bvArr[12] = A07.newInstance(new Object[0]);
            } catch (Exception e) {
                throw new IllegalStateException(A00(34, 40, 93), e);
            }
        }
        return bvArr;
    }
}
