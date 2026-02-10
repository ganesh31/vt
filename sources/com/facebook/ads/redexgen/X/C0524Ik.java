package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Ik, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0524Ik {
    public static byte[] A00;
    public static final Map<String, String> A01;
    public static final Map<String, List<String>> A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 27);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-68, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_REMOVE, -27, -34, -34, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, -3, 0, -14, -11, -16, 5, -6, -2, -10, -16, -2, 4, -68, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -69, -65, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -67, -66, Ev3Constants.Opcode.OUTPUT_TEST, -66, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -73, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TEST, -73, -67, Ev3Constants.Opcode.COM_READ, -108, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP2, -127, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_BUTTON};
    }

    static {
        A03();
        A02 = new HashMap();
        A01 = new HashMap();
    }

    @Nullable
    public static String A01(String str) {
        return A01.get(str);
    }

    public static List<String> A02(C0896Xc c0896Xc, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int eventIndex = 0; eventIndex < jSONArray.length(); eventIndex++) {
            try {
                arrayList.add(jSONArray.getString(eventIndex));
            } catch (JSONException e) {
                c0896Xc.A07().A9C(A00(39, 17, 1), C02717s.A1C, new C02727t(e));
            }
        }
        return arrayList;
    }

    public static void A04(View view, C0522Ii c0522Ii, EnumC0521Ih enumC0521Ih) {
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0523Ij(c0522Ii, enumC0521Ih));
    }

    public static void A05(C0896Xc c0896Xc, String str, long j) {
        InterfaceC0514Ia adEventManager = c0896Xc.A09();
        C0522Ii c0522Ii = new C0522Ii(str, adEventManager);
        HashMap map = new HashMap();
        map.put(A00(24, 15, 47), LC.A06(j));
        map.put(A00(12, 12, 118), LC.A04(j));
        c0522Ii.A04(EnumC0521Ih.A0D, map);
    }

    public static void A06(C0896Xc c0896Xc, JSONObject jSONObject, long j, @Nullable String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A00(2, 4, 80));
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A00(6, 6, 85));
        if (TextUtils.isEmpty(str) && jSONArrayOptJSONArray != null) {
            A07(c0896Xc, jSONObjectOptJSONObject, A02(c0896Xc, jSONArrayOptJSONArray), j, null);
        } else {
            if (TextUtils.isEmpty(str) || !A02.containsKey(str)) {
                return;
            }
            A07(c0896Xc, jSONObjectOptJSONObject, A02.get(str), j, str);
        }
    }

    public static void A07(C0896Xc c0896Xc, JSONObject jSONObject, List<String> list, long j, @Nullable String str) {
        String strA00 = A00(0, 2, 62);
        if (jSONObject.has(strA00)) {
            String clientToken = jSONObject.optString(strA00);
            A08(clientToken, str);
            A09(clientToken, list);
            A05(c0896Xc, clientToken, j);
        }
    }

    public static void A08(@Nullable String str, @Nullable String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        A01.put(str, str2);
    }

    public static void A09(String str, List<String> events) {
        if (TextUtils.isEmpty(str) || events.isEmpty()) {
            return;
        }
        A02.put(str, events);
    }

    public static boolean A0A(String str, EnumC0521Ih enumC0521Ih) {
        return A0B(str, enumC0521Ih.A02());
    }

    public static boolean A0B(String str, String str2) {
        return A02.containsKey(str) && A02.get(str).contains(str2);
    }
}
