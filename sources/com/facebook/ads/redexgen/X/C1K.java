package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.1K, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C1K {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{43, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, 28, 29, 39, 23, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8};
    }

    public static List<C1C> A01(JSONArray jSONArray, JSONObject jSONObject, C0896Xc c0896Xc, C1O c1o) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (i == 0) {
                    A03(jSONObject2, jSONObject);
                }
                C1C c1cA00 = C1C.A00(jSONObject2);
                c1o.A3C(c1cA00, jSONObject2);
                arrayList.add(c1cA00);
            } catch (JSONException e) {
                c0896Xc.A07().A9C(A00(8, 7, 31), C02717s.A2A, new C02727t(e));
            }
        }
        return arrayList;
    }

    public static void A03(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!next.equals(A00(15, 9, 110)) && !next.equals(A00(0, 8, 126)) && !jSONObject.has(next)) {
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
    }
}
