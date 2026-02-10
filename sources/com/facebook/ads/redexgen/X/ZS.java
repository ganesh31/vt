package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class ZS implements AnonymousClass14 {
    public static byte[] A02;
    public static String[] A03 = {"gOGPE1XGqnroAJihU7XGAfTAdWa21jWC", "Kcs30m2Uc1eFMAQARd2pOhOOSRswugkg", "xkwB", "vFLx4ryI8nKhSFQKGVnAMH5qObxMihWN", "NnwKyO2XMzRH0BXfVduboZ9DAJ5a5svW", "U3uRLxNZuwH", "U9y6Wp3Jad2LD1", "sOAhAPVwmiqriGnbgM61Uai8lTIQh97W"};
    public final /* synthetic */ C0417Eb A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, 4, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, 2, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, 2, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, 2, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, 127, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF};
    }

    static {
        A01();
    }

    public ZS(C0417Eb c0417Eb, Runnable runnable) {
        this.A00 = c0417Eb;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACN(AbstractC0965Zw abstractC0965Zw) {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACO(AbstractC0965Zw abstractC0965Zw) {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACP(AbstractC0965Zw abstractC0965Zw) {
        this.A00.A06.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACQ(AbstractC0965Zw abstractC0965Zw) {
        this.A00.A0E().removeCallbacks(this.A01);
        C0417Eb c0417Eb = this.A00;
        c0417Eb.A01 = abstractC0965Zw;
        c0417Eb.A0H();
        this.A00.A06.A0F(abstractC0965Zw);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACR(AbstractC0965Zw abstractC0965Zw) {
        JO.A05(A00(39, 34, 72), A00(8, 31, 67), A00(0, 8, 7));
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACS(AbstractC0965Zw abstractC0965Zw) {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void ACT(AbstractC0965Zw abstractC0965Zw, AdError adError) {
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0B.A0E().A4c(adError.getErrorCode(), adError.getErrorMessage());
        if (AdError.AD_PRESENTATION_ERROR.equals(adError) && IK.A1P(this.A00.A0B)) {
            this.A00.A06.A0G(JA.A00(AdErrorType.AD_PRESENTATION_ERROR));
        } else {
            AdError adError2 = AdError.NO_FILL;
            if (A03[2].length() != 4) {
                throw new RuntimeException();
            }
            A03[2] = "s57s";
            if (adError2.equals(adError)) {
                this.A00.A06.A0G(JA.A00(AdErrorType.NO_FILL));
            } else {
                this.A00.A06.A0G(JA.A00(AdErrorType.INTERNAL_ERROR));
            }
        }
        this.A00.A0M(abstractC0965Zw);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void onRewardedVideoActivityDestroyed() {
        this.A00.A06.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass14
    public final void onRewardedVideoClosed() {
        this.A00.A06.A0A();
    }
}
