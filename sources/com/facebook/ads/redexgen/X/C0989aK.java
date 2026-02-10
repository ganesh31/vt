package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.aK, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0989aK extends AbstractC00900f {
    public static byte[] A01;
    public static final String A02;
    public final Uri A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.TIMER_READY, -127, Ev3Constants.Opcode.MOVE8_32, -127, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.JR_LTEQF, -128, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQF, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE8_32};
    }

    static {
        A01();
        A02 = C0989aK.class.getSimpleName();
    }

    public C0989aK(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, Uri uri) {
        super(c0896Xc, interfaceC0514Ia, str);
        this.A00 = uri;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00900f
    public final void A0C() {
        try {
            KS.A0A(new KS(), super.A00, this.A00, this.A02);
        } catch (Exception unused) {
            String str = A00(0, 25, 17) + this.A00.toString();
        }
    }
}
