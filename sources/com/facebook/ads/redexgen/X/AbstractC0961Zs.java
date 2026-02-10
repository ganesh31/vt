package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kawa.Telnet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0961Zs extends C1B implements Serializable {
    public static JSONObject A0D = null;
    public static byte[] A0E = null;
    public static String[] A0F = {"1gqRR9im7tmNjhPy8NnQpjCX4rd8Ielc", "ZkOx7RNEMabKvQ7fgN15WIbWDw11JZFu", "ifeh8sROmLFDdOYqa0sy0eFfj5RHH1gU", "fnDzwAhU6GMUs0cCq2fTQuWEzv5lBJki", "OVtNfYqIZ80xqW4zrHdkYxbTKYgYXHc", "chIpxbYwiAOd1RIHlv8aEwW7ihQHRwI", "GnSiEcQE", "uApEYGhuY9oy1RN675k2bDQ9FUD4oA7y"};
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public AnonymousClass18 A05;
    public C1S A06;
    public C1V A07;
    public C01111b A08;
    public String A09;
    public final List<C1C> A0B;
    public boolean A0A = false;
    public final Map<String, String> A0C = new HashMap();

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        String[] strArr = A0F;
        if (strArr[2].charAt(14) == strArr[1].charAt(14)) {
            throw new RuntimeException();
        }
        A0F[5] = "bfB1pGz3pHLReaUGKuLSmGsyYLYBAtW";
        A0E = new byte[]{Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, 22, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, 22, Ev3Constants.Opcode.AND16, 32, 39, Ev3Constants.Opcode.OR32, 22, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, 43, 39, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, 39, Ev3Constants.Opcode.INIT_BYTES, 27, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_32, 43, Ev3Constants.Opcode.MOVE16_32, 0, 2, 0, 11, 6, Ev3Constants.Opcode.MOVEF_8, 2, 16, 16, 6, 23, 16, Ev3Constants.Opcode.OR32, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, 9, 2, 11, 3, 4, Ev3Constants.Opcode.MOVE16_16, 11, 14, 25, Ev3Constants.Opcode.MOVE16_16, 12, 24, 15, 27, 31, 15, 4, 9, 19, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT8, 43, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ32, 43, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ32, 43, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT16, 43, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, 35, Ev3Constants.Opcode.MOVE16_8, 43, 24, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_F, 24, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR16, 35, 24, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, 10, 13, 23, 6, 17, 16, 23, 10, 23, 10, 2, 15, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, 32, Ev3Constants.Opcode.MOVE16_F, 39, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL8};
    }

    static {
        A08();
    }

    public AbstractC0961Zs(List<C1C> list) {
        this.A0B = list;
    }

    private HashMap<String, String> A06(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A05(175, 18, 123));
        HashMap<String, String> map = new HashMap<>();
        if (jSONObjectOptJSONObject == null) {
            return map;
        }
        Iterator<String> nameItr = jSONObjectOptJSONObject.keys();
        while (nameItr.hasNext()) {
            try {
                String next = nameItr.next();
                map.put(next, jSONObjectOptJSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        return map;
    }

    public static List<C1C> A07(JSONObject jSONObject, C0896Xc c0896Xc, C1O c1o) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A05(101, 8, 125));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            return C1K.A01(jSONArrayOptJSONArray, jSONObject, c0896Xc, c1o);
        }
        List<AdInfo> adInfoList = new ArrayList<>();
        C1C c1cA00 = C1C.A00(jSONObject);
        c1o.A3C(c1cA00, jSONObject);
        adInfoList.add(c1cA00);
        return adInfoList;
    }

    private void A09(int i) {
        this.A00 = i;
    }

    private final void A0A(int i) {
        this.A04 = i;
    }

    private void A0B(AnonymousClass18 anonymousClass18) {
        this.A05 = anonymousClass18;
    }

    private void A0C(C1S c1s) {
        this.A06 = c1s;
    }

    private final void A0D(C1V c1v) {
        this.A07 = c1v;
    }

    private void A0E(C01111b c01111b) {
        this.A08 = c01111b;
    }

    private void A0F(String str) {
        this.A09 = str;
    }

    public final int A0b() {
        return this.A00;
    }

    public final int A0c() {
        return this.A01;
    }

    public final int A0d() {
        return this.A02;
    }

    public final int A0e() {
        return this.A03;
    }

    public final int A0f() {
        return this.A04;
    }

    public final AnonymousClass18 A0g() {
        return this.A05;
    }

    public final C1C A0h() {
        return this.A0B.get(0);
    }

    @Nullable
    public final C1C A0i(int i) {
        if (i < 0 || i >= this.A0B.size()) {
            return null;
        }
        return this.A0B.get(i);
    }

    public final C1S A0j() {
        return this.A06;
    }

    public final C1V A0k() {
        return this.A07;
    }

    public final C01111b A0l() {
        return this.A08;
    }

    public final String A0m() {
        return this.A09;
    }

    @Nullable
    public final String A0n(String str) {
        return this.A0C.get(str);
    }

    public final List<C1C> A0o() {
        return Collections.unmodifiableList(this.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0p(com.facebook.ads.redexgen.X.InterfaceC0596Lj r9) {
        /*
            r8 = this;
            java.lang.String r4 = r8.A0K()
            int r1 = r4.hashCode()
            r0 = -1364000502(0xffffffffaeb3010a, float:-8.140162E-11)
            r3 = 1
            if (r1 == r0) goto L62
            r0 = 604727084(0x240b672c, float:3.022821E-17)
            if (r1 == r0) goto L30
        L13:
            r0 = -1
        L14:
            if (r0 == 0) goto L19
            if (r0 == r3) goto L26
        L18:
            return
        L19:
            r2 = 128(0x80, float:1.8E-43)
            r1 = 45
            r0 = 57
            java.lang.String r0 = A05(r2, r1, r0)
            r9.A3t(r0)
        L26:
            com.facebook.ads.redexgen.X.PN r0 = com.facebook.ads.redexgen.X.PN.A08
            java.lang.String r0 = r0.A02()
            r9.A3t(r0)
            goto L18
        L30:
            r7 = 197(0xc5, float:2.76E-43)
            r6 = 12
            r5 = 95
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.AbstractC0961Zs.A0F
            r0 = 2
            r1 = r2[r0]
            r0 = 1
            r2 = r2[r0]
            r0 = 14
            char r1 = r1.charAt(r0)
            char r0 = r2.charAt(r0)
            if (r1 == r0) goto L74
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.AbstractC0961Zs.A0F
            java.lang.String r1 = "ynfghRupyY8lJ5WDqUPqAC0JO3E4ojqs"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "OEwRxUcpVPGJQFz3LRrAkRkf0LWdVsmf"
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = A05(r7, r6, r5)
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L13
            r0 = 0
            goto L14
        L62:
            r2 = 232(0xe8, float:3.25E-43)
            r1 = 14
            r0 = 25
            java.lang.String r0 = A05(r2, r1, r0)
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L13
            r0 = 1
            goto L14
        L74:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.AbstractC0961Zs.A0p(com.facebook.ads.redexgen.X.Lj):void");
    }

    public final void A0q(JSONObject jSONObject) {
        String strA05;
        JSONObject layoutObject;
        A0D = jSONObject.optJSONObject(A05(89, 12, 95));
        C1U c1uA06 = new C1U().A06(jSONObject.optString(A05(246, 5, 32)));
        String strA052 = A05(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, 4, 8);
        if (jSONObject.optJSONObject(strA052) != null) {
            strA05 = jSONObject.optJSONObject(strA052).optString(A05(Telnet.WILL, 3, 124));
        } else {
            strA05 = A05(0, 0, 70);
        }
        A0D(c1uA06.A05(strA05).A04(jSONObject.optString(A05(0, 19, 117))).A07(C1W.A03(jSONObject)).A08());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A05(218, 6, 14));
        if (jSONObjectOptJSONObject != null) {
            String strA053 = A05(224, 8, 30);
            if (A0F[5].length() != 31) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[2] = "L9OC0yGJthGch16tOTqUcqcE9MnsMaz6";
            strArr[1] = "n6CgIEssquLp46jPM2UWfBhL1rINMjIc";
            layoutObject = jSONObjectOptJSONObject.optJSONObject(strA053);
        } else {
            layoutObject = null;
        }
        A0B(new AnonymousClass18(C1L.A01(layoutObject), C1L.A01(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(A05(209, 9, 120)) : null)));
        A0E(C1W.A01(jSONObject));
        A0C(C1W.A00(jSONObject));
        A09(jSONObject.optInt(A05(19, 12, 43), 0));
        A0A(jSONObject.optInt(A05(109, 19, 86), -1));
        this.A0C.putAll(A06(jSONObject));
        this.A03 = jSONObject.optInt(A05(55, 18, 4), 0);
        this.A01 = jSONObject.optInt(A05(73, 16, 120), 1);
        this.A02 = jSONObject.optInt(A05(31, 24, 12), this.A03);
        A0F(jSONObject.optString(A05(173, 2, 14)));
        A0U(jSONObject);
    }

    public final void A0r(boolean z) {
        this.A0A = z;
    }

    public final boolean A0s() {
        return this.A0A;
    }
}
