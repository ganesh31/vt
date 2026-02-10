package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public class FA extends AbstractC0778Sk {
    public static byte[] A02;
    public final /* synthetic */ C0979aA A00;
    public final /* synthetic */ C0969a0 A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.TIMER_READ_US, -68, -68, -71, -68, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -65, -66, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -72, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -66, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -71, -72, 2, -2, -3, 0};
    }

    public FA(C0979aA c0979aA, C0969a0 c0969a0) {
        this.A00 = c0979aA;
        this.A01 = c0969a0;
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void AAF() {
        this.A00.A0E = true;
        if (!this.A00.A0F) {
            return;
        }
        this.A00.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0778Sk, com.facebook.ads.redexgen.X.N3
    public final void AAV(String str, Map<String, String> extraData) throws SecurityException {
        this.A00.A03.A0E().A3Z();
        Uri uriA00 = KT.A00(str);
        if (A00(22, 4, 82).equals(uriA00.getScheme()) && C00910g.A04(uriA00.getAuthority()) && this.A00.A00 != null) {
            this.A00.A00.AAO(this.A00);
        }
        AbstractC00900f adAction = C00910g.A00(this.A00.A03, this.A00.A04, this.A01.A6B(), uriA00, extraData);
        if (adAction == null) {
            return;
        }
        try {
            this.A00.A03.A0E().A3W();
            adAction.A0C();
        } catch (Exception e) {
            Log.e(C0979aA.A0I, A00(0, 22, 0), e);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0778Sk, com.facebook.ads.redexgen.X.N3
    public final void ABC() {
        this.A00.A03.A0E().A3a(this.A00.A01 != null);
        if (this.A00.A01 == null) {
            return;
        }
        this.A00.A01.A02();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0778Sk, com.facebook.ads.redexgen.X.N3
    public final void ABu() {
        this.A00.A03.A0E().A3c();
        this.A00.A01.A07();
    }

    @Override // com.facebook.ads.redexgen.X.N3
    public final void ADD() {
    }
}
