package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class OC implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ AnonymousClass89 A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.COM_SET, -25, -30, -29, -19, Ev3Constants.Opcode.WRITE32, -22, -33, -9, -32, -33, -31, -23, Ev3Constants.Opcode.ARRAY_READ, -16, -16, -19, -16};
    }

    public OC(AnonymousClass89 anonymousClass89) {
        this.A00 = anonymousClass89;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A0I(A00(0, 18, 82));
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
