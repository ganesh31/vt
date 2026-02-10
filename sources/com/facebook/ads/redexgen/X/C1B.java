package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.RewardData;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.1B, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public abstract class C1B implements Serializable {
    public static byte[] A0H = null;
    public static final long serialVersionUID = -8352540727250859603L;
    public int A01;
    public long A02;
    public RewardData A03;
    public String A04;

    @Nullable
    public String A05;

    @Nullable
    public String A06;
    public String A07;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final int A0G;
    public String A08 = A01(0, 0, 100);
    public int A00 = 200;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0H = new byte[]{Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, 127, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, 32, 39, 22, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_32, 43, 39, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, 39, 39, 35, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LT32, 43, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR16, 43, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, 2, 21, 10, Ev3Constants.Opcode.MOVE32_16, 14, 21, Ev3Constants.Opcode.MOVE32_16, 3, 8, 7, 4, 10, 3, 2, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, 15, 0, 21, 8, 23, 4, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE16_16, 35, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.AND32, 29, Ev3Constants.Opcode.MOVE16_8, 43, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT32, 32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, 9, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_16, 9, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32};
    }

    public abstract int A0C();

    public abstract int A0D();

    public static C1B A00(JSONObject jSONObject, C0896Xc c0896Xc) {
        boolean zHas = jSONObject.has(A01(8, 12, 113));
        boolean z = false;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A01(0, 8, 52));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            z = true;
        }
        C1B c1bA02 = null;
        if (zHas) {
            try {
                c1bA02 = C0959Zq.A02(jSONObject, c0896Xc);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (c1bA02 == null) {
            zHas = false;
            c1bA02 = C0436Eu.A02(jSONObject, c0896Xc);
        }
        c1bA02.A09(zHas);
        c1bA02.A08(z);
        return c1bA02;
    }

    private void A03(int i) {
        this.A01 = i;
    }

    private void A04(String str) {
        this.A04 = str;
    }

    private void A05(@Nullable String str) {
        this.A05 = str;
    }

    private void A06(String str) {
        this.A09 = str;
    }

    private void A07(JSONObject jSONObject) {
        this.A08 = jSONObject.toString();
    }

    private final void A08(boolean z) {
        this.A0E = z;
    }

    private final void A09(boolean z) {
        this.A0F = z;
    }

    public final int A0A() {
        return this.A01;
    }

    public final int A0B() {
        return this.A0G;
    }

    public final long A0E() {
        return this.A02;
    }

    @Nullable
    public final RewardData A0F() {
        return this.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String A0G() {
        /*
            r6 = this;
            java.lang.String r5 = r6.A07
            int r1 = r5.hashCode()
            r0 = -1364000502(0xffffffffaeb3010a, float:-8.140162E-11)
            r4 = 2
            r3 = 1
            if (r1 == r0) goto L4a
            r0 = -1052618729(0xffffffffc1425017, float:-12.144553)
            if (r1 == r0) goto L39
            r0 = 604727084(0x240b672c, float:3.022821E-17)
            if (r1 == r0) goto L27
        L17:
            r0 = -1
        L18:
            if (r0 == 0) goto L6a
            if (r0 == r3) goto L63
            if (r0 == r4) goto L5c
            r2 = 0
            r1 = 0
            r0 = 100
            java.lang.String r0 = A01(r2, r1, r0)
            return r0
        L27:
            r2 = 155(0x9b, float:2.17E-43)
            r1 = 12
            r0 = 15
            java.lang.String r0 = A01(r2, r1, r0)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r0 = 0
            goto L18
        L39:
            r2 = 167(0xa7, float:2.34E-43)
            r1 = 6
            r0 = 89
            java.lang.String r0 = A01(r2, r1, r0)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r0 = 2
            goto L18
        L4a:
            r2 = 183(0xb7, float:2.56E-43)
            r1 = 14
            r0 = 122(0x7a, float:1.71E-43)
            java.lang.String r0 = A01(r2, r1, r0)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L17
            r0 = 1
            goto L18
        L5c:
            com.facebook.ads.redexgen.X.PM r0 = com.facebook.ads.redexgen.X.PM.A03
            java.lang.String r0 = r0.A02()
            return r0
        L63:
            com.facebook.ads.redexgen.X.PN r0 = com.facebook.ads.redexgen.X.PN.A04
            java.lang.String r0 = r0.A02()
            return r0
        L6a:
            r2 = 20
            r1 = 37
            r0 = 112(0x70, float:1.57E-43)
            java.lang.String r0 = A01(r2, r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1B.A0G():java.lang.String");
    }

    public final String A0H() {
        return this.A04;
    }

    @Nullable
    public final String A0I() {
        return this.A05;
    }

    @Nullable
    public final String A0J() {
        return this.A06;
    }

    public final String A0K() {
        return this.A07;
    }

    public final String A0L() {
        return this.A09;
    }

    public final String A0M() {
        return this.A0A;
    }

    public final JSONObject A0N() {
        try {
            return new JSONObject(this.A08);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public final void A0O(int i) {
        this.A00 = i;
    }

    public final void A0P(long j) {
        this.A02 = j;
    }

    public final void A0Q(RewardData rewardData) {
        this.A03 = rewardData;
    }

    public final void A0R(@Nullable String str) {
        this.A06 = str;
    }

    public final void A0S(String str) {
        this.A07 = str;
    }

    public final void A0T(String str) {
        this.A0A = str;
    }

    public final void A0U(JSONObject jSONObject) {
        String strA01 = A01(0, 0, 100);
        A06(jSONObject.optString(A01(173, 10, 43), strA01));
        A05(jSONObject.optString(A01(142, 13, 10)));
        A07(jSONObject);
        A03(jSONObject.optInt(A01(197, 31, 31), 0));
        A0O(jSONObject.optInt(A01(228, 26, 110), 1000));
        A04(jSONObject.optString(A01(116, 26, 45), strA01));
        this.A0C = jSONObject.optBoolean(A01(84, 14, 94));
        this.A0D = jSONObject.optBoolean(A01(98, 18, 11));
        this.A0B = jSONObject.optBoolean(A01(57, 27, 62), true);
    }

    public final boolean A0V() {
        return this.A0C;
    }

    public final boolean A0W() {
        return this.A0D;
    }

    public final boolean A0X() {
        return this.A0B;
    }

    public final boolean A0Y() {
        return this.A0E;
    }

    public final boolean A0Z() {
        return this.A0F;
    }

    public final boolean A0a() {
        return Build.VERSION.SDK_INT >= 21 && !TextUtils.isEmpty(A0H());
    }
}
