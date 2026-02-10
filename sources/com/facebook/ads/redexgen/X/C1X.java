package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.1X, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C1X implements Serializable {
    public static byte[] A0D = null;
    public static String[] A0E = {"U8UpqfD5GcCjHjfawFZje9GDKAZv", "HUavThSyJs21QkbQiVkA2MVijDNZ2nZM", "IARTRQxD0JaHLqaDLyMBN", "Hsg2CAAgFk1Vd6W6cseJD0UtB0g0pB8N", "UbckorOyb4FxR7xZ8GphAvSWlQBuZ4z3", "t3UgO82iTBj4Je3asj0XN1i1cbfA", "fleIFkN77EtPYIR4IZjCzdODP1NyIKiN", "OPDxW3mvsrdjNTdOIjiPk89aFloqol7I"};
    public static final C1Y A0F;
    public static final NB A0G;
    public static final long serialVersionUID = -5352540123250859603L;
    public String A00;
    public final int A01;
    public final int A02;
    public final C1Y A03;
    public final NB A04;
    public final String A05;
    public final String A06;
    public final String A07;

    @Nullable
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = bArrCopyOfRange[i4] ^ i3;
            if (A0E[6].charAt(18) == 'U') {
                throw new RuntimeException();
            }
            A0E[2] = "FjEz07QReKngvCKAACpwo";
            bArrCopyOfRange[i4] = (byte) (i5 ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0D = new byte[]{Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ16, 12, 127, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT16, 12, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR, 12, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQ16, 12, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_TRUE, 12, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, 12, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_NAN, 127, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LTEQ8, 127, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, 127, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_32, 12, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_F, 12, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT16, 20, 22, 29, 22, 1, 26, 16, Ev3Constants.Opcode.RL8, 7, 22, 11, 7, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND8, 20, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.INIT_BYTES, 20, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, 20, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, 39, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_LT32, 127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, 23, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, 35, 27, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, 43, 32, 2, 21, 7, 17, 2, 20, 21, 20, Ev3Constants.Opcode.INIT_BYTES, 0, 28, 17, 9, Ev3Constants.Opcode.INIT_BYTES, 4, 21, 8, 4, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQF, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, 1, 19, 20, Ev3Constants.Opcode.XOR16, 0, 31, 19, 1, Ev3Constants.Opcode.XOR16, 2, 31, 27, 19, 25, 3, 2, Ev3Constants.Opcode.XOR16, 31, 24, Ev3Constants.Opcode.XOR16, 27, 31, 26, 26, 31, 5, 19, 21, 25, 24, 18, 5};
    }

    static {
        A06();
        A0G = NB.A05;
        A0F = C1Y.A03;
    }

    public C1X(String str, String str2, int i, String str3, String str4, NB nb, int i2, boolean z, boolean z2, C1Y c1y, boolean z3, String str5) {
        if (z3) {
            this.A08 = UUID.randomUUID().toString();
            Uri uri = KT.A00(str).buildUpon().appendQueryParameter(A03(132, 11, 111), this.A08).appendQueryParameter(A03(58, 12, 69), str5).build();
            this.A07 = uri.toString();
        } else {
            this.A07 = str;
            this.A08 = null;
        }
        this.A06 = str2;
        this.A01 = i;
        this.A09 = str3;
        this.A05 = str4;
        this.A04 = nb;
        this.A02 = i2;
        this.A0B = z;
        this.A0A = z2;
        this.A03 = c1y;
        this.A0C = z3;
    }

    public static int A00(JSONObject jSONObject) {
        String strA03 = A03(246, 17, 82);
        if (jSONObject.has(strA03)) {
            return jSONObject.optInt(strA03);
        }
        return jSONObject.optInt(A03(263, 19, 102), 0);
    }

    @Nullable
    public static C1X A01(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(198, 13, 62));
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        C1Y precachingMethod = C1Y.A00(jSONObjectOptJSONObject.optString(A03(211, 17, 50), A0F.name()));
        return new C1X(jSONObjectOptJSONObject.optString(A03(282, 3, 72)), jSONObjectOptJSONObject.optString(A03(143, 19, 61)), A00(jSONObject), A05(jSONObjectOptJSONObject), A04(jSONObjectOptJSONObject), A02(jSONObjectOptJSONObject), jSONObjectOptJSONObject.optInt(A03(285, 32, 0), 5000), jSONObjectOptJSONObject.optBoolean(A03(103, 17, 87), true), jSONObjectOptJSONObject.optBoolean(A03(88, 15, 37)), precachingMethod, jSONObjectOptJSONObject.optBoolean(A03(162, 25, 111)), jSONObject.optString(A03(70, 2, 71)));
    }

    public static NB A02(JSONObject jSONObject) {
        int orientation = jSONObject.optInt(A03(187, 11, 74), A0G.A03());
        return NB.A00(orientation);
    }

    public static String A04(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(120, 12, 5));
        String strA03 = A03(0, 45, 90);
        return jSONObjectOptJSONObject == null ? strA03 : jSONObjectOptJSONObject.optString(A03(72, 16, 125), strA03);
    }

    public static String A05(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(120, 12, 5));
        String strA03 = A03(45, 13, 101);
        return jSONObjectOptJSONObject == null ? strA03 : jSONObjectOptJSONObject.optString(A03(228, 18, 6), strA03);
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        return this.A02;
    }

    public final C1Y A09() {
        return this.A03;
    }

    public final NB A0A() {
        return this.A04;
    }

    public final String A0B() {
        return this.A00;
    }

    public final String A0C() {
        return this.A05;
    }

    public final String A0D() {
        return this.A06;
    }

    public final String A0E() {
        return this.A07;
    }

    @Nullable
    public final String A0F() {
        return this.A08;
    }

    public final String A0G() {
        return this.A09;
    }

    public final void A0H(String str) {
        this.A00 = str;
    }

    public final boolean A0I() {
        return this.A0B;
    }

    public final boolean A0J() {
        return this.A0C;
    }
}
