package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardedVideoAdExtendedListener;
import com.facebook.ads.S2SRewardedVideoAdListener;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class ZB implements AnonymousClass22 {
    public static byte[] A04;
    public static String[] A05 = {"l1o30ubgNMqwIxdsvAhdwl", "uEolzpc8zYF03u8DLAeDfs0A9wQx2vsd", "zKwy", "mFz9Za5MD8BXE4Lkxv", "Wms6Ep20", "", "s6yiLC", "izOiniaIEQHycLDhhOkzL"};
    public final ZO A00;
    public final InterfaceC01311v A01;
    public final AnonymousClass24 A02;
    public final C0896Xc A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.MOVE32_16, 28, Ev3Constants.Opcode.CP_GTEQ8, 23, 26, 18, 29, 27, 12, Ev3Constants.Opcode.CP_GTEQ8, 17, 11, Ev3Constants.Opcode.CP_GTEQ8, 22, 13, 20, 20, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_F, 35, 9, 13, 14, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, 1, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, 32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ32, 14, 9, 19, 24, 21, 17, 24, 17, 14, 3, 2, 8, 24, 3, 18, 21, 6, 19, 14, 8, 9, 24, 12, 2, 30, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE32_F, 19, 5, 5, 23, 17, 19, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, 13, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, 13, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, 13, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT8, 8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT16, 39, Ev3Constants.Opcode.MOVE8_8, 43, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.JR_LT16, 35, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.XOR8, 32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ8, 5, 20, 13};
        String[] strArr = A05;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A05;
        strArr2[1] = "11z8nLjTbJ8kXGgkHyQ0qsLYj80GB6ec";
        strArr2[2] = "E5wc";
    }

    static {
        A01();
    }

    public ZB(C0896Xc c0896Xc, AnonymousClass24 anonymousClass24, InterfaceC01311v interfaceC01311v, ZO zo) {
        this.A03 = c0896Xc;
        this.A02 = anonymousClass24;
        this.A01 = interfaceC01311v;
        this.A00 = zo;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass22
    public final void A8D(Message message) {
        com.facebook.ads.Ad adA00 = this.A02.A00();
        String strA00 = A00(203, 3, 16);
        if (adA00 == null) {
            this.A03.A07().A9C(strA00, C02717s.A0K, new C02727t(A00(0, 17, 12)));
            return;
        }
        int i = message.what;
        String strA002 = A00(120, 9, 2);
        String strA003 = A00(17, 17, 14);
        if (i != 10) {
            if (i == 2100) {
                this.A01.AEz();
                Bundle bundle = message.getData().getBundle(strA003);
                if (bundle != null) {
                    this.A02.A01 = bundle.getLong(A00(94, 26, 87));
                    this.A02.A00 = bundle.getInt(A00(69, 25, 51));
                } else {
                    this.A03.A07().A9C(strA00, C02717s.A0V, new C02727t(A00(129, 26, 89), strA002 + message));
                }
                this.A02.A01(null);
            } else if (i != 2103) {
                if (i == 2106) {
                    this.A02.A01(null);
                } else if (i == 2110) {
                    this.A01.AF9();
                } else if (i != 2010) {
                    String[] strArr = A05;
                    if (strArr[6].length() == strArr[7].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A05;
                    strArr2[6] = "eimvHB";
                    strArr2[7] = "9nAYjps8XJWkdVKe7ORqJ";
                }
            }
            if (this.A02.A04 == null) {
                return;
            }
            int i2 = message.what;
            if (i2 == 2100) {
                this.A02.A04.onAdLoaded(adA00);
                return;
            }
            if (i2 != 2110) {
                switch (i2) {
                    case ErrorMessages.ERROR_CANNOT_WRITE_TO_FILE /* 2104 */:
                        this.A02.A04.onAdClicked(adA00);
                        return;
                    case ErrorMessages.ERROR_CANNOT_DELETE_ASSET /* 2105 */:
                        this.A02.A04.onLoggingImpression(adA00);
                        return;
                    case ErrorMessages.ERROR_CANNOT_WRITE_ASSET /* 2106 */:
                        if (this.A02.A04 instanceof RewardedVideoAdExtendedListener) {
                            ((RewardedVideoAdExtendedListener) this.A02.A04).onRewardedVideoActivityDestroyed();
                            return;
                        }
                        return;
                    default:
                        switch (i2) {
                            case 3000:
                                this.A02.A04.onRewardedVideoCompleted();
                                return;
                            case 3001:
                                if (this.A02.A04 instanceof S2SRewardedVideoAdListener) {
                                    ((S2SRewardedVideoAdListener) this.A02.A04).onRewardServerSuccess();
                                    return;
                                }
                                return;
                            case AuthApiStatusCodes.AUTH_API_CLIENT_ERROR /* 3002 */:
                                if (this.A02.A04 instanceof S2SRewardedVideoAdListener) {
                                    ((S2SRewardedVideoAdListener) this.A02.A04).onRewardServerFailed();
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                }
            }
            this.A02.A04.onRewardedVideoClosed();
            return;
        }
        Bundle bundle2 = message.getData().getBundle(strA003);
        if (bundle2 != null) {
            int i3 = bundle2.getInt(A00(51, 18, 95));
            String errorMessage = bundle2.getString(A00(182, 21, 125));
            AdError adError = new AdError(i3, errorMessage);
            this.A01.AEv(adError);
            if (this.A02.A04 != null) {
                this.A02.A04.onError(adA00, adError);
            } else {
                Log.e(A00(34, 17, 59), errorMessage);
            }
        } else {
            this.A01.AEr(EnumC01301u.A05);
            this.A03.A07().A9C(strA00, C02717s.A0V, new C02727t(A00(155, 27, 49), strA002 + message));
        }
        AnonymousClass24 anonymousClass24 = this.A02;
        String[] strArr3 = A05;
        String str = strArr3[1];
        String str2 = strArr3[2];
        int errorCode = str.length();
        if (errorCode != str2.length()) {
            String[] strArr4 = A05;
            strArr4[3] = "9bbWCvtTNy4UVYSvKE";
            strArr4[4] = "MUJHaNV8";
            anonymousClass24.A01(null);
            return;
        }
        String[] strArr5 = A05;
        strArr5[6] = "1K6GDc";
        strArr5[7] = "I0Fko4DemMWRrizY9fBW0";
        anonymousClass24.A01(null);
    }
}
