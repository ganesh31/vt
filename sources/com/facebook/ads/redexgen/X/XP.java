package com.facebook.ads.redexgen.X;

import com.facebook.ads.AudienceNetworkAds;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class XP extends K1 {
    public static byte[] A02;
    public final /* synthetic */ AudienceNetworkAds.InitListener A00;
    public final /* synthetic */ C0895Xb A01;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.XOR16};
    }

    public XP(C0895Xb c0895Xb, AudienceNetworkAds.InitListener initListener) {
        this.A01 = c0895Xb;
        this.A00 = initListener;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        try {
            XA.A02().A0C(this.A01);
        } catch (Throwable th) {
            this.A01.A07().A3S(th);
        }
        C8G.A0C(this.A01);
        AudienceNetworkAds.InitListener initListener = this.A00;
        if (initListener != null) {
            C8G.A04(initListener, new C8F(true, A00(0, 29, 0)));
        }
    }
}
