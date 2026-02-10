package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Hf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0495Hf extends IOException {
    public static byte[] A00;
    public static String[] A01 = {"9oUH6IggskzJ9KRnNq9fhlyXZqfLC7qm", "O", "6vBLsFlXvIsZh7TCn1R3IT4lCv45HTaK", "MDpcepjwzWMs517m4Ih6aUQSJk", "3hrQycwauA7dGDeH7qJo", "b1qkSdZDeqb", "rPde78X67wgfjzgLBIP3X6whAm", "c"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[4].length() != 20) {
                throw new RuntimeException();
            }
            A01[5] = "xrQk8FQC87O";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 60);
            i4++;
        }
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_F, 17, 10, 12, 17, 10, 23, 26, Ev3Constants.Opcode.JR_NAN, 23, 12, 12, Ev3Constants.Opcode.JR_NAN, 15, 12, 20, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_8, 19, 17, 10, 12, 17, 10, 23, 26, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.MOVEF_32};
    }

    static {
        A01();
    }

    public C0495Hf(int i, int i2) {
        super(A00(10, 27, 95) + i + A00(0, 10, 118) + i2 + A00(37, 1, 95));
    }
}
