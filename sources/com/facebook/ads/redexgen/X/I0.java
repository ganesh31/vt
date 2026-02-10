package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class I0 {
    public static byte[] A02;
    public static String[] A03 = {"ByJYsTLYuoR6uc8r", "JtyXwt9Aly6TcqGHtKIVJmBsk4OeLfoM", "a9HBAd1W81XiearAjjAT3V1ZsLEmO9Oi", "EXNlrjnsmLCbvnLTR5jNuRmyx9d0ZBX8", "CaQoJFxeqSTbWtIeh0kRdnuLPh9NlfCW", "NDFH7JBJhJBLaqfKHqozYt4fbxKVNhf7", "NTYlS1n6YEIgBX9wiCzSTuRNkv1W0ADe", "oBB1NAAyCwUYb6ONAQdFrjyju4xXh"};
    public final int A00;
    public final List<byte[]> A01;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, 127, Ev3Constants.Opcode.JR_NEQ16};
    }

    static {
        A02();
    }

    public I0(List<byte[]> initializationData, int i) {
        this.A01 = initializationData;
        this.A00 = i;
    }

    public static I0 A00(C0492Hc c0492Hc) throws C9Y {
        try {
            c0492Hc.A0Z(21);
            int iA0E = c0492Hc.A0E() & 3;
            int iA0E2 = c0492Hc.A0E();
            int i = 0;
            int iA06 = c0492Hc.A06();
            for (int i2 = 0; i2 < iA0E2; i2++) {
                c0492Hc.A0Z(1);
                int csdStartPosition = c0492Hc.A0I();
                for (int csdLength = 0; csdLength < csdStartPosition; csdLength++) {
                    int numberOfArrays = c0492Hc.A0I();
                    int lengthSizeMinusOne = numberOfArrays + 4;
                    i += lengthSizeMinusOne;
                    c0492Hc.A0Z(numberOfArrays);
                }
            }
            c0492Hc.A0Y(iA06);
            byte[] bArr = new byte[i];
            int bufferPosition = 0;
            String[] strArr = A03;
            String str = strArr[2];
            String str2 = strArr[4];
            int numberOfArrays2 = str.charAt(26);
            int lengthSizeMinusOne2 = str2.charAt(26);
            if (numberOfArrays2 != lengthSizeMinusOne2) {
                A03[7] = Component.CHIP_TYPE_FILTER;
                for (int i3 = 0; i3 < iA0E2; i3++) {
                    c0492Hc.A0Z(1);
                    int iA0I = c0492Hc.A0I();
                    for (int csdStartPosition2 = 0; csdStartPosition2 < iA0I; csdStartPosition2++) {
                        int csdLength2 = c0492Hc.A0I();
                        byte[] bArr2 = HY.A03;
                        int lengthSizeMinusOne3 = HY.A03.length;
                        System.arraycopy(bArr2, 0, bArr, bufferPosition, lengthSizeMinusOne3);
                        int lengthSizeMinusOne4 = HY.A03.length;
                        int bufferPosition2 = bufferPosition + lengthSizeMinusOne4;
                        byte[] bArr3 = c0492Hc.A00;
                        int lengthSizeMinusOne5 = c0492Hc.A06();
                        System.arraycopy(bArr3, lengthSizeMinusOne5, bArr, bufferPosition2, csdLength2);
                        bufferPosition = bufferPosition2 + csdLength2;
                        c0492Hc.A0Z(csdLength2);
                    }
                }
                int numberOfArrays3 = iA0E + 1;
                return new I0(i == 0 ? null : Collections.singletonList(bArr), numberOfArrays3);
            }
            throw new RuntimeException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new C9Y(A01(0, 25, 65), e);
        }
    }
}
