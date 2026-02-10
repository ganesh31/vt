package com.facebook.ads.redexgen.X;

import android.view.View;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class M6 implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ C0792Sy A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-27, Ev3Constants.Opcode.MAILBOX_READ, -25, Ev3Constants.Opcode.MAILBOX_TEST, -28, -25, -30, -72, -23, Ev3Constants.Opcode.COM_REMOVE, -72, -31, -34, Ev3Constants.Opcode.MAILBOX_OPEN, -32};
    }

    public M6(C0792Sy c0792Sy) {
        this.A00 = c0792Sy;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A06.A3t(A00(0, 15, 9));
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
