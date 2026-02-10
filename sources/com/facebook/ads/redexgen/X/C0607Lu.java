package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.view.View;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Lu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0607Lu {
    public static byte[] A00;
    public static String[] A01 = {"Ja1bzDC4XO6MJovALms6", "IsGiV6tW8eEZvxsgDHoXbhWPQfEYRFJe", "F2wXUvOdg1ErZ5Wo6Cgjufn4T4zC8kyY", "0BOYk9mrV7ZAWg7WZWP8YYSS1bLPwSw8", "ohe2pYr3qvUc9pGZYOoHj0caDSEXBlEt", "i3VOTigCB6pNI1", "51BdPbZeK1jUSv1wKhHS", "aZfUmaE3Xil8RoSsFIMTsgdGf"};

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[1].charAt(18) != strArr[4].charAt(18)) {
                throw new RuntimeException();
            }
            A01[3] = "NODd4hgwoPsa2k2MnOsaUDtymSUydbAu";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 118);
            i4++;
        }
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, 14, 31, 18, 30, 21, 24, 30, Ev3Constants.Opcode.MOVE16_16, 30, 15, 12, 20, 9, 16, 9, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE32_F, 32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, 43, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_EQF, 1, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, 35, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQF, 10, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQF, 14, Ev3Constants.Opcode.OR16, 43, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.AND32, 43, Ev3Constants.Opcode.JR_EQF, 25, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND32, 35, 35, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_F, 5, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F};
    }

    static {
        A02();
    }

    public static View A00(C0896Xc c0896Xc, Throwable th) {
        A03(c0896Xc, th);
        return new View(c0896Xc);
    }

    public static void A03(C0896Xc c0896Xc, Throwable th) {
        c0896Xc.A07().A9C(A01(85, 15, 44), C02717s.A1v, new C02727t(th));
        Log.e(A01(0, 17, 13), A01(17, 68, 57), th);
    }
}
