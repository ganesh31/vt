package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class S3 extends K1 {
    public static byte[] A01;
    public final /* synthetic */ OE A00;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.COM_GET, -67, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE8, -67, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILE};
    }

    public S3(OE oe) {
        this.A00 = oe;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (!this.A00.A03) {
            this.A00.A0I(A00(0, 24, 12));
        }
    }
}
