package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;
import gnu.kawa.functions.LispEscapeFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"HardcodedIPAddressUse"})
/* renamed from: com.facebook.ads.redexgen.X.Za, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0943Za implements Jc {
    public static byte[] A0D;
    public static String[] A0E = {"4yJhIog9RzpC9w4XHjq79o6hmz2pMXrt", "bLneqHgNlbzxjE", "P7gevZ65hMGDm5VmgpkLcWEi46YxYduR", "Pajg2XTKXpS0pN0AoGLcPnQoa2IWF6Z7", "YyJRdl3XxpBTstTmsw", "OvgbPt0JG7dlaj99kqPbJKVmb9CPKTVr", "21VbiQWRKHmC0d4xB3zoTsbqXtN2ZOxw", "Q3Y9mBD7X4l0uaedlY7FP5X0xCsXbtIX"};
    public static final Handler A0F;
    public static final C01020s A0G = null;

    @SuppressLint({"StaticFieldLeak"})
    public static final C0542Jd A0H = null;
    public static final String A0I;

    @Nullable
    public InterfaceC00970n A00;

    @Nullable
    public InterfaceC00970n A01;

    @Nullable
    public C8A A04;

    @Nullable
    public C0540Ja A05;

    @Nullable
    public AbstractC00980o A06;
    public final C01251p A07;
    public final InterfaceC0514Ia A08;
    public final C01020s A09;
    public final C0542Jd A0A;
    public final C0896Xc A0B;
    public volatile boolean A0C;
    public long A03 = -1;

    @Nullable
    public String A02 = null;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0D = new byte[]{Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INIT_BYTES, 39, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_16, 28, 25, 8, 12, 29, 10, Ev3Constants.Opcode.CP_GTEQ8, 17, 11, Ev3Constants.Opcode.CP_GTEQ8, 22, 13, 20, 20, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ8, 27, 16, 25, 17, 22, 29, 28, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.RL16, 8, 13, 28, 24, 9, 30, Ev3Constants.Opcode.CP_EQ8, 5, 31, Ev3Constants.Opcode.CP_EQ8, 2, 25, 0, 0, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, 2, 3, Ev3Constants.Opcode.CP_EQ8, 15, 4, 13, 5, 2, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_GTF, 5, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, 13, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, 13, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, 3, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_8, 26, 17, 24, 16, 23, Ev3Constants.Opcode.AND32, 9, 24, 11, 24, 20, 10, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, 14, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT16, 14, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, 39, 28, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.MOVE32_16, 31, 35, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, 39, 28, 27, 3, 20, 25, 28, 17, Ev3Constants.Opcode.CP_LTEQ16, 5, 25, 20, 22, 16, 24, 16, 27, 1, Ev3Constants.Opcode.CP_LTEQ16, 28, 27, Ev3Constants.Opcode.CP_LTEQ16, 7, 16, 6, 5, 26, 27, 6, 16, 10, 9, 7, 2, Ev3Constants.Opcode.MOVE32_16, 18, 15, 11, 3, Ev3Constants.Opcode.MOVE32_16, 11, 21, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.INIT_BYTES, 43, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, 1, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_32};
    }

    public abstract void A0L();

    public abstract void A0N(InterfaceC00970n interfaceC00970n, C8A c8a, AnonymousClass88 anonymousClass88, C01261q c01261q);

    static {
        A07();
        LN.A02();
        A0I = AbstractC0943Za.class.getSimpleName();
        A0F = new Handler(Looper.getMainLooper());
    }

    public AbstractC0943Za(C0896Xc c0896Xc, C01251p c01251p) {
        this.A0B = c0896Xc;
        this.A07 = c01251p;
        C0542Jd c0542Jd = A0H;
        if (c0542Jd != null) {
            this.A0A = c0542Jd;
        } else {
            this.A0A = new C0542Jd(this.A0B);
        }
        this.A0A.A0P(this);
        C01020s c01020s = A0G;
        if (c01020s != null) {
            this.A09 = c01020s;
        } else {
            this.A09 = new C01020s();
        }
        DynamicLoaderFactory.makeLoader(this.A0B).getInitApi().onAdLoadInvoked(this.A0B);
        this.A08 = c0896Xc.A09();
        this.A0B.A0E().A4a();
    }

    @SuppressLint({"CatchGeneralException"})
    private void A08(C0796Tc c0796Tc) throws JSONException {
        C8A placement = c0796Tc.A00();
        if (placement == null || placement.A05() == null) {
            String strA06 = A06(279, 29, 125);
            JA error = new JA(AdErrorType.NO_AD_PLACEMENT, strA06);
            this.A0B.A0E().A4c(error.A03().getErrorCode(), strA06);
            AbstractC00980o abstractC00980o = this.A06;
            if (abstractC00980o != null) {
                abstractC00980o.A0G(error);
                return;
            }
            return;
        }
        this.A04 = placement;
        this.A00 = null;
        C8A c8a = this.A04;
        JSONObject jSONObjectA09 = c8a.A09();
        String strA062 = A06(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 3, 93);
        if (jSONObjectA09 == null) {
            AnonymousClass88 anonymousClass88A04 = c8a.A04();
            if (!A0C(c8a, anonymousClass88A04)) {
                return;
            }
            if (this.A00 == null) {
                this.A0B.A07().A9C(strA062, C02717s.A0a, new C02727t(A06(81, 26, 100), anonymousClass88A04.A02()));
                AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            C01261q loadConfig = new C01261q(anonymousClass88A04.A04(), c8a.A05(), this.A07.A09, c8a.A05().A0C());
            A0N(this.A00, c8a, anonymousClass88A04, loadConfig);
            return;
        }
        ArrayList arrayList = new ArrayList();
        AnonymousClass88 anonymousClass88A042 = c8a.A04();
        do {
            if (arrayList.isEmpty()) {
                if (A0C(c8a, anonymousClass88A042)) {
                    arrayList.add(anonymousClass88A042);
                } else {
                    return;
                }
            } else if (A0B(anonymousClass88A042)) {
                arrayList.add(anonymousClass88A042);
            }
            anonymousClass88A042 = c8a.A04();
        } while (anonymousClass88A042 != null);
        if (this.A00 == null) {
            this.A0B.A07().A9C(strA062, C02717s.A0a, new C02727t(A06(56, 25, 112), ((AnonymousClass88) arrayList.get(0)).A02()));
            AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
            return;
        }
        boolean z = false;
        try {
            if (arrayList.size() > 1 && this.A00.AFX()) {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((AnonymousClass88) it.next()).A04());
                }
                jSONObject.put(A06(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 3, 55), jSONArray);
                jSONObject.put(A06(198, 12, 113), c8a.A09());
                C01261q loadConfig2 = new C01261q(jSONObject, c8a.A05(), this.A07.A09, c8a.A05().A0C());
                A0N(this.A00, c8a, anonymousClass88A042, loadConfig2);
                z = true;
            }
        } catch (Exception unused) {
            z = false;
        }
        if (!z) {
            if (arrayList.isEmpty()) {
                JA jaA01 = JA.A01(AdErrorType.NO_FILL, A06(0, 0, 73));
                this.A0B.A0E().A4c(jaA01.A03().getErrorCode(), A06(133, 22, 67));
                AbstractC00980o abstractC00980o2 = this.A06;
                if (abstractC00980o2 != null) {
                    abstractC00980o2.A0G(jaA01);
                    return;
                }
                return;
            }
            InterfaceC00970n interfaceC00970n = this.A00;
            String[] strArr = A0E;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0E;
            strArr2[0] = "F2ixlBYVHNYJB4bAHADqJrSynawwg1yM";
            strArr2[5] = "djkwyiiWLTaQwWMcVWQWfq0o8Ww2Jgo9";
            if (interfaceC00970n == null) {
                this.A0B.A07().A9C(strA062, C02717s.A0a, new C02727t(A06(22, 34, 7), ((AnonymousClass88) arrayList.get(0)).A02()));
                AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
                return;
            }
            AnonymousClass88 anonymousClass88 = (AnonymousClass88) arrayList.get(0);
            A0N(this.A00, c8a, anonymousClass88, new C01261q(anonymousClass88.A04(), c8a.A05(), this.A07.A09, c8a.A05().A0C()));
        }
    }

    private final void A09(@Nullable String str, @Nullable AdExperienceType adExperienceType) {
        this.A0B.A0E().A4d(str != null);
        this.A03 = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 17) {
            AAv(new JA(AdErrorType.API_NOT_SUPPORTED, A06(0, 0, 73)));
            return;
        }
        try {
            this.A05 = this.A07.A01(this.A0B, new JK(this.A0B, str, this.A07.A09, this.A07.A08), adExperienceType);
            if (A0E[6].charAt(21) == '6') {
                throw new RuntimeException();
            }
            String[] strArr = A0E;
            strArr[4] = "3q2wB1pMY3UXfOrLgu";
            strArr[1] = "CsXqAZILgfX2KA";
            this.A0A.A0O(this.A05);
        } catch (JB e) {
            AAv(JA.A02(e));
        }
    }

    private void A0A(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            this.A02 = jSONObject.optString(A06(230, 12, 75));
            C01040u.A01(this.A0B).A0O(jSONObject);
        }
    }

    private boolean A0B(AnonymousClass88 anonymousClass88) {
        return (anonymousClass88 == null || anonymousClass88.A04() == null) ? false : true;
    }

    private boolean A0C(C8A c8a, AnonymousClass88 anonymousClass88) {
        String strA06 = A06(0, 0, 73);
        if (anonymousClass88 == null) {
            JA jaA01 = JA.A01(AdErrorType.NO_FILL, strA06);
            this.A0B.A0E().A4c(jaA01.A03().getErrorCode(), A06(133, 22, 67));
            AbstractC00980o abstractC00980o = this.A06;
            if (abstractC00980o != null) {
                abstractC00980o.A0G(jaA01);
            }
            return false;
        }
        String strA02 = anonymousClass88.A02();
        InterfaceC00970n interfaceC00970nA00 = this.A09.A00(this.A0B, c8a.A05().A0D());
        if (interfaceC00970nA00 == null) {
            this.A0B.A07().A9C(A06(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 3, 93), C02717s.A0a, new C02727t(A06(0, 22, 2), strA02));
            AAv(JA.A00(AdErrorType.INTERNAL_ERROR));
            return false;
        }
        if (this.A07.A00() != interfaceC00970nA00.A7L()) {
            JA jaA012 = JA.A01(AdErrorType.INTERNAL_ERROR, strA06);
            this.A0B.A0E().A4c(jaA012.A03().getErrorCode(), A06(155, 19, 37));
            AbstractC00980o abstractC00980o2 = this.A06;
            if (abstractC00980o2 != null) {
                abstractC00980o2.A0G(jaA012);
            }
            return false;
        }
        this.A00 = interfaceC00970nA00;
        String[] strArr = A0E;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[0] = "MKxF4EMWgzzLH5X7HNcHVA2i4zdAiZz9";
        strArr2[5] = "4tfdEW2uI31voJBW941pIR5b1aNGKiQe";
        JSONObject jSONObjectA04 = anonymousClass88.A04();
        if (jSONObjectA04 != null) {
            String strOptString = jSONObjectA04.optString(A06(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 10, 86));
            this.A0B.A0E().AF7(strOptString);
            this.A0B.A0C(strOptString);
            C0895Xb c0895XbA00 = C7M.A00();
            if (c0895XbA00 != null) {
                c0895XbA00.A0C(strOptString);
            }
            JSONObject dataObject = jSONObjectA04.optJSONObject(A06(262, 17, 72));
            A0A(dataObject);
            if (this.A05 == null) {
                String strA062 = A06(LispEscapeFormat.ESCAPE_ALL, 20, 23);
                JA jaA013 = JA.A01(AdErrorType.UNKNOWN_ERROR, strA062);
                this.A0B.A0E().A4c(jaA013.A03().getErrorCode(), strA062);
                AbstractC00980o abstractC00980o3 = this.A06;
                if (abstractC00980o3 != null) {
                    abstractC00980o3.A0G(jaA013);
                }
                return false;
            }
            return true;
        }
        String strA063 = A06(212, 18, 38);
        JA jaA014 = JA.A01(AdErrorType.UNKNOWN_ERROR, strA063);
        this.A0B.A0E().A4c(jaA014.A03().getErrorCode(), strA063);
        AbstractC00980o abstractC00980o4 = this.A06;
        if (abstractC00980o4 != null) {
            abstractC00980o4.A0G(jaA014);
        }
        return false;
    }

    public final long A0D() {
        C8A c8a = this.A04;
        if (c8a != null) {
            return c8a.A03();
        }
        return -1L;
    }

    public final Handler A0E() {
        return A0F;
    }

    public C1B A0F() {
        return ((AbstractC0965Zw) this.A01).A0H();
    }

    @Nullable
    public final C8B A0G() {
        C8A c8a = this.A04;
        if (c8a == null) {
            return null;
        }
        return c8a.A05();
    }

    public final void A0H() {
        String strA6B;
        this.A0B.A0E().A2f(LC.A01(this.A03));
        InterfaceC00970n interfaceC00970n = this.A01;
        if (interfaceC00970n == null || (strA6B = interfaceC00970n.A6B()) == null) {
            return;
        }
        HashMap map = new HashMap();
        String strA04 = LC.A04(this.A03);
        String clientToken = A06(308, 12, 110);
        map.put(clientToken, strA04);
        new C0522Ii(strA6B, this.A08).A04(EnumC0521Ih.A08, map);
    }

    public final void A0I() {
        InterfaceC00970n interfaceC00970n = this.A01;
        String strA06 = A06(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 3, 93);
        if (interfaceC00970n == null) {
            String strA062 = A06(107, 26, 7);
            this.A0B.A07().A9C(strA06, C02717s.A0Q, new C02727t(strA062));
            AdErrorType adErrorType = AdErrorType.INTERNAL_ERROR;
            this.A0B.A0E().A4c(adErrorType.getErrorCode(), strA062);
            AbstractC00980o abstractC00980o = this.A06;
            if (abstractC00980o != null) {
                String errorMessage = adErrorType.getDefaultErrorMessage();
                abstractC00980o.A0G(JA.A01(adErrorType, errorMessage));
            }
            this.A0B.A0E().A4f();
            return;
        }
        if (this.A0C) {
            String strA063 = A06(174, 18, 71);
            this.A0B.A07().A9C(strA06, C02717s.A0M, new C02727t(strA063));
            AdErrorType adErrorType2 = AdErrorType.AD_ALREADY_STARTED;
            this.A0B.A0E().A4c(adErrorType2.getErrorCode(), strA063);
            AbstractC00980o abstractC00980o2 = this.A06;
            if (abstractC00980o2 != null) {
                String errorMessage2 = adErrorType2.getDefaultErrorMessage();
                abstractC00980o2.A0G(JA.A01(adErrorType2, errorMessage2));
            }
            this.A0B.A0E().A4e();
            return;
        }
        if (!TextUtils.isEmpty(this.A01.A6B())) {
            this.A08.A9W(this.A01.A6B());
        }
        this.A0B.A0E().A4g();
        this.A0C = true;
        A0L();
    }

    public final void A0J() {
        A0T(false);
    }

    public final void A0K() {
        if (this.A02 != null) {
            C01040u.A01(this.A0B).A0N(this.A02);
        }
    }

    public final void A0M(@Nullable InterfaceC00970n interfaceC00970n) {
        if (interfaceC00970n != null) {
            interfaceC00970n.onDestroy();
        }
    }

    public final void A0O(AbstractC00980o abstractC00980o) {
        this.A06 = abstractC00980o;
    }

    public final void A0P(C01261q c01261q) {
        this.A0B.A0E().A4Z();
        String clientToken = c01261q.A03().optString(A06(210, 2, 39));
        if (!TextUtils.isEmpty(clientToken)) {
            C0522Ii funnelLoggingHandler = new C0522Ii(clientToken, this.A08);
            funnelLoggingHandler.A04(EnumC0521Ih.A04, null);
        }
    }

    public void A0Q(@Nullable String str) {
        A09(str, null);
    }

    public final void A0R(@Nullable String str) {
        A0Q(str);
    }

    public final void A0S(@Nullable String str, @Nullable AdExperienceType adExperienceType) {
        A09(str, adExperienceType);
    }

    public void A0T(boolean z) {
        if (!z && !this.A0C) {
            return;
        }
        this.A0B.A0E().A4h();
        A0M(this.A01);
        this.A0C = false;
    }

    public final boolean A0U() {
        C8A c8a = this.A04;
        return c8a == null || c8a.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    public final synchronized void AAv(JA ja) {
        A0E().post(new C0944Zb(this, ja));
    }

    @Override // com.facebook.ads.redexgen.X.Jc
    @SuppressLint({"CatchGeneralException"})
    public final synchronized void ACh(C0796Tc c0796Tc) {
        try {
            A08(c0796Tc);
        } catch (Exception e) {
            this.A0B.A07().A9C(A06(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 3, 93), C02717s.A0T, new C02727t(e));
        }
    }
}
