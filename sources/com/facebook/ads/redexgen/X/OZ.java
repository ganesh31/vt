package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class OZ {
    public static byte[] A00;
    public static String[] A01 = {"xPMOoUfbkmQ5kvnU3jbgLL47OcFEjU7z", "1dodMLotzUEJucQn2MWgY64F", "Ei0kY7ZOP", "czo3jP2JN", "", "hHdeWCinA2EaAz86iaUgwk6OrkZVXmHI", "CkfkaUvdCRi5J5AIUl6JSr62iIVQ3RiE", "AT3hLPm3hPYjZ73rxoY4ER"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static OY A00(C0896Xc c0896Xc, JSONObject jSONObject, C6M c6m, C0522Ii c0522Ii, O9 o9, boolean z) throws JSONException {
        boolean z2;
        String strA0R;
        String strA0R2;
        boolean z3 = z;
        String strA01 = A01(142, 3, 82);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String strOptString = jSONObject.optString(A01(92, 26, 126));
        String strOptString2 = jSONObject.optString(A01(51, 41, 80));
        arrayList3.add(strOptString);
        arrayList3.add(strOptString2);
        if (z3) {
            strA0R = c6m.A0R(strOptString);
            strA0R2 = c6m.A0R(strOptString2);
            if (strOptString.equals(strA0R) || strOptString2.equals(strA0R2)) {
                z3 = false;
                z2 = false;
            } else {
                z2 = z3;
            }
        } else {
            z2 = z3;
            strA0R = strOptString;
            strA0R2 = strOptString2;
        }
        c0522Ii.A04(EnumC0521Ih.A0P, null);
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(133, 4, 36));
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString(strA01) != null) {
                arrayList.add(jSONObjectOptJSONObject.optString(strA01));
                if (z2) {
                    jSONObjectOptJSONObject.put(strA01, c6m.A0Q(jSONObjectOptJSONObject.optString(strA01)));
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A01(118, 15, 1));
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString3 = jSONArrayOptJSONArray.optString(i);
                    arrayList.add(strOptString3);
                    if (z2) {
                        jSONArrayOptJSONArray.put(i, c6m.A0Q(strOptString3));
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(A01(43, 8, 26));
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    A03(arrayList, arrayList2, jSONArrayOptJSONArray2.optJSONObject(i2), c6m, z2);
                }
            } else {
                A03(arrayList, arrayList2, jSONObject, c6m, z2);
            }
        } catch (JSONException unused) {
            o9.A04(C02717s.A15, A01(0, 43, 79));
        }
        return new OY(jSONObject, strA0R, strA0R2, arrayList, arrayList2, arrayList3, z3);
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, 32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, 32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, 32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQ32, 32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, 39, Ev3Constants.Opcode.MOVE32_32, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT16, 43, 32, Ev3Constants.Opcode.XOR32, 17, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR32, 17, 39, 35, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.MOVEF_16, 2, 8, 4, 5, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ16, 21, 10, 7, 6, 12, Ev3Constants.Opcode.MOVEF_8, 22, 17, 15};
    }

    static {
        A02();
    }

    public static void A03(ArrayList<String> videoUrls, ArrayList<String> arrayList, JSONObject jSONObject, C6M c6m, boolean z) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(137, 5, 106));
        if (jSONObjectOptJSONObject != null) {
            String strA01 = A01(142, 3, 82);
            if (A01[1].length() == 1) {
                throw new RuntimeException();
            }
            A01[7] = "G1neCcMuoIIVUH8A2yIEObncf";
            if (jSONObjectOptJSONObject.optString(strA01) != null) {
                String strOptString = jSONObjectOptJSONObject.optString(strA01);
                videoUrls.add(strOptString);
                if (z) {
                    jSONObjectOptJSONObject.put(strA01, c6m.A0Q(strOptString));
                }
            }
        }
        String strA012 = A01(145, 9, 44);
        if (!TextUtils.isEmpty(jSONObject.optString(strA012))) {
            String strOptString2 = jSONObject.optString(strA012);
            arrayList.add(strOptString2);
            if (z) {
                jSONObject.put(strA012, c6m.A0R(strOptString2));
            }
        }
    }
}
