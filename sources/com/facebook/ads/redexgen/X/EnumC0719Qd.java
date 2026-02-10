package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A03' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: com.facebook.ads.redexgen.X.Qd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class EnumC0719Qd {
    public static byte[] A00;
    public static String[] A01 = {"nA8fLeyOwVmNwvq6aIqKxCaagHA5eYr", "8Z3ODqLNUnEAqB2P3Amw9Ur1PSsugik5", "YRmdf", "zIg3Ob9eurpeZ06C2uEHUxbrUPW1iO5", "DwODnBhAs5I9lGAPLwBjllp42Gjp41Mv", "6IL6kP5nz", "IHg6IZuYXxuMxytmBHiV", "YXmTZGEBqQ8NuPQvZDB03"};
    public static final /* synthetic */ EnumC0719Qd[] A02;
    public static final EnumC0719Qd A03;
    public static final EnumC0719Qd A04;
    public static final EnumC0719Qd A05;
    public static final EnumC0719Qd A06;
    public static final EnumC0719Qd A07;
    public static final EnumC0719Qd A08;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -33, -33, Ev3Constants.Opcode.WRITE32, -26, Ev3Constants.Opcode.JR_EQ32, -101, -101, -104, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MATH, -102, -103, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ32, -73, Ev3Constants.Opcode.ARRAY, -70, 127, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, -128, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_GTEQF, -100, -102, Ev3Constants.Opcode.COM_READ, -106, Ev3Constants.Opcode.TIMER_READ_US, -99, -74, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -74, -73, -65, -74, Ev3Constants.Opcode.JR_GT8, -68, Ev3Constants.Opcode.ARRAY, -72, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GT8, -73, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -69, -73, -74, Ev3Constants.Opcode.JR_GT8, -73, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POSITION, -68, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.ARRAY};
    }

    public abstract boolean A04(JSONArray jSONArray, int i);

    public abstract boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int i);

    public abstract boolean A06(JSONObject jSONObject, String str);

    public abstract boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str);

    static {
        A03();
        final int i = 0;
        final String strA02 = A02(0, 5, 105);
        A03 = new EnumC0719Qd(strA02, i) { // from class: com.facebook.ads.redexgen.X.HB
            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A04(JSONArray jSONArray, int i2) {
                return jSONArray.optJSONArray(i2) != null;
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int i2) {
                return C0720Qe.A00(jSONArray.optJSONArray(i2), jSONArray2.optJSONArray(i2));
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optJSONArray(str) != null;
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return C0720Qe.A00(jSONObject.optJSONArray(str), jSONObject2.optJSONArray(str));
            }
        };
        final int i2 = 1;
        final String strA022 = A02(5, 7, 40);
        A04 = new EnumC0719Qd(strA022, i2) { // from class: com.facebook.ads.redexgen.X.H6
            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A04(JSONArray jSONArray, int i3) {
                return jSONArray.optBoolean(i3, true) == jSONArray.optBoolean(i3, false);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int i3) {
                return jSONArray.optBoolean(i3) == jSONArray2.optBoolean(i3);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optBoolean(str, true) == jSONObject.optBoolean(str, false);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optBoolean(str) == jSONObject2.optBoolean(str);
            }
        };
        final int i3 = 2;
        final String strA023 = A02(12, 6, 81);
        A05 = new EnumC0719Qd(strA023, i3) { // from class: com.facebook.ads.redexgen.X.H0
            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A04(JSONArray jSONArray, int i4) {
                return jSONArray.optInt(i4, 0) == jSONArray.optInt(i4, 1) && jSONArray.optDouble(i4, 0.0d) == jSONArray.optDouble(i4, 1.0d) && ((double) jSONArray.optInt(i4, 0)) != jSONArray.optDouble(i4, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int i4) {
                return jSONArray.optDouble(i4) == jSONArray2.optDouble(i4);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optInt(str, 0) == jSONObject.optInt(str, 1) && jSONObject.optDouble(str, 0.0d) == jSONObject.optDouble(str, 1.0d) && ((double) jSONObject.optInt(str, 0)) != jSONObject.optDouble(str, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optDouble(str) == jSONObject2.optDouble(str);
            }
        };
        final int i4 = 3;
        final String strA024 = A02(18, 3, 50);
        A06 = new EnumC0719Qd(strA024, i4) { // from class: com.facebook.ads.redexgen.X.Gy
            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A04(JSONArray jSONArray, int i5) {
                return jSONArray.optInt(i5, 0) == jSONArray.optInt(i5, 1) && jSONArray.optDouble(i5, 0.0d) == jSONArray.optDouble(i5, 1.0d) && ((double) jSONArray.optInt(i5, 0)) == jSONArray.optDouble(i5, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int i5) {
                return jSONArray.optInt(i5) == jSONArray2.optInt(i5);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optInt(str, 0) == jSONObject.optInt(str, 1) && jSONObject.optDouble(str, 0.0d) == jSONObject.optDouble(str, 1.0d) && ((double) jSONObject.optInt(str, 0)) == jSONObject.optDouble(str, 0.0d);
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optInt(str) == jSONObject2.optInt(str);
            }
        };
        final int i5 = 4;
        final String strA025 = A02(21, 6, 18);
        A07 = new EnumC0719Qd(strA025, i5) { // from class: com.facebook.ads.redexgen.X.Gu
            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A04(JSONArray jSONArray, int i6) {
                return jSONArray.optJSONObject(i6) != null;
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int i6) {
                return C0720Qe.A02(jSONArray.optJSONObject(i6), jSONArray2.optJSONObject(i6));
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optJSONObject(str) != null;
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return C0720Qe.A02(jSONObject.optJSONObject(str), jSONObject2.optJSONObject(str));
            }
        };
        final int i6 = 5;
        final String strA026 = A02(27, 6, 36);
        A08 = new EnumC0719Qd(strA026, i6) { // from class: com.facebook.ads.redexgen.X.Gr
            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A04(JSONArray jSONArray, int i7) {
                return jSONArray.optString(i7) != null;
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A05(JSONArray jSONArray, JSONArray jSONArray2, int i7) {
                return jSONArray.optString(i7).equals(jSONArray2.optString(i7));
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A06(JSONObject jSONObject, String str) {
                return jSONObject.optString(str) != null;
            }

            @Override // com.facebook.ads.redexgen.X.EnumC0719Qd
            public final boolean A07(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                return jSONObject.optString(str).equals(jSONObject2.optString(str));
            }
        };
        A02 = new EnumC0719Qd[]{A03, A04, A05, A06, A07, A08};
    }

    public EnumC0719Qd(String str, int i) {
    }

    public static EnumC0719Qd A00(JSONArray jSONArray, int i) {
        for (EnumC0719Qd type : values()) {
            if (A01[1].charAt(14) != '2') {
                throw new RuntimeException();
            }
            A01[4] = "PUsgFaltT51mxPXWqnHKjq6lqfkoVDea";
            if (type.A04(jSONArray, i)) {
                return type;
            }
        }
        throw new AssertionError(A02(33, 31, 68));
    }

    public static EnumC0719Qd A01(JSONObject jSONObject, String str) {
        for (EnumC0719Qd enumC0719Qd : values()) {
            boolean zA06 = enumC0719Qd.A06(jSONObject, str);
            if (A01[5].length() != 9) {
                throw new RuntimeException();
            }
            A01[6] = "GmRRmI3tzaTgoS0GQtjO0";
            if (zA06) {
                return enumC0719Qd;
            }
        }
        throw new AssertionError(A02(33, 31, 68));
    }

    public static EnumC0719Qd valueOf(String str) {
        return (EnumC0719Qd) Enum.valueOf(EnumC0719Qd.class, str);
    }

    public static EnumC0719Qd[] values() {
        return (EnumC0719Qd[]) A02.clone();
    }
}
