package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import kawa.Telnet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.13, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass13 {
    public static byte[] A00;
    public static String[] A01 = {"qHmRz", "buvn2cesYrN8zmkoMAJdpkbnyQRY3iAF", "x7vS8I9TWcDRkC3QyQGWlMzhObF4g2wW", "AIjy2jeTbkREqnWnmOA9dVfWABJZ", "IfUpOWHYsX9n2UOxpamTmBNI3XVXxi7a", "s9Ktc", "3piv7SWQV7vtTtwTZRFeo4G9v1NaSSob", "iW7v8IxehIW1LC67DBoujqNPrB3dw9pM"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 61 out of bounds for length 61
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static AnonymousClass11 A01(C0896Xc c0896Xc, JSONObject jSONObject, String str, boolean z, int i, int i2) {
        ArrayList arrayList;
        if (jSONObject == null) {
            return new AnonymousClass11();
        }
        KZ.A02(c0896Xc, A02(0, 23, 77));
        String strOptString = jSONObject.optString(A02(371, 10, 84));
        int iOptInt = jSONObject.optInt(A02(116, 12, 73), 0);
        String strOptString2 = jSONObject.optString(A02(Telnet.DO, 13, 84));
        String strA02 = C0577Kq.A02(jSONObject, A02(266, 12, 117));
        Uri uriA00 = TextUtils.isEmpty(strA02) ? null : KT.A00(strA02);
        String strA022 = C0577Kq.A02(jSONObject, A02(128, 4, 27));
        String strA01 = L5.A01(strA022);
        String strA023 = C0577Kq.A02(jSONObject, A02(101, 15, 115));
        String strA024 = C0577Kq.A02(jSONObject, A02(485, 5, 93));
        String strA025 = C0577Kq.A02(jSONObject, A02(477, 8, 5));
        String strA026 = C0577Kq.A02(jSONObject, A02(278, 8, 19));
        String strA027 = C0577Kq.A02(jSONObject, A02(431, 14, 38));
        String strA028 = C0577Kq.A02(jSONObject, A02(295, 16, 116));
        String strA029 = C0577Kq.A02(jSONObject, A02(445, 21, 93));
        String strA0210 = C0577Kq.A02(jSONObject, A02(87, 14, 42));
        String strA0211 = C0577Kq.A02(jSONObject, A02(351, 20, 77));
        String strA0212 = C0577Kq.A02(jSONObject, A02(335, 16, 70));
        String strA0213 = C0577Kq.A02(jSONObject, A02(TypedValues.AttributesType.TYPE_PIVOT_TARGET, 17, 98));
        String strA0214 = C0577Kq.A02(jSONObject, A02(132, 14, 22));
        C0437Ev c0437EvA02 = C0437Ev.A02(jSONObject, c0896Xc);
        C0538Iy c0538IyA00 = C0538Iy.A00(jSONObject.optJSONObject(A02(286, 4, 64)));
        C0538Iy c0538IyA002 = C0538Iy.A00(jSONObject.optJSONObject(A02(290, 5, 93)));
        C0539Iz c0539IzA00 = C0539Iz.A00(jSONObject.optJSONObject(A02(466, 11, 125)));
        String strA0215 = C0577Kq.A02(jSONObject, A02(490, 15, 84));
        boolean zOptBoolean = jSONObject.optBoolean(A02(238, 15, 6));
        boolean zOptBoolean2 = jSONObject.optBoolean(A02(219, 19, 21));
        int iOptInt2 = jSONObject.optInt(A02(ErrorMessages.ERROR_NXT_INVALID_FILE_NAME, 25, 21), 4);
        int iOptInt3 = jSONObject.optInt(A02(381, 25, 112), 0);
        int iOptInt4 = jSONObject.optInt(A02(569, 31, 30), 0);
        int iOptInt5 = jSONObject.optInt(A02(600, 26, 108), 1000);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(53, 15, 6));
        C0538Iy c0538IyA003 = jSONObjectOptJSONObject != null ? C0538Iy.A00(jSONObjectOptJSONObject) : null;
        String strA0216 = C0577Kq.A02(jSONObject, A02(68, 19, 17));
        EnumC00920h enumC00920hA00 = C00940j.A00(jSONObject);
        Collection<String> collectionA03 = C00940j.A03(c0896Xc, jSONObject);
        String strA0217 = C0577Kq.A02(jSONObject, A02(560, 9, 56));
        long jOptLong = jSONObject.optLong(A02(536, 24, 95), -1L);
        String strA0218 = C0577Kq.A02(jSONObject, A02(527, 9, 77));
        String strA0219 = A02(505, 22, 61);
        J3 j3 = !jSONObject.has(strA0219) ? J3.A03 : jSONObject.optBoolean(strA0219) ? J3.A05 : J3.A04;
        boolean zOptBoolean3 = jSONObject.optBoolean(A02(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK, 29, 72));
        int iOptInt6 = jSONObject.optInt(A02(154, 36, 110), 100);
        ArrayList arrayList2 = null;
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A02(146, 8, 0));
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                arrayList = null;
            } else {
                int length = jSONArrayOptJSONArray.length();
                arrayList = new ArrayList(length);
                for (int i3 = 0; i3 < length; i3++) {
                    try {
                        arrayList.add(A01(c0896Xc, jSONArrayOptJSONArray.getJSONObject(i3), str, true, i3, length));
                    } catch (JSONException e) {
                        e = e;
                        if (A01[6].charAt(19) != 'e') {
                            throw new RuntimeException();
                        }
                        String[] strArr = A01;
                        strArr[0] = "nA4Cb";
                        strArr[5] = "npWbY";
                        arrayList2 = arrayList;
                        c0896Xc.A07().A9C(A02(311, 7, 91), C02717s.A29, new C02727t(e));
                        Log.e(C0976a7.A0C, A02(23, 30, 50), e);
                        return new AnonymousClass11(strA0216, strA01, strA022, strA023, strA024, strA025, strA026, strA027, strA028, strA029, strA0210, strA0211, strA0212, strA0213, strA0214, c0538IyA003, c0437EvA02, c0538IyA00, c0538IyA002, c0539IzA00, strA0217, strA0218, jOptLong, j3, z, i, i2, arrayList2, str, strOptString, iOptInt, strOptString2, uriA00, strA0215, zOptBoolean, zOptBoolean2, iOptInt3, iOptInt2, iOptInt4, iOptInt5, enumC00920hA00, collectionA03, iOptInt6, zOptBoolean3);
                    }
                }
            }
            arrayList2 = arrayList;
        } catch (JSONException e2) {
            e = e2;
        }
        return new AnonymousClass11(strA0216, strA01, strA022, strA023, strA024, strA025, strA026, strA027, strA028, strA029, strA0210, strA0211, strA0212, strA0213, strA0214, c0538IyA003, c0437EvA02, c0538IyA00, c0538IyA002, c0539IzA00, strA0217, strA0218, jOptLong, j3, z, i, i2, arrayList2, str, strOptString, iOptInt, strOptString2, uriA00, strA0215, zOptBoolean, zOptBoolean2, iOptInt3, iOptInt2, iOptInt4, iOptInt5, enumC00920hA00, collectionA03, iOptInt6, zOptBoolean3);
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 112);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-2, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, 43, 32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MAILBOX_CLOSE, 11, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MAILBOX_CLOSE, 9, Ev3Constants.Opcode.RL8, 30, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, -9, 16, 3, 4, 14, 7, Ev3Constants.Opcode.ARRAY_WRITE, 22, 17, Ev3Constants.Opcode.ARRAY_WRITE, 18, 3, 20, 21, 7, Ev3Constants.Opcode.ARRAY_WRITE, 5, 3, 20, 17, 23, 21, 7, 14, Ev3Constants.Opcode.ARRAY_WRITE, 6, 3, 22, 3, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, -34, -27, -33, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_TEST, -23, Ev3Constants.Opcode.COM_TEST, -33, Ev3Constants.Opcode.MAILBOX_WRITE, -27, -28, -30, -27, -32, -28, -23, -16, -22, -28, -26, -12, -32, -19, -22, -17, -20, -32, -10, -13, -19, -5, -2, -7, 14, 12, -5, 8, 13, 6, -5, 14, 3, 9, 8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT8, 26, 39, 24, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, 32, Ev3Constants.Opcode.XOR8, 24, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR16, 30, -19, -6, -17, 4, -23, -25, -14, -14, -27, -6, -11, -27, -25, -23, -6, -17, -11, -12, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READDATA, -30, -33, -27, -29, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_GT32, 27, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, 25, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 29, Ev3Constants.Opcode.XOR32, 23, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, 29, Ev3Constants.Opcode.INIT_BYTES, 25, 26, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, 23, 29, Ev3Constants.Opcode.AND32, 25, 26, Ev3Constants.Opcode.AND8, 29, 28, -22, -13, -26, -25, -15, -22, -28, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, Ev3Constants.Opcode.MAILBOX_TEST, -28, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_OPEN, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_TEST, -20, -33, Ev3Constants.Opcode.MAILBOX_TEST, -19, Ev3Constants.Opcode.COM_TEST, -30, -27, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, 35, 39, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT16, -21, -24, -28, -25, -17, -20, -15, -24, 25, 19, 31, 30, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR32, 23, Ev3Constants.Opcode.INIT_BYTES, 21, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, 23, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, 23, Ev3Constants.Opcode.XOR32, 31, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, 28, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.INIT_BYTES, 30, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR16, 30, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, -8, -13, -26, -11, -8, -19, -12, -7, -28, -15, -12, -20, -28, -23, -22, -15, -26, -2, -28, -8, -22, -24, -12, -13, -23, 9, 5, -7, -1, -9, 2, -11, -7, 5, 4, 10, -5, 14, 10, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, -24, -22, Ev3Constants.Opcode.COM_WRITEFILE, -23, -34, -23, -31, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, 35, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_8, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, 35, 22, 17, 18, 28, 12, 14, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, 28, 29, 25, 14, Ev3Constants.Opcode.AND32, 12, 18, 27, 14, 15, 25, 18, 17, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL8, 28, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_TRUE, 30, 17, 12, 13, 23, 7, 29, 26, 20, 4, -9, -13, 5, -17, -16, -9, -6, -9, 2, 7, -19, -15, -10, -13, -15, -7, -19, -9, -4, -9, 2, -9, -17, -6, -19, -14, -13, -6, -17, 7, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_GT8};
        String[] strArr = A01;
        if (strArr[1].charAt(29) != strArr[4].charAt(29)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "aYUm7";
        strArr2[5] = "aSssW";
    }

    static {
        A03();
    }

    public static AnonymousClass11 A00(C0896Xc c0896Xc, JSONObject jSONObject, String str) {
        return A01(c0896Xc, jSONObject, str, false, -1, 0);
    }
}
