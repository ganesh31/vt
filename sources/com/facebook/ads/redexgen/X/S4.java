package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class S4 extends K1 {
    public static byte[] A01;
    public final /* synthetic */ OE A00;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{5, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_NEQF, 32, 39, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_NEQF, 35, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8};
    }

    public S4(OE oe) {
        this.A00 = oe;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A04) {
            this.A00.A0I(A00(0, 27, 122));
        }
    }
}
