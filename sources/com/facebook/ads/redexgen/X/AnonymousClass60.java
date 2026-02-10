package com.facebook.ads.redexgen.X;

import android.content.ContentResolver;
import android.database.Cursor;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.60, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass60 {
    public static byte[] A00;
    public static String[] A01 = {"BBXCQ1c8lWMx5iTCFSjBAsNmZ8", "uWpSMDe8Dl1QwAjraNXmi3HjN39WCwvV", "Nl77HN8SOPKSqciG8lmOC8DFY50qabgT", "qKAuPB5zte0w", "tHnAlNrx5zeOSNOAYBdYTMmeA", "muO01a58leOoeMmtxXp9cvgd3", "skgH0VF5dzwRL9wPv5", "Mbe4svBdXamA1BIwkYK5rcxDOVieSFVl"};

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[2].charAt(14) != 'i') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "5u7aTW8yax3G";
            strArr[6] = "UvSwr6xgQWJsIweShl";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 109);
            i4++;
        }
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND8, 32, Ev3Constants.Opcode.JR_LT16, 32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_LT16, 10, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, 2, Ev3Constants.Opcode.INIT_BYTES, 27, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND16, 32, Ev3Constants.Opcode.AND8, 32, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, 32, 39, Ev3Constants.Opcode.RL32};
    }

    static {
        A02();
    }

    public static C02365z A00(ContentResolver contentResolver) {
        String strA01 = A01(72, 14, 36);
        String strA012 = A01(3, 9, WorkQueueKt.MASK);
        String strA013 = A01(0, 3, 122);
        Cursor cursor = null;
        try {
            Cursor cursorQuery = contentResolver.query(KT.A00(A01(12, 60, 38)), new String[]{strA013, strA012, strA01}, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                C02365z c02365z = new C02365z(null, null, false);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return c02365z;
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndex(strA013));
            String attributionId = cursorQuery.getString(cursorQuery.getColumnIndex(strA012));
            C02365z c02365z2 = new C02365z(string, attributionId, Boolean.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex(strA01))).booleanValue());
            cursorQuery.close();
            return c02365z2;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }
}
