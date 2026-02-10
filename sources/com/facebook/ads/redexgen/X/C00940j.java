package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C00940j {
    public static byte[] A00;
    public static String[] A01 = {"4Fi3cRKjKwjo", "pfwDmZC0EgnSHGG3akphHDiSxRpjxWfc", "OwKyFlCBYoW0NHpoiuFf2exuC", "FTixXnraWBf7yQ9sseM6khJqknPB2", "87lno6sBf8EnLpq9v2WrftgOrdI4V", "hcLSbPhFObKmfxN2jEGb0Jf71EM4", "MV7VLhl", "AE1L1nhQpeYYJvXkfFkincgpQRIdvuit"};

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR, 4, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQF, 4, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, 4, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, 4, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, 10, 10, 27, 2, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 28, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_8, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_8, 43, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.RL32, 43, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, 21, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, 43, Ev3Constants.Opcode.MOVEF_8, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16};
    }

    static {
        A05();
    }

    public static EnumC00920h A00(JSONObject jSONObject) {
        return EnumC00920h.A00(jSONObject.optString(A02(52, 21, 114)));
    }

    public static InterfaceC00930i A01(C0896Xc c0896Xc, JSONObject jSONObject, String str) {
        return new C0992aN(jSONObject, c0896Xc, str);
    }

    @Nullable
    public static Collection<String> A03(C0896Xc c0896Xc, JSONObject jSONObject) {
        JSONArray jSONArray = null;
        try {
            String detectionStringJSON = jSONObject.optString(A02(35, 17, 123));
            if (!TextUtils.isEmpty(detectionStringJSON)) {
                JSONArray detectionStringsArray = new JSONArray(detectionStringJSON);
                jSONArray = detectionStringsArray;
            }
        } catch (JSONException e) {
            c0896Xc.A07().A9C(A02(73, 7, 42), C02717s.A2B, new C02727t(e));
        }
        return A04(jSONArray);
    }

    @Nullable
    public static Collection<String> A04(@Nullable JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            hashSet.add(jSONArray.optString(i));
        }
        return hashSet;
    }

    public static boolean A06(C0896Xc c0896Xc, InterfaceC00930i interfaceC00930i, InterfaceC0514Ia interfaceC0514Ia) {
        EnumC00920h enumC00920hA6w = interfaceC00930i.A6w();
        if (enumC00920hA6w != null) {
            EnumC00920h invalidationBehavior = EnumC00920h.A03;
            if (enumC00920hA6w != invalidationBehavior) {
                boolean packageInstalled = false;
                Collection<String> collectionA6U = interfaceC00930i.A6U();
                if (collectionA6U == null || collectionA6U.isEmpty()) {
                    return false;
                }
                Iterator<String> it = collectionA6U.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C0580Kt.A04(c0896Xc, it.next())) {
                        packageInstalled = true;
                        break;
                    }
                }
                EnumC00920h invalidationBehavior2 = EnumC00920h.A02;
                if (packageInstalled != (enumC00920hA6w == invalidationBehavior2)) {
                    return false;
                }
                String strA6B = interfaceC00930i.A6B();
                boolean zIsEmpty = TextUtils.isEmpty(strA6B);
                String[] strArr = A01;
                String clientToken = strArr[7];
                if (clientToken.charAt(25) != strArr[1].charAt(25)) {
                    throw new RuntimeException();
                }
                A01[2] = "Y0XUyINdugWnNFuKX72emGLWk";
                if (!zIsEmpty) {
                    interfaceC0514Ia.A9I(strA6B, null);
                    return true;
                }
                c0896Xc.A07().A9C(A02(32, 3, 83), C02717s.A0Z, new C02727t(A02(0, 32, 28)));
                return true;
            }
        }
        return false;
    }
}
