package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Nc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0641Nc implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ AnonymousClass95 A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.MOVEF_F, 0, 13, 12, 6, Ev3Constants.Opcode.MOVE32_16, 5, 8, 16, 11, 8, 10, 2, Ev3Constants.Opcode.RL8, 27, 27, 6, 27};
    }

    public RunnableC0641Nc(AnonymousClass95 anonymousClass95) {
        this.A00 = anonymousClass95;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A0M.ACz(A00(0, 18, 110));
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
