package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Rh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0749Rh extends K1 {
    public static byte[] A01;
    public final /* synthetic */ C7J A00;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT16, 18, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_FALSE, 18, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, 18, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32};
    }

    public C0749Rh(C7J c7j) {
        this.A00 = c7j;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A07) {
            this.A00.A0G(A00(0, 24, 76));
        }
    }
}
