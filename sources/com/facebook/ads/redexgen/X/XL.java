package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class XL implements K7 {
    public static byte[] A01;
    public final /* synthetic */ C0895Xb A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT16, 15, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, 127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE};
    }

    public XL(C0895Xb c0895Xb) {
        this.A00 = c0895Xb;
    }

    @Override // com.facebook.ads.redexgen.X.K7
    public final void A94(int i, Throwable th) {
        Log.e(A00(0, 17, 13), A00(17, 17, 85), th);
        this.A00.A07().A9C(A00(34, 12, 21), i, new C02727t(th));
    }
}
