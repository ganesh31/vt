package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class ZY implements InterfaceC01070x {
    public static byte[] A02;
    public static String[] A03 = {"CodBKn6Rx4Nd2NCJ9VlYeJoUvBmT0K9p", "5Rf8WjvcJZOUdeEvkpnEyeT6h0OK8cqO", "9H9umRBAwWbsUQsHVAjP1GvoefoGWKiv", "nqryT6E7", "BkgpBj4q", "vUmBCwuwnOwC6wDkIlhiKnb32h6Srhe1", "47HB5bdSxtP74yDXUEGozfNjn4WOkRGN", "xids5JFtyjlo4uGEh5DI8Wwgi7h0jVQM"};
    public final /* synthetic */ C0434Es A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] ^ i3) ^ 34;
            String[] strArr = A03;
            if (strArr[5].charAt(5) == strArr[1].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "sVZQ6Ml9fBzEITS5ybXWTtwXQoWqWbAN";
            strArr2[1] = "MwEMOJFXQFuJpU8zWQ85tYeWswvxAO3B";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_8, 15, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_EQ32, 39, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_EQ32, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, 7, 32, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, 15, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.SYSTEM, 39, 32, Ev3Constants.Opcode.MOVE32_32, 43, 32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.SYSTEM, 24, 7, 11, 25, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.JR_LT32, 11, 10, Ev3Constants.Opcode.RL16, 10, 16, 1, 22, 23, 16, 13, 16, 13, 5, 8, Ev3Constants.Opcode.XOR8, 11, 3, 3, 13, 10, 3, Ev3Constants.Opcode.RL16, 9, 20, 22, 1, 23, 23, 13, 11, 10};
    }

    static {
        A01();
    }

    public ZY(C0434Es c0434Es, Runnable runnable) {
        this.A00 = c0434Es;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABE(C0978a9 c0978a9, String str, boolean z) {
        this.A00.A06.A0C();
        boolean z2 = !TextUtils.isEmpty(str);
        if (z && z2) {
            try {
                Intent intent = new Intent(A00(84, 26, 108));
                intent.setData(KT.A00(str));
                KG.A0B(this.A00.A0B, intent);
            } catch (KE e) {
                Throwable cause = e.getCause();
                Throwable cause2 = e;
                if (cause != null) {
                    cause2 = e.getCause();
                }
                this.A00.A0B.A07().A9C(A00(73, 11, 41), C02717s.A04, new C02727t(cause2));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABF(C0978a9 c0978a9) {
        this.A00.A06.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABG(C0978a9 c0978a9) {
        this.A00.A06.A05();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABH(C0978a9 c0978a9) {
        if (c0978a9 != this.A00.A00) {
            return;
        }
        if (c0978a9 == null) {
            this.A00.A0B.A07().A9C(A00(110, 3, 45), C02717s.A0X, new C02727t(A00(7, 37, 108)));
            ABI(c0978a9, AdError.internalError(AdError.INTERNAL_ERROR_2004));
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        C0434Es c0434Es = this.A00;
        c0434Es.A01 = c0978a9;
        c0434Es.A0H();
        this.A00.A06.A0F(c0978a9);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABI(C0978a9 c0978a9, AdError adError) {
        if (c0978a9 != this.A00.A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0M(c0978a9);
        this.A00.A0B.A0E().A4c(adError.getErrorCode(), adError.getErrorMessage());
        this.A00.A06.A0G(new JA(adError.getErrorCode(), adError.getErrorMessage()));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABJ(C0978a9 c0978a9) {
        JO.A05(A00(113, 31, 70), A00(44, 29, 54), A00(0, 7, 121));
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABK() {
        this.A00.A06.A08();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABL() {
        this.A00.A06.A06();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void ABM() {
        this.A00.A06.A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01070x
    public final void onInterstitialActivityDestroyed() {
        this.A00.A06.A02();
    }
}
