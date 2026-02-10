package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class KH implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C0896Xc A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT16};
    }

    public KH(C0896Xc c0896Xc) {
        this.A00 = c0896Xc;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            C02727t c02727t = new C02727t(A00(0, 4, 88));
            c02727t.A03(1);
            c02727t.A04(1);
            c02727t.A08(false);
            this.A00.A07().A9D(A00(4, 7, 112), C02717s.A1Y, c02727t);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
