package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Zd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0946Zd extends K1 {
    public static byte[] A03;
    public final /* synthetic */ C0979aA A00;
    public final /* synthetic */ C01261q A01;
    public final /* synthetic */ C0435Et A02;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{32, 5, 0, 17, 21, 4, 19, Ev3Constants.Opcode.JR_FALSE, 21, 8, 12, 4, 14, 20, 21, Ev3Constants.Opcode.CP_EQF};
    }

    public C0946Zd(C0435Et c0435Et, C01261q c01261q, C0979aA c0979aA) {
        this.A02 = c0435Et;
        this.A01 = c01261q;
        this.A00 = c0979aA;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A02.A0P(this.A01);
        this.A02.A0M(this.A00);
        this.A02.AAv(new JA(AdErrorType.NETWORK_ERROR, A00(0, 16, 43)));
    }
}
