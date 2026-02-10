package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class UA implements IY {
    public static byte[] A02;
    public static String[] A03 = {"4VJF", "NMiFc9mQHDdEdTYDts8ebbMyjIljV2c0", "gJxI4lQggzgG7l1t48TOLBAVsZm4smpW", "RC", "7emK", "VnvWTQ3PSRLSSOUq71E5D", "jZ42e8scbVg896gjqaujwC7", "gj"};
    public static final String A04;
    public C0895Xb A00;
    public X6 A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A03;
            if (strArr[0].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "6iaNxoAqzoeupDn53l2Cm";
            strArr2[6] = "N7vye13Dqewush4C3JTfsv4";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 104);
            i4++;
        }
    }

    public static void A05() {
        A02 = new byte[]{21, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, 21, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_NEQ16, 21, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT16, 127, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, 1, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, 1, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, 1, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ8, 1, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, 15, 1, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, 27, 1, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.STRINGS, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_32, 4, 19, 23, 4, 19, Ev3Constants.Opcode.JR_FALSE, 19, 4, 21, 20, 19, 15, 4, 5, Ev3Constants.Opcode.JR_FALSE, 15, 14, 15, Ev3Constants.Opcode.CP_EQ8, 19, 4, 21, 19, 24, 0, 3, 13, 4, Ev3Constants.Opcode.JR_FALSE, 4, 19, 19, 14, 19, Ev3Constants.Opcode.JR_FALSE, 2, 14, 5, 4, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.XOR32, 28, 11, 15, 28, 11, Ev3Constants.Opcode.CP_GTEQ16, 11, 28, 13, 12, 11, 23, 28, 29, Ev3Constants.Opcode.CP_GTEQ16, 11, 28, 13, 11, 0, 24, 27, 21, 28, Ev3Constants.Opcode.CP_GTEQ16, 28, 11, 11, 22, 11, Ev3Constants.Opcode.CP_GTEQ16, 26, 22, 29, 28, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, 35, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ8, 35, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT32, 35, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQF, 35, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQF, 35, 6, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_NEQF, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NEQF, 35, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, 39, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, 26, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, 26, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECTF, 26, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT8, 26, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECTF, 26, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, 26, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, 26, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQ16, 127, Ev3Constants.Opcode.JR_GT16, 17, 2, 17, 26, 0, 7, 6, 5, 1, 20, 21, 18, 5, Ev3Constants.Opcode.CP_EQ16, 3, 15, 14, 6, 9, 7, Ev3Constants.Opcode.CP_EQ16, 5, 22, 5, 14, 20, Ev3Constants.Opcode.CP_EQ16, 13, 1, 7, 9, 3, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, 24, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL32, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MOVEF_8, 39, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F};
    }

    static {
        A05();
        A04 = UA.class.getSimpleName();
    }

    public UA(C0895Xb c0895Xb, X6 x6) {
        this.A00 = c0895Xb;
        this.A01 = x6;
    }

    public static JSONArray A01(C0895Xb c0895Xb, JSONArray jSONArray, JSONArray jSONArray2) {
        int i = 0;
        if (jSONArray != null) {
            int limit = jSONArray.length();
            i = 0 + limit;
        }
        if (jSONArray2 != null) {
            int limit2 = jSONArray2.length();
            i += limit2;
        }
        return A02(c0895Xb, jSONArray, jSONArray2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f5, code lost:
    
        if (r22 <= 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f7, code lost:
    
        if (r4 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f9, code lost:
    
        r7.put(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fc, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fd, code lost:
    
        if (r3 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ff, code lost:
    
        r7.put(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray A02(com.facebook.ads.redexgen.X.C0895Xb r19, org.json.JSONArray r20, org.json.JSONArray r21, int r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.UA.A02(com.facebook.ads.redexgen.X.Xb, org.json.JSONArray, org.json.JSONArray, int):org.json.JSONArray");
    }

    private JSONObject A03() throws JSONException {
        JSONArray jSONArrayA03;
        JSONObject jSONObjectA5i = this.A01.A5i();
        JSONArray jSONArrayA5h = this.A01.A5h();
        if (IM.A0P(this.A00) && (jSONArrayA03 = C02737u.A03(this.A00)) != null && jSONArrayA03.length() > 0) {
            C0895Xb c0895Xb = this.A00;
            String[] strArr = A03;
            if (strArr[7].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[1] = "DqeH9SIpXFi3b8zfs8mhzwqF8zVFhPmm";
            strArr2[2] = "TV1z9woSYeZeWz7dxNs9KlrMFeTbS55S";
            jSONArrayA5h = A01(c0895Xb, jSONArrayA03, jSONArrayA5h);
        }
        JSONObject jSONObject = null;
        if (jSONArrayA5h != null) {
            try {
                jSONObject = new JSONObject();
                if (jSONObjectA5i != null) {
                    jSONObject.put(A00(439, 6, 32), jSONObjectA5i);
                }
                jSONObject.put(A00(387, 6, 28), jSONArrayA5h);
            } catch (JSONException unused) {
                return null;
            }
        }
        return jSONObject;
    }

    private JSONObject A04(int i) throws JSONException {
        int iA08;
        JSONArray jSONArrayA04;
        Pair<JSONObject, JSONArray> tokensAndEvents = this.A01.A7r(i);
        JSONObject jSONObject = (JSONObject) tokensAndEvents.first;
        JSONArray debugLogEvents = (JSONArray) tokensAndEvents.second;
        if (IM.A0P(this.A00) && (jSONArrayA04 = C02737u.A04(this.A00, (iA08 = IM.A08(this.A00)))) != null && jSONArrayA04.length() > 0) {
            debugLogEvents = A02(this.A00, jSONArrayA04, debugLogEvents, i + iA08);
        }
        JSONObject payload = null;
        if (debugLogEvents != null) {
            try {
                payload = new JSONObject();
                if (jSONObject != null) {
                    payload.put(A00(439, 6, 32), jSONObject);
                }
                payload.put(A00(387, 6, 28), debugLogEvents);
            } catch (JSONException unused) {
                return null;
            }
        }
        return payload;
    }

    private void A06(String str) {
        if (C02737u.A0I(str)) {
            C02737u.A0B(this.A00, str);
        } else {
            this.A01.A8T(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final JSONObject A4K() {
        int eventLimit = IM.A0F(this.A00);
        return eventLimit > 0 ? A04(eventLimit) : A03();
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean A8p() {
        int eventCount = IM.A0F(this.A00);
        if (eventCount < 1) {
            return false;
        }
        int iA6h = this.A01.A6h();
        int eventLimit = C02737u.A00(this.A00);
        return iA6h + eventLimit > eventCount;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAA() {
        int iA42 = this.A01.A42(IM.A0G(this.A00));
        if (iA42 > 0) {
            this.A00.A07().A9C(A00(379, 8, 100), C02717s.A10, new C02727t(A00(28, 44, 73) + iA42));
        }
        C0895Xb c0895Xb = this.A00;
        String[] strArr = A03;
        String str = strArr[5];
        String str2 = strArr[6];
        int attemptsExceededEventsCount = str.length();
        int retryLimit = str2.length();
        if (attemptsExceededEventsCount == retryLimit) {
            throw new RuntimeException();
        }
        String[] strArr2 = A03;
        strArr2[5] = "bzDkK7DGlCk2AgYUikBmx";
        strArr2[6] = "oAHu9PBino36rPxONmBwiLk";
        C02737u.A0F(c0895Xb);
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void AAh(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                A06(jSONArray.getJSONObject(i).getString(A00(433, 2, 45)));
            } catch (JSONException e) {
                if (this.A00.A04().A8f()) {
                    String str = A04;
                    String[] strArr = A03;
                    String str2 = strArr[5];
                    String str3 = strArr[6];
                    int i2 = str2.length();
                    int length2 = str3.length();
                    if (i2 == length2) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A03;
                    strArr2[1] = "UiT9WvgcUGvh4UJIWCcVV8uUv9KhPAuj";
                    strArr2[2] = "iCLGRVxWINjUDSHIa5c9b6YKh720uR79";
                    Log.e(str, A00(108, 62, 122), e);
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final boolean AAj(JSONArray jSONArray) throws JSONException {
        String strA00 = A00(27, 1, 40);
        boolean z = true;
        boolean zA0P = IM.A0P(this.A00);
        for (int errorCode = 0; errorCode < jSONArray.length(); errorCode++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(errorCode);
                String eventId = jSONObject.getString(A00(433, 2, 45));
                if (A00(393, 26, 8).equals(eventId)) {
                    IK.A0P(this.A00).A2L(jSONObject.getString(A00(ErrorMessages.ERROR_NXT_INVALID_GENERATE_COLOR, 14, 47)));
                    this.A00.A03().A9i();
                } else {
                    int i = jSONObject.getInt(A00(375, 4, 91));
                    if (i == 1) {
                        if (this.A00.A04().A8f()) {
                            String str = A00(170, 25, 122) + eventId + A00(13, 14, 116);
                            String strA6k = this.A01.A6k(eventId);
                            if (strA6k != null) {
                                String str2 = A00(72, 36, 101) + strA6k;
                            }
                        }
                        if (!this.A01.A4m(eventId) && zA0P) {
                            C02737u.A0D(eventId);
                        }
                    } else {
                        String strA002 = A00(0, 13, 93);
                        if (i >= 1000 && i < 2000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(236, 37, 17) + i + strA002 + eventId + strA00);
                            }
                            A06(eventId);
                            z = false;
                        } else if (i >= 2000 && i < 3000) {
                            if (this.A00.A04().A8f()) {
                                Log.e(A04, A00(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 41, 9) + i + strA002 + eventId + strA00);
                            }
                            if (!this.A01.A4m(eventId) && zA0P) {
                                C02737u.A0D(eventId);
                            }
                        }
                    }
                }
            } catch (JSONException e) {
                if (this.A00.A04().A8f()) {
                    Log.e(A04, A00(331, 44, 82) + errorCode + strA00, e);
                }
                z = false;
            }
        }
        return z;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final void ACG() {
        this.A01.A43();
        C02737u.A07(this.A00);
    }
}
