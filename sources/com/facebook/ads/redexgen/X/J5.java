package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public class J5 implements Runnable {
    public static byte[] A03;
    public final /* synthetic */ C7N A00;
    public final /* synthetic */ J8 A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{3, 27, 5, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, 39, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, 27, Ev3Constants.Opcode.RL16, 32};
    }

    public J5(J8 j8, String str, C7N c7n) {
        this.A01 = j8;
        this.A02 = str;
        this.A00 = c7n;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ArrayList arrayList;
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            C02727t c02727t = new C02727t(A00(0, 3, 52));
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONObject.put(A00(3, 7, 45), jSONArray);
            jSONObject.put(A00(19, 10, 61), this.A02);
            synchronized (this.A01.A0D) {
                arrayList = new ArrayList(this.A01.A0D);
                this.A01.A0D.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                J7 r = (J7) it.next();
                jSONArray.put(A00(0, 0, 60) + r.A00 + ';' + r.A02 + ';' + r.A01);
            }
            c02727t.A05(jSONObject);
            c02727t.A03(1);
            this.A00.A07().A9D(A00(10, 9, 82), C02717s.A2Q, c02727t);
        } catch (JSONException unused) {
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
