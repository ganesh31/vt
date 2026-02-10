package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public final class OX {
    public static byte[] A08;
    public WeakReference<OM> A00;
    public WeakReference<S0> A01 = new WeakReference<>(null);
    public boolean A02 = false;
    public final C0896Xc A03;
    public final O9 A04;
    public final String A05;
    public final String A06;
    public final WeakReference<InterfaceC0514Ia> A07;

    static {
        A09();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A08 = new byte[]{Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, 10, 11, 12, 7, 27, 18, 26, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_32, -29, -14, -21, -21, -30, -23, Ev3Constants.Opcode.MAILBOX_READY, -32, -20, -31, -30, 12, 27, 20, 20, 11, 18, 5, 19, 11, 25, 25, 7, 13, 11, Ev3Constants.Opcode.MAILBOX_TEST, -22, -29, -29, Ev3Constants.Opcode.MAILBOX_READ, -31, Ev3Constants.Opcode.COM_SET, -23, -18, -27, Ev3Constants.Opcode.MAILBOX_READ, -23, -29, -9, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.XOR32, 8, Ev3Constants.Opcode.MOVEF_F, 27, Ev3Constants.Opcode.MOVE32_16, 43, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, 39, 6, 32, Ev3Constants.Opcode.MOVE16_8, -10, -31, -20, -11, -27};
    }

    public OX(C0896Xc c0896Xc, OM om, InterfaceC0514Ia interfaceC0514Ia, O9 o9, String str, String str2) {
        this.A03 = c0896Xc;
        this.A00 = new WeakReference<>(om);
        this.A07 = new WeakReference<>(interfaceC0514Ia);
        this.A04 = o9;
        this.A05 = str;
        this.A06 = str2;
    }

    public static Map<String, String> A03(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.optString(next));
        }
        return map;
    }

    private void A04() {
        S0 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.close();
    }

    private void A05() {
        S0 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.A8E();
    }

    private void A06() {
        S0 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.A8w();
    }

    private void A07() {
        this.A03.A0E().A4x();
        this.A02 = true;
        S0 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        uxListener.AFS();
        if (IK.A1Q(this.A03)) {
            this.A03.A0A().AAg();
        }
    }

    private void A08() {
        S0 uxActionsJavascriptListener = this.A01.get();
        if (uxActionsJavascriptListener == null) {
            return;
        }
        uxActionsJavascriptListener.AB4();
    }

    private void A0A(OM om, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        SharedPreferences sharedPreferencesA00 = C0550Jm.A00(this.A03);
        String strA01 = A01(0, 0, 21);
        String storageValue = jSONObject.optString(A01(57, 5, 81), strA01);
        String opId = A01(54, 3, 10);
        String key = jSONObject.optString(opId, A01(7, 7, 50));
        String string = sharedPreferencesA00.getString(A01(14, 4, 103) + key, strA01);
        if (string != null) {
            strA01 = string;
        }
        om.A0g(storageValue, strA01);
    }

    private void A0B(OM om, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String strA01 = A01(0, 0, 21);
        String strOptString = jSONObject.optString(A01(98, 5, 12), strA01);
        String strOptString2 = jSONObject.optString(A01(57, 5, 81), strA01);
        String strOptString3 = jSONObject.optString(A01(54, 3, 10), A01(7, 7, 50));
        C0550Jm.A00(this.A03).edit().putString(A01(14, 4, 103) + strOptString3, strOptString).apply();
        om.A0f(strOptString2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(OV ov, String str) throws JSONException {
        switch (ov) {
            case A0A:
                A0I(new JSONObject(str));
                break;
            case A0E:
                A06();
                break;
            case A03:
                A04();
                break;
            case A0D:
                A07();
                break;
            case A09:
                A0K(new JSONObject(str));
                break;
            case A0H:
                A0L(new JSONObject(str));
                break;
            case A04:
                if (BuildConfigApi.isDebug()) {
                }
                break;
            case A0M:
                A05();
            case A07:
                this.A03.A0E().A59(str);
                break;
            case A0C:
            case A0N:
            case A0K:
            case A0J:
            case A0G:
                A0D(ov, str);
                break;
            case A0B:
                A0J(new JSONObject(str));
                break;
            case A08:
                A08();
                break;
            case A0I:
                A0M(new JSONObject(str));
                break;
        }
        OM om = this.A00.get();
        if (om == null) {
        }
        switch (ov) {
            case A06:
                om.A0S();
                break;
            case A05:
                om.A0R();
                break;
            case A0P:
                A0B(om, str);
                break;
            case A0L:
                A0A(om, str);
                break;
            case A0F:
                om.A0i(A03(new JSONObject(str)));
                break;
        }
    }

    private void A0D(OV ov, String str) throws JSONException {
        S0 s0 = this.A01.get();
        if (s0 == null) {
        }
        switch (ov) {
            case A0C:
                s0.AB8();
                break;
            case A0N:
                s0.ACZ();
                break;
            case A0K:
                A0G(s0, str);
                break;
            case A0J:
                A0F(s0, str);
                break;
            case A0G:
                A0E(s0, str);
                break;
        }
    }

    private void A0E(S0 s0, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String STATE_KEY = A01(87, 5, 108);
        s0.ABm(jSONObject.optBoolean(STATE_KEY, false));
    }

    private void A0F(S0 s0, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String PAUSED_BY_USER_KEY = A01(62, 12, 118);
        s0.AD5(jSONObject.optBoolean(PAUSED_BY_USER_KEY, false));
    }

    private void A0G(S0 s0, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String STARTED_BY_USER_KEY = A01(74, 13, 82);
        s0.AD7(jSONObject.optBoolean(STARTED_BY_USER_KEY, false));
    }

    private void A0I(JSONObject jSONObject) {
        S0 s0 = this.A01.get();
        if (s0 == null) {
            return;
        }
        String productUrl = jSONObject.optString(A01(0, 7, 85));
        if (TextUtils.isEmpty(productUrl)) {
            s0.A89();
        } else {
            s0.A8A(productUrl);
        }
    }

    private void A0J(JSONObject jSONObject) {
        S0 uxListener = this.A01.get();
        if (uxListener == null) {
            return;
        }
        jSONObject.optString(A01(0, 7, 85));
    }

    private void A0K(JSONObject jSONObject) {
        InterfaceC0514Ia interfaceC0514Ia = this.A07.get();
        if (interfaceC0514Ia == null) {
            return;
        }
        String strOptString = jSONObject.optString(A01(43, 11, 1));
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        new C0522Ii(this.A06, interfaceC0514Ia).A05(strOptString, A03(jSONObject));
    }

    private void A0L(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(A01(18, 11, 9), -1);
        if (iOptInt == -1) {
            return;
        }
        String strOptString = jSONObject.optString(A01(29, 14, 50));
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        this.A03.A0E().A9A(iOptInt, strOptString);
    }

    private void A0M(JSONObject jSONObject) {
        String strOptString;
        S0 s0 = this.A01.get();
        if (s0 == null || (strOptString = jSONObject.optString(A01(92, 6, 71))) == null) {
            return;
        }
        s0.ADL(strOptString);
    }

    public final void A0N(S0 s0) {
        this.A01 = new WeakReference<>(s0);
    }

    public final boolean A0O() {
        return this.A02;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        LF.A00(new OT(this, str));
    }
}
