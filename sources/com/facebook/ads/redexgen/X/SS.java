package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class SS extends K1 {
    public static byte[] A02;
    public final /* synthetic */ C0642Nd A00;
    public final /* synthetic */ C02546y A01;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-96, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MEMORY_WRITE, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, -57, Ev3Constants.Opcode.WRITE8, -57, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEFILE};
    }

    public SS(C0642Nd c0642Nd, C02546y c02546y) {
        this.A00 = c0642Nd;
        this.A01 = c02546y;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A00.A0P.getState() == Q7.A02 && this.A00.A0P.getCurrentPositionInMillis() == A00()) {
            this.A00.A0M.ACz(A00(0, 22, 75));
        }
    }
}
