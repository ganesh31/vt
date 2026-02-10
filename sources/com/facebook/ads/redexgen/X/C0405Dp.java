package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Dp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0405Dp implements X6 {
    public static byte[] A03;
    public static String[] A04 = {"zSqnO64p11LQVC3SPrHTwk7q", "RQQcRArwNRw7pCFobI7zm4AECBhyO", "uX7W3VjoXSZ8mIic8tH9fb17VHeYN2EI", "VdQ4q", "h", "roUcO9bhLUMzgbi0", "6tdL5l5B64y16QievzXwm2hdxMIwTdT2", "M1EyYsdVjnJYnVOvo"};
    public boolean A00 = true;
    public final C0895Xb A01;
    public final C7W A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        String[] strArr = A04;
        if (strArr[7].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[0] = "GUa5RhIL61d4FW3HWW0RBx9i";
        strArr2[1] = "4nKtohmUbY7tHai9z2t8ojCMJbrZv";
        A03 = new byte[]{Ev3Constants.Opcode.MOVEF_32, 28, 19, Ev3Constants.Opcode.CP_GTEQ32, 9, Ev3Constants.Opcode.SELECT16, 25, 24, 17, 24, 9, 24, Ev3Constants.Opcode.SELECT16, 28, 9, 9, 24, 16, 13, 9, 14, Ev3Constants.Opcode.SELECT16, 24, 5, 30, 24, 24, 25, 24, 25, Ev3Constants.Opcode.SELECT16, 24, 11, 24, 19, 9, 14, Ev3Constants.Opcode.CP_NEQF, 16, 21, 7, 24, 21, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_F, 127, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ32, 16, 29, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, 30, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.MOVE16_32, 32, 32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, 12, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT16, 20, 15, 11, 5, 14, Ev3Constants.Opcode.MOVEF_F, 9, 4, 127, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ32};
    }

    static {
        A04();
    }

    public C0405Dp(C0895Xb c0895Xb) {
        this.A01 = c0895Xb;
        this.A02 = new C7W(c0895Xb);
    }

    private JSONArray A01(Cursor cursor) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        cursor.moveToPosition(-1);
        while (cursor.moveToNext()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(54, 2, 44), cursor.getString(C0894Xa.A04.A00));
            jSONObject.put(A00(82, 8, 53), cursor.getString(C0894Xa.A09.A00));
            jSONObject.put(A00(90, 4, 94), cursor.getString(C0894Xa.A0A.A00));
            jSONObject.put(A00(78, 4, 109), LC.A02(cursor.getDouble(C0894Xa.A08.A00)));
            jSONObject.put(A00(66, 12, 6), LC.A02(cursor.getDouble(C0894Xa.A07.A00)));
            jSONObject.put(A00(56, 10, 20), cursor.getString(C0894Xa.A06.A00));
            String string = cursor.getString(C0894Xa.A03.A00);
            jSONObject.put(A00(50, 4, 78), string != null ? new JSONObject(string) : new JSONObject());
            jSONObject.put(A00(43, 7, 26), cursor.getString(C0894Xa.A02.A00));
            jSONObject.put(A00(38, 5, 36), this.A01.A03().A6z());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    private JSONArray A02(Cursor cursor) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        cursor.moveToPosition(-1);
        while (cursor.moveToNext()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(54, 2, 44), cursor.getString(2));
            jSONObject.put(A00(82, 8, 53), cursor.getString(0));
            jSONObject.put(A00(90, 4, 94), cursor.getString(4));
            jSONObject.put(A00(78, 4, 109), LC.A02(cursor.getDouble(5)));
            jSONObject.put(A00(66, 12, 6), LC.A02(cursor.getDouble(6)));
            jSONObject.put(A00(56, 10, 20), cursor.getString(7));
            String string = cursor.getString(8);
            jSONObject.put(A00(50, 4, 78), string != null ? new JSONObject(string) : new JSONObject());
            jSONObject.put(A00(43, 7, 26), cursor.getString(9));
            jSONObject.put(A00(38, 5, 36), this.A01.A03().A6z());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static JSONObject A03(Cursor cursor) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        while (cursor.moveToNext()) {
            String string = cursor.getString(XZ.A02.A00);
            String string2 = cursor.getString(XZ.A01.A00);
            String[] strArr = A04;
            if (strArr[6].charAt(14) != strArr[2].charAt(14)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[7] = "IfQdYzKY6vCyBSxPg";
            strArr2[5] = "fxZpsWnZoPKbT5Dt";
            jSONObject.put(string, string2);
        }
        return jSONObject;
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    @SuppressLint({"CatchGeneralException"})
    public final int A42(int i) {
        int iA08 = 0;
        if (i > -1) {
            try {
                iA08 = this.A02.A08(i);
            } catch (Exception e) {
                if (this.A01.A04().A8f()) {
                    Log.e(X6.A00, A00(0, 38, 40), e);
                }
            }
        }
        this.A02.A0I();
        if (this.A00) {
            this.A02.A0J();
        }
        return iA08;
    }

    @Override // com.facebook.ads.redexgen.X.C8Z
    public final void A43() {
        this.A02.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    public final boolean A4m(String str) {
        return this.A02.A0K(str);
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    @Nullable
    public final JSONArray A5h() {
        Cursor cursorA0A = null;
        try {
            cursorA0A = this.A02.A0A();
            JSONArray jSONArrayA01 = null;
            if (cursorA0A.getCount() > 0) {
                jSONArrayA01 = A01(cursorA0A);
            }
            cursorA0A.close();
            return jSONArrayA01;
        } catch (JSONException unused) {
            if (cursorA0A != null) {
                cursorA0A.close();
            }
            return null;
        } catch (Throwable th) {
            if (cursorA0A != null) {
                cursorA0A.close();
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    @Nullable
    public final JSONObject A5i() {
        Cursor cursorA0B = null;
        try {
            cursorA0B = this.A02.A0B();
            JSONObject jSONObjectA03 = null;
            if (cursorA0B.getCount() > 0) {
                jSONObjectA03 = A03(cursorA0B);
            }
            cursorA0B.close();
            return jSONObjectA03;
        } catch (JSONException unused) {
            String[] strArr = A04;
            if (strArr[3].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[0] = "fQ4GsEetTW4Q8M7eeZgpps0V";
            strArr2[1] = "7a4bIAh8lhheYJZGYQIYoy5madi9z";
            if (cursorA0B != null) {
                cursorA0B.close();
            }
            return null;
        } catch (Throwable th) {
            if (cursorA0B != null) {
                cursorA0B.close();
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    public final int A6h() {
        Cursor cursorA09 = null;
        try {
            cursorA09 = this.A02.A09();
            int i = cursorA09.moveToFirst() ? cursorA09.getInt(0) : 0;
            cursorA09.close();
            return i;
        } catch (Throwable th) {
            if (cursorA09 != null) {
                cursorA09.close();
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    @Nullable
    public final String A6k(String str) {
        String string = null;
        Cursor cursorA0D = this.A02.A0D(str);
        if (cursorA0D != null) {
            if (cursorA0D.moveToNext() && cursorA0D.getCount() > 0) {
                C7U c7u = C0894Xa.A0A;
                String[] strArr = A04;
                String str2 = strArr[7];
                String eventType = strArr[5];
                if (str2.length() == eventType.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A04;
                strArr2[3] = "VgiME";
                strArr2[4] = "4";
                String eventType2 = c7u.A01;
                string = cursorA0D.getString(cursorA0D.getColumnIndex(eventType2));
            }
            cursorA0D.close();
        }
        return string;
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    public final Pair<JSONObject, JSONArray> A7r(int i) {
        Cursor cursorA0C = null;
        try {
            try {
                cursorA0C = this.A02.A0C(i);
                JSONArray events = null;
                JSONObject tokens = null;
                if (cursorA0C.getCount() > 0) {
                    tokens = A03(cursorA0C);
                    events = A02(cursorA0C);
                }
                Pair<JSONObject, JSONArray> pair = new Pair<>(tokens, events);
                cursorA0C.close();
                return pair;
            } catch (JSONException unused) {
                Pair<JSONObject, JSONArray> pair2 = new Pair<>(null, null);
                if (cursorA0C != null) {
                    cursorA0C.close();
                }
                return pair2;
            }
        } catch (Throwable th) {
            if (cursorA0C != null) {
                cursorA0C.close();
            }
            throw th;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8Y
    public final boolean A8T(String str) {
        return this.A02.A0L(str);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.C8Z
    public final void AG8(IX ix, C8W<String> c8w) {
        this.A02.A0G(ix.A08(), ix.A05().A00, ix.A06().toString(), ix.A04(), ix.A03(), ix.A07(), ix.A09(), c8w);
    }
}
