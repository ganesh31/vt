package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Yw, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0939Yw<T> implements InterfaceC01462k<T> {
    public static byte[] A02;
    public static String[] A03 = {"pRcBA4OWefysSNzvRxIkpBVTVwfc3AVE", "RPn4qv0f1UarsEXGS1XogTnrbpEJEmnV", "xmsaI0t9E", "ZcBN", "DIlRoYRb", "oKMZSswBXiC", "UEhtJ1eDnORTZ2wzgc9obnj9WqOhgFHK", "4xQT2X5Ea9Pr"};
    public int A00;
    public final Object[] A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = bArrCopyOfRange[i4];
            String[] strArr = A03;
            if (strArr[4].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A03[5] = "P1E265Ge3cQ";
            bArrCopyOfRange[i4] = (byte) ((b ^ i3) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.RL8, 1, 31, 8, 12, 9, 20, Ev3Constants.Opcode.CP_EQ16, 4, 3, Ev3Constants.Opcode.CP_EQ16, 25, 5, 8, Ev3Constants.Opcode.CP_EQ16, 29, 2, 2, 1, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR8};
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Yw != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    public C0939Yw(int i) {
        if (i > 0) {
            this.A01 = new Object[i];
            return;
        }
        throw new IllegalArgumentException(A00(20, 29, 114));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Yw != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    /* JADX WARN: Incorrect condition in loop: B:4:0x0003 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A02(T r6) {
        /*
            r5 = this;
            r4 = 0
        L1:
            int r0 = r5.A00
            if (r4 >= r0) goto L34
            java.lang.Object[] r0 = r5.A01
            r3 = r0[r4]
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0939Yw.A03
            r0 = 2
            r1 = r2[r0]
            r0 = 3
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L2e
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0939Yw.A03
            java.lang.String r1 = "IsiBXNP8"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "yZIlFrLQCuaZ"
            r0 = 7
            r2[r0] = r1
            if (r3 != r6) goto L2b
            r0 = 1
            return r0
        L2b:
            int r4 = r4 + 1
            goto L1
        L2e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L34:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0939Yw.A02(java.lang.Object):boolean");
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Yw != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC01462k
    public T A2P() {
        int i = this.A00;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.A01;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.A00 = i - 1;
        return t;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Yw != com.facebook.ads.internal.androidx.support.v4.util.Pools$SimplePool<T> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC01462k
    public boolean AE7(T instance) {
        if (!A02(instance)) {
            int i = this.A00;
            Object[] objArr = this.A01;
            if (i < objArr.length) {
                objArr[i] = instance;
                this.A00 = i + 1;
                return true;
            }
            return false;
        }
        throw new IllegalStateException(A00(0, 20, 7));
    }
}
