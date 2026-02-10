package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.1W, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C1W {
    public static byte[] A00;
    public static String[] A01 = {"supQtyS8W3onVuHqEhPkAVSqBybkIcHU", "ff4vqjx7fpIi29JjE6r", "RJO08Ilt3bxePyobo0aBvpyFdtgNFIs", "R3lU2DY6GPkOKTyjngiZTwzyGAILDPw1", "PTr0crZaDt8NiWq0Xd4", "se", "v6JOSQzBecuGYHkCCuEqCb8OFKq6lcaT", "KM7IQOG2bb6CTRDJ7wtiRs"};

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[3].charAt(30) != 'w') {
                break;
            }
            A01[0] = "2ucutjIi0db0Y5lwkQhEiYj5DZ";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 90);
            if (A01[5].length() == 26) {
                break;
            }
            String[] strArr = A01;
            strArr[7] = "yFgBEeCsPvrqNYYpqLUckp";
            strArr[2] = "OqUlVlD6dU1uZ6pPsuYDm2OxFFgTM2s";
            i4++;
        }
        throw new RuntimeException();
    }

    public static void A0C() {
        A00 = new byte[]{11, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, -24, 9, Ev3Constants.Opcode.RL8, 11, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL16, -24, 31, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.INIT_BYTES, 2, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND8, -33, Ev3Constants.Opcode.MOVE16_32, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR32, 39, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, -33, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, -33, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, -33, 32, Ev3Constants.Opcode.RL16, -33, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, -20, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND8, -33, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_32, 32, Ev3Constants.Opcode.MOVE8_16, 35, -2, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_8, 32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MOVE8_32, 28, Ev3Constants.Opcode.INIT_BYTES, 30, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.RL16, 32, 30, 32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, 28, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_32, 30, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.XOR16, 30, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.JR_GTEQF, -74, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.FILE, -66, Ev3Constants.Opcode.WRITE32, -72, Ev3Constants.Opcode.WRITE32, -10, 23, 12, 21, 16, 21, 14, -57, 16, 21, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, -32, -13, 5, -17, 0, -14, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -9, -4, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -23, 1, -13, -15, 1, -21, 1, 7, 31, 29, Ev3Constants.Opcode.AND8, 8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, 39, 26, 25, Ev3Constants.Opcode.WRITE16, -31, -32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READF, -28, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, -5, 4, 7, 11, -3, -9, -7, -4, 21, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.AND32, 27, 32, 39, 23, 17, Ev3Constants.Opcode.XOR16, 19, Ev3Constants.Opcode.AND32, 21, 26, 27, 32, 25, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE16_F, -33, Ev3Constants.Opcode.MAILBOX_CLOSE, -26, Ev3Constants.Opcode.MAILBOX_CLOSE, -22, -31, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEFILE, -22, Ev3Constants.Opcode.MAILBOX_CLOSE, -17, Ev3Constants.Opcode.MAILBOX_WRITE, -22, Ev3Constants.Opcode.MAILBOX_READY, 9, 7, 16, 7, 20, 11, 5, 1, 22, 7, 26, 22, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_NAN, 5, 2, 1, 0, 5, 1, 4, -9, -10};
    }

    static {
        A0C();
    }

    public static C1S A00(JSONObject jSONObject) {
        return new C1R().A06(A08(jSONObject)).A07(A07(jSONObject)).A05(A09(jSONObject)).A04(A06(jSONObject)).A08();
    }

    public static C01111b A01(JSONObject jSONObject) {
        return new C01101a().A06(A0A(jSONObject)).A07(A0B(jSONObject)).A05(A05(jSONObject)).A04(A04(jSONObject)).A08();
    }

    public static String A03(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(172, 9, 91);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(306, 9, 56), strA02);
    }

    public static String A04(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(120, 18, 1);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(181, 14, 18), strA02);
    }

    public static String A05(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(138, 13, 77);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 17, 121), strA02);
    }

    public static String A06(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(0, 8, 110);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(212, 8, 62), strA02);
    }

    public static String A07(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(71, 49, 97);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(237, 28, 121), strA02);
    }

    public static String A08(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(25, 46, 101);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(265, 14, 30), strA02);
    }

    public static String A09(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(8, 17, 110);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(220, 17, 88), strA02);
    }

    public static String A0A(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(151, 17, 52);
        return jSONObjectOptJSONObject == null ? strA02 : jSONObjectOptJSONObject.optString(A02(291, 11, 123), strA02);
    }

    public static String A0B(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A02(279, 12, 72));
        String strA02 = A02(168, 4, 90);
        if (jSONObjectOptJSONObject == null) {
            return strA02;
        }
        if (A01[5].length() == 26) {
            throw new RuntimeException();
        }
        A01[6] = "TCZjzw6sPrB30puBIiA7RO8MkqmMxMbX";
        return jSONObjectOptJSONObject.optString(A02(302, 4, 121), strA02);
    }
}
