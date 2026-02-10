package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Bf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0358Bf {
    public static byte[] A02;
    public static final C0358Bf A03;
    public final long A00;
    public final long A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE8_32, 29, 0, 4, 12, Ev3Constants.Opcode.MOVEF_8, 26, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LT32};
    }

    static {
        A01();
        A03 = new C0358Bf(0L, 0L);
    }

    public C0358Bf(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0358Bf c0358Bf = (C0358Bf) obj;
        return this.A01 == c0358Bf.A01 && this.A00 == c0358Bf.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }

    public final String toString() {
        return A00(11, 8, 83) + this.A01 + A00(0, 11, 100) + this.A00 + A00(19, 1, 1);
    }
}
