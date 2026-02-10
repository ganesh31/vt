package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Je, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0543Je {
    public static C0543Je A00;
    public static byte[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C0796Tc A01(C0896Xc c0896Xc, JSONObject jSONObject, long j) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONArray(A04(136, 10, 21)).getJSONObject(0);
        C8A c8a = new C8A(C8B.A00(jSONObject2.getJSONObject(A04(100, 10, 87))), jSONObject2.optString(A04(115, 14, 88)), jSONObject2.optString(A04(0, 19, 98)));
        String strA04 = A04(26, 3, 57);
        if (jSONObject2.has(strA04)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(strA04);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                C0524Ik.A06(c0896Xc, jSONObject3, j, null);
                String strOptString = jSONObject3.optString(A04(19, 7, 39));
                String strOptString2 = jSONObject3.optString(A04(85, 15, 63));
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(A04(63, 4, 116));
                JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(A04(146, 8, 78));
                if (jSONObjectOptJSONObject != null) {
                    c8a.A0A(new AnonymousClass88(strOptString, strOptString2, jSONObjectOptJSONObject, jSONArrayOptJSONArray));
                } else {
                    c0896Xc.A0E().A4c(AdErrorType.UNKNOWN_ERROR.getErrorCode(), A04(67, 18, 82));
                }
            }
        }
        String strA042 = A04(47, 12, 116);
        if (jSONObject2.has(strA042)) {
            c8a.A0B(jSONObject2.getJSONObject(strA042));
        }
        return new C0796Tc(c8a, jSONObject.optString(A04(29, 18, 1)));
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 119);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A01 = new byte[]{Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, 23, 24, Ev3Constants.Opcode.XOR16, 0, 23, 26, 31, 18, 23, 2, 31, 25, 24, Ev3Constants.Opcode.XOR16, 3, 3, 31, 18, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ8, 23, 27, 16, 17, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, 5, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, 5, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR16, 23, Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, 23, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT8, 8, 0, 22, 22, 4, 2, 0, 18, 14, 3, 1, 7, 15, 7, 12, 22, 17, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8};
    }

    static {
        A05();
        A00 = new C0543Je();
    }

    public static synchronized C0543Je A00() {
        return A00;
    }

    private C0795Tb A02(JSONObject jSONObject) {
        return new C0795Tb(jSONObject.optString(A04(129, 7, 18), A04(0, 0, 87)), jSONObject.optInt(A04(59, 4, 3), 0), null);
    }

    private C0795Tb A03(JSONObject jSONObject) throws JSONException {
        try {
            JSONArray placements = jSONObject.getJSONArray(A04(136, 10, 21));
            JSONObject definition = placements.getJSONObject(0);
            C8B c8bA00 = C8B.A00(definition.getJSONObject(A04(100, 10, 87)));
            String featureConfig = definition.optString(A04(115, 14, 88));
            return new C0795Tb(jSONObject.optString(A04(129, 7, 18), A04(0, 0, 87)), jSONObject.optInt(A04(59, 4, 3), 0), new C8A(c8bA00, featureConfig, definition.optString(A04(0, 19, 98))));
        } catch (JSONException unused) {
            return A02(jSONObject);
        }
    }

    public final C0545Jg A06(C0896Xc c0896Xc, String str, long j) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(A04(154, 4, 90));
            char c = 65535;
            int iHashCode = strOptString.hashCode();
            String strA04 = A04(110, 5, 70);
            if (iHashCode != 96432) {
                if (iHashCode == 96784904 && strOptString.equals(strA04)) {
                    c = 1;
                }
            } else if (strOptString.equals(A04(26, 3, 57))) {
                c = 0;
            }
            if (c == 0) {
                return A01(c0896Xc, jSONObject, j);
            }
            if (c != 1) {
                JSONObject jsonResponse = jSONObject.optJSONObject(strA04);
                if (jsonResponse != null) {
                    return A02(jsonResponse);
                }
            } else {
                return A03(jSONObject);
            }
        }
        return new C0545Jg(EnumC0544Jf.A04);
    }
}
