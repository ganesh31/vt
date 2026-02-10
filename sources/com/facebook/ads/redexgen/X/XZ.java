package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: assets/audience_network.dex */
public final class XZ extends C7a {
    public static byte[] A00;
    public static final C7U A01;
    public static final C7U A02;
    public static final C7U[] A03;
    public static final String A04;
    public static final String A05;
    public static final String A06;
    public static final String A07;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{19, 14, 19, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_GT8, 28, 7, 3, 13, 6, 27, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVEF_F, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_GT8, 13, 30, 13, 6, 28, 27, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVEF_F, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.CP_GT8, 28, 7, 3, 13, 6, 27, Ev3Constants.Opcode.CP_LT32, 8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, 35, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, 35, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR8, 35, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.NOTE_TO_FREQ, 22, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_F, 127, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE8_32, 2, 25, 29, 19, 24, 25, 2, 6, 8, 3, Ev3Constants.Opcode.MOVE8_32, 4, 9, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF};
    }

    static {
        A04();
        A02 = new C7U(0, A00(170, 8, 73), A00(143, 16, 58));
        A01 = new C7U(1, A00(165, 5, 82), A00(139, 4, 44));
        A03 = new C7U[]{A02, A01};
        A07 = XZ.class.getSimpleName();
        C7U[] c7uArr = A03;
        String strA00 = A00(178, 6, 0);
        A05 = C7a.A02(strA00, c7uArr);
        A06 = C7a.A03(strA00, A03, A01);
        A04 = A00(5, 71, 76) + A02.A01 + A00(0, 3, 23) + A00(159, 6, 101) + A00(4, 1, 53) + C0894Xa.A09.A01 + A00(3, 1, 86);
    }

    public XZ(C7W c7w) {
        super(c7w);
    }

    @Override // com.facebook.ads.redexgen.X.C7a
    public final String A06() {
        return A00(178, 6, 0);
    }

    @Override // com.facebook.ads.redexgen.X.C7a
    public final C7U[] A0A() {
        return A03;
    }

    public final Cursor A0B() {
        return A05().rawQuery(A05, null);
    }

    public final String A0C(String str) throws SQLiteException, IllegalArgumentException {
        if (!TextUtils.isEmpty(str)) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = A05().rawQuery(A06, new String[]{str});
                String string = cursorRawQuery.moveToNext() ? cursorRawQuery.getString(A02.A00) : null;
                if (!TextUtils.isEmpty(string)) {
                    cursorRawQuery.close();
                    return string;
                }
                String string2 = UUID.randomUUID().toString();
                ContentValues contentValues = new ContentValues(2);
                contentValues.put(A02.A01, string2);
                contentValues.put(A01.A01, str);
                A05().insertOrThrow(A00(178, 6, 0), null, contentValues);
                cursorRawQuery.close();
                return string2;
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        throw new IllegalArgumentException(A00(125, 14, 123));
    }

    public final void A0D(C0895Xb c0895Xb) throws SQLException {
        try {
            A05().execSQL(A04);
        } catch (SQLException e) {
            if (c0895Xb.A04().A8f()) {
                Log.e(A07, A00(76, 49, 105), e);
            }
        }
    }
}
