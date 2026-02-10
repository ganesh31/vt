package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public class OT implements Runnable {
    public static byte[] A02;
    public final /* synthetic */ OX A00;
    public final /* synthetic */ String A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTF, 15, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, 15, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, 15, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, 15, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, 30, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ16, 30, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, 30, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, 30, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, 30, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, 127, 32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND8, 26, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.STRINGS, 28, 26};
    }

    public OT(OX ox, String str) {
        this.A00 = ox;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(this.A01);
                if (this.A00.A05.equals(jSONObject.optString(A00(64, 7, 47)))) {
                    this.A00.A0C(OV.A00(jSONObject.optString(A00(81, 4, 49))), jSONObject.optString(A00(71, 10, 108), A00(85, 2, 78)));
                } else {
                    this.A00.A04.A04(C02717s.A11, A00(0, 30, 6));
                }
            } catch (JSONException e) {
                this.A00.A04.A04(C02717s.A15, A00(30, 34, 23) + e.getMessage());
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
