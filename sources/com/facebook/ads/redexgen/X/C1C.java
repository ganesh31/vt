package com.facebook.ads.redexgen.X;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.1C, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C1C implements Serializable {
    public static byte[] A0A = null;
    public static String[] A0B = {"R5DeYR6FKIddoQ1tNFb4QO1F3D7YHRG7", "hniB1BSXMiqlCD6U", "jhH7rQZzgqsha0FGspkq8z1DrJIjsBJk", "lw6F7y1SoSoTAEcdzLyYaN1xEC1Q2oWX", "ic1GHkKPsX6vyCRQCqNODZsBJ", "Aw8qdmnq9PbtDTR9ez9n3jUjtBry3vCr", "3as5zHbOptZ96SzIdP7nSqOic", "mvWErpvjRXL0vWcjCyiUNQO7TD5zouZh"};
    public static final long serialVersionUID = 85021702336014823L;
    public C1E A00;
    public C1F A01;
    public C1J A02;
    public C1M A03;
    public C1N A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 58);
            String[] strArr = A0B;
            if (strArr[3].charAt(22) != strArr[0].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[2] = "LXXQrjhAH5CnLq5fKQjRUnrA3R85ks8i";
            strArr2[7] = "Vzc9rcIkwZ9oA3QEo9fi0aCOPKhgVZjz";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0A = new byte[]{Ev3Constants.Opcode.MOVEF_16, 0, Ev3Constants.Opcode.CP_LTEQ8, 3, 29, 24, 24, Ev3Constants.Opcode.CP_LTEQ8, 21, 1, 0, 27, 25, 21, 0, 29, 23, 21, 24, 24, 13, Ev3Constants.Opcode.CP_LTEQ8, 27, 4, 17, 26, Ev3Constants.Opcode.CP_LTEQ8, 29, 26, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.INIT_BYTES, 7, 17, 23, 7, Ev3Constants.Opcode.XOR16, 7, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ32, 15, 24, 25, 25, 2, 3, Ev3Constants.Opcode.MOVE8_32, 4, 14, 2, 3, 23, 21, 24, 24, 43, 0, 27, 43, 21, 23, 0, 29, 27, 26, 1, 3, 22, 7, 5, 13, 16, 27, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_16, 2, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, 2, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_8, 2, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR32, 2, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, 20, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_F, 6, 11, 7, 9, 6, 26, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.AND32, 10, 39, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_8, 39, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_16, 10, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, 31, 5, Ev3Constants.Opcode.XOR16, 0, 31, 18, 19, 25, Ev3Constants.Opcode.XOR16, 23, 3, 18, 31, 25, Ev3Constants.Opcode.XOR16, 27, 3, 2, 19, 18, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, 127, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT8, 127, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT8, 127, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, 43, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_32, 6, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_32, 2, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ8, 9, 18, 21, 13, Ev3Constants.Opcode.AND16, 31, 20, 30, Ev3Constants.Opcode.AND16, 25, 27, 8, 30, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.INIT_BYTES, 7, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, 7, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_8, 28, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, 28, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ32, 127, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GT16, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, 43, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQF, 39, 32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, 13, Ev3Constants.Opcode.MOVE16_32, 39, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, 13, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQF};
    }

    static {
        A03();
    }

    public static C1C A00(JSONObject jSONObject) {
        int iOptInt;
        C1C c1c = new C1C();
        c1c.A06(new C1I().A0H(jSONObject.optString(A01(ErrorMessages.ERROR_NXT_INVALID_PROGRAM_NAME, 5, 2))).A0G(jSONObject.optString(A01(397, 8, 125))).A0B(jSONObject.optString(A01(53, 4, 45))).A0F(jSONObject.optString(A01(383, 14, 15))).A0E(jSONObject.optString(A01(262, 12, 103))).A0D(jSONObject.optString(A01(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 12, 99))).A09(jSONObject.optString(A01(37, 16, 47))).A0A(jSONObject.optString(A01(82, 8, 88))).A0C(jSONObject.optString(A01(106, 17, 9))).A0I());
        c1c.A07(new C1M(jSONObject.optString(A01(162, 12, 14)), jSONObject.optString(A01(68, 14, 78)), jSONObject.optJSONObject(A01(57, 11, 87)), jSONObject.optString(A02(jSONObject))));
        String strA01 = A01(ErrorMessages.ERROR_NXT_MESSAGE_TOO_LONG, 19, 58);
        if (jSONObject.optInt(strA01, -1) == -1) {
            if (A0B[1].length() == 16) {
                A0B[5] = "m0SNHJxvul7tSRvrfYkKg9k0pQQtrIDe";
                iOptInt = jSONObject.optInt(A01(366, 17, 32), -1);
            }
            throw new RuntimeException();
        }
        iOptInt = jSONObject.optInt(strA01, -1);
        C1E c1eA0I = new C1E().A0K(jSONObject.optString(A01(496, 9, 21))).A0H(jSONObject.optLong(A01(472, 24, 61), -1L)).A0F(iOptInt).A0E(jSONObject.optInt(A01(274, 18, 10), Integer.MAX_VALUE)).A0I(C1X.A01(jSONObject));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 5, 19));
        if (jSONObjectOptJSONObject != null) {
            C1E c1eA0D = c1eA0I.A0J(jSONObjectOptJSONObject.optString(A01(429, 3, 104))).A0D(jSONObjectOptJSONObject.optInt(A01(505, 5, 29)));
            int unskippableSeconds = A0B[1].length();
            if (unskippableSeconds == 16) {
                A0B[5] = "WsiHjZ6Ab9OhwgLQk07kFOW3FmkdrPnz";
                c1eA0D.A0C(jSONObjectOptJSONObject.optInt(A01(186, 6, 84)));
            }
            throw new RuntimeException();
        }
        c1c.A04(c1eA0I);
        c1c.A0C(jSONObject.optBoolean(A01(325, 21, 121)));
        c1c.A08(new C1N(C0577Kq.A04(jSONObject.optJSONArray(A01(147, 15, 21))), jSONObject.optLong(A01(123, 24, 103), 0L)));
        c1c.A09(jSONObject.optBoolean(A01(231, 19, 26)));
        return c1c;
    }

    public static String A02(JSONObject jSONObject) {
        String strA01 = A01(90, 16, 2);
        String strA012 = A01(0, 37, 78);
        String strOptString = jSONObject.optString(strA01, strA012);
        if (strOptString.equals(strA012)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(174, 12, 113));
            if (jSONObjectOptJSONObject != null) {
                strA012 = jSONObjectOptJSONObject.optString(strA01, strA012);
            }
            return strA012;
        }
        return strOptString;
    }

    private void A04(C1E c1e) {
        this.A00 = c1e;
    }

    private final void A05(C1F c1f) {
        this.A01 = c1f;
    }

    private final void A06(C1J c1j) {
        this.A02 = c1j;
    }

    private final void A07(C1M c1m) {
        this.A03 = c1m;
    }

    private final void A08(C1N c1n) {
        this.A04 = c1n;
    }

    private final void A09(boolean z) {
        this.A06 = z;
    }

    private final void A0A(boolean z) {
        this.A07 = z;
    }

    private final void A0B(boolean z) {
        this.A08 = z;
    }

    private final void A0C(boolean z) {
        this.A09 = z;
    }

    public final C1F A0D() {
        return this.A01;
    }

    public final C1J A0E() {
        return this.A02;
    }

    public final C1M A0F() {
        return this.A03;
    }

    public final C1N A0G() {
        return this.A04;
    }

    public final void A0H(JSONObject jSONObject) {
        A05(this.A00.A0O());
    }

    public final void A0I(JSONObject jSONObject) {
        this.A00.A0M(jSONObject.optBoolean(A01(432, 22, 58)));
        this.A00.A0L(jSONObject.optBoolean(A01(211, 20, 76), true));
        A05(this.A00.A0O());
        A0L(jSONObject.optBoolean(A01(197, 14, 111)));
        A0A(jSONObject.optBoolean(A01(292, 13, 64)));
        A0B(jSONObject.optBoolean(A01(305, 20, 98)));
    }

    public final void A0J(JSONObject jSONObject) {
        this.A00.A0L(jSONObject.optBoolean(A01(211, 20, 76), true));
        A05(this.A00.A0O());
    }

    public final void A0K(JSONObject jSONObject) {
        this.A00.A0G(jSONObject.optInt(A01(454, 18, 104)));
        this.A00.A0L(jSONObject.optBoolean(A01(211, 20, 76), true));
        this.A00.A0N(jSONObject.optBoolean(A01(346, 20, 14), false));
        A05(this.A00.A0O());
        A0A(jSONObject.optBoolean(A01(292, 13, 64)));
    }

    public final void A0L(boolean z) {
        this.A05 = z;
    }

    public final boolean A0M() {
        return this.A05;
    }

    public final boolean A0N() {
        return this.A06;
    }

    public final boolean A0O() {
        return this.A07;
    }

    public final boolean A0P() {
        return this.A09;
    }
}
