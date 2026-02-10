package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.89, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class AnonymousClass89 extends AbstractC0673Oj {
    public static byte[] A01;
    public final /* synthetic */ OE A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -65, -65, -68, -65};
    }

    public AnonymousClass89(OE oe) {
        this.A00 = oe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(P8 p8) {
        new Handler(Looper.getMainLooper()).post(new OC(this));
        this.A00.A0B.AD0(A00(0, 5, 60), this.A00.A03());
    }
}
