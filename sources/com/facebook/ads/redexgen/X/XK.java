package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class XK implements QE {
    public static byte[] A01;
    public final C0895Xb A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 127);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-2, Ev3Constants.Opcode.COM_GET, -20, -24, Ev3Constants.Opcode.COM_GET, -10, 21, 21, 18, Ev3Constants.Opcode.COM_GET, -8, 21, 27, 26, 15, 20, 13, Ev3Constants.Opcode.COM_GET, -6, 21, 17, 11, 20, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, 30, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT16};
    }

    public XK(C0895Xb c0895Xb) {
        this.A00 = c0895Xb;
    }

    @Override // com.facebook.ads.redexgen.X.QE
    public final Map<String, String> A5Y(boolean z) {
        HashMap map = new HashMap();
        if (!C02355y.A00().A04()) {
            map.put(A00(0, 23, 39), C8N.A00().A01(this.A00, true).A7k());
        }
        map.put(A00(23, 10, 114), C8R.A06(new AnonymousClass82(this.A00), this.A00, z));
        return map;
    }
}
