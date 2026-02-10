package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class TX extends K1 {
    public static byte[] A01;
    public static String[] A02 = {"562InPUOhACtlwCEtN", "R5lwX4z8RDFVh5E8umVQyGbxSoVGO", "CYUCoKvLVtAS439EMb", "ChKnavF9Nqo0oetaNymcfBGaHAWTYXo2", "g5ZzVDftJQYE4wszTnHA7JY3RdMW3", "1hyLjyvULyVtl4OO", "Eld6CqAd7cnvJnvbiWS", "Re88eRXq7VTIVsZrXxwUq3yVYBRsOkYZ"};
    public final /* synthetic */ Context A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, -128, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_BUTTON};
    }

    static {
        A02();
    }

    public TX(Context context) {
        this.A00 = context;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        int returnMinSdkVersion;
        if (C0564Kb.A02 == EnumC0563Ka.A02) {
            return;
        }
        SharedPreferences sharedPreferencesA00 = C0550Jm.A00(this.A00);
        String strA00 = A00(0, 16, 10);
        int i = sharedPreferencesA00.getInt(strA00, -1);
        if (i != -1) {
            int unused = C0564Kb.A00 = i;
            C0564Kb.A02 = EnumC0563Ka.A02;
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            returnMinSdkVersion = C0564Kb.A03(this.A00);
        } else {
            returnMinSdkVersion = C0564Kb.A02(this.A00);
        }
        int unused2 = C0564Kb.A00 = returnMinSdkVersion;
        int returnMinSdkVersion2 = A02[7].charAt(31);
        if (returnMinSdkVersion2 == 71) {
            throw new RuntimeException();
        }
        A02[3] = "Y4NBnL2AiN9ppE2ANDhRNdYoO8WQhPKC";
        sharedPreferencesA00.edit().putInt(strA00, returnMinSdkVersion).commit();
        C0564Kb.A02 = EnumC0563Ka.A02;
    }
}
