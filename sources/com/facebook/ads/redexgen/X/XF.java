package com.facebook.ads.redexgen.X;

import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class XF implements C0S {
    public static byte[] A01;
    public static String[] A02 = {"EcOoOPxvgIM5VM8gU5MNIX90mja3CaI7", "nhJ", "HCYDUCxXnFbS3htlRPDiG7BoiyzyMxIV", "Fv3YAwH75PiBj9X6AN971g", "yIx", "", "9xkhFmOksAfwag3lVFNPfz", "xjMRz"};
    public final C7N A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 90);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        String[] strArr = A02;
        if (strArr[1].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[0] = "mKsg4hxQhHaV0fiKABuoeRg1A6SJU8YP";
        strArr2[2] = "TgUrCFxQKf96ICwhyLjRHk1rYV6JKdAm";
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.BP0, -18, 29, 22, 22, 13, 20, -12, 35, 28, 28, 19, 26, -24, Ev3Constants.Opcode.WRITE32, -3, 12, Ev3Constants.Opcode.OR32, -16, Ev3Constants.Opcode.OR16, 16, 25, 31, 10, Ev3Constants.Opcode.MAILBOX_TEST, -22, -29, -29, Ev3Constants.Opcode.MAILBOX_READ, -31, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F};
    }

    static {
        A01();
    }

    public XF(C7N c7n) {
        this.A00 = c7n;
    }

    private void A02(int i, String str, JSONObject jSONObject, boolean z) throws JSONException {
        C02727t c02727t = new C02727t(A00(4, 6, 78));
        c02727t.A05(jSONObject);
        c02727t.A03(1);
        c02727t.A07(z);
        try {
            jSONObject.put(A00(33, 13, 121), C02657m.A0H(this.A00));
        } catch (JSONException unused) {
        }
        this.A00.A07().A9D(A00(27, 6, 27), i + 4000, c02727t);
        if (this.A00.A04().A8f()) {
            String str2 = A00(10, 8, 84) + str + A00(0, 1, 35) + i + A00(1, 3, 14) + jSONObject.toString();
        }
    }

    @VisibleForTesting
    public static boolean A03(C0T c0t) {
        for (C0T c0t2 : X7.A09) {
            if (c0t2.equals(c0t)) {
                String[] strArr = A02;
                if (strArr[5].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A02;
                strArr2[0] = "Wnbl1SxbPUMoFXuq6aB18pNeXqZWWzDi";
                strArr2[2] = "Lc0ARXxjXBXBpMD71LOao0gY4EKFysHu";
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.C0S
    public final void A9E(C0T c0t, JSONObject jSONObject) throws JSONException {
        A02(c0t.A02(), c0t.toString(), jSONObject, A03(c0t));
    }

    @Override // com.facebook.ads.redexgen.X.C0S
    public final void A9Q(int i, JSONObject jSONObject) throws JSONException {
        A02(i, A00(18, 9, 81) + i, jSONObject, false);
    }
}
