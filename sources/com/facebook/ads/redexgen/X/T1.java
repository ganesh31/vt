package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class T1 implements InterfaceC0686Ow {
    public static byte[] A01;
    public final /* synthetic */ T0 A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 95);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{29, 27, 13, 26, 11, 4, 1, 11, 3};
    }

    public T1(T0 t0) {
        this.A00 = t0;
    }

    public /* synthetic */ T1(T0 t0, T8 t8) {
        this(t0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0686Ow
    public final void AAd() {
        this.A00.A0X(true, A00(0, 9, 55));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0686Ow
    public final void ABC() {
        if (!TextUtils.isEmpty(this.A00.A0G.A0m())) {
            this.A00.A0K.A9H(this.A00.A0G.A0m(), new NA().A03(this.A00.A07.getViewabilityChecker()).A02(this.A00.A07.getTouchDataRecorder()).A05());
            AnonymousClass29.A00(this.A00.A0G.A0I());
            this.A00.A0J.A0E().A2Z();
        }
        this.A00.A0O.A3t(this.A00.A0P.A6t());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0686Ow
    public final void ABX() {
        this.A00.A0O.A3t(this.A00.A0P.A6g());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0686Ow
    public final void ADD() {
        this.A00.A0O.AAR(15);
    }
}
