package com.facebook.ads.redexgen.X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.7a, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public abstract class C7a {
    public static byte[] A01;
    public static String[] A02 = {"HVKZvR5UTjStDLOL9o4rPessbKuh0O7V", "lcBs6IulTDBXs0xMNwr7074HBb5CT680", "pp9", "08Pk9qbigTz1ItVQ0hAeiWjKqsV0Kke0", "IZPR1WSW", "qkmVdqnPN26Te8aFuQlNVKOt05q5LyYY", "adXBxD3OrJvPB32QQ8w", "pvdflY6bA4nr3ZgRZtp7kAtC3Qj6GBkc"};
    public final C7W A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{Ev3Constants.Opcode.JR_GTEQ16, -127, Ev3Constants.Opcode.JR_GTEQF, -104, Ev3Constants.Opcode.JR_GTEQF, -102, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.COM_SET, 11, -4, -7, 6, -7, Ev3Constants.Opcode.COM_SET, -108, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.UI_DRAW, -128, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.SELECTF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -128, -127, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -98, -97, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.OUTPUT_RESET, -75, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.STRINGS, -8, -22, -15, -22, -24, -7, Ev3Constants.Opcode.MEMORY_USAGE};
    }

    public abstract String A06();

    public abstract C7U[] A0A();

    static {
        A04();
    }

    public C7a(C7W c7w) {
        this.A00 = c7w;
    }

    private String A00() {
        C7U[] c7uArrA0A = A0A();
        if (c7uArrA0A.length < 1) {
            if (A02[4].length() != 8) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[0] = "NTtbWHu0RetWI6yxki67w6X3knWPKgwD";
            strArr[1] = "wg0AU135P1OwlpIQrYrtBV6UQnwqkPhP";
            return null;
        }
        String strA01 = A01(0, 0, 31);
        for (int i = 0; i < c7uArrA0A.length - 1; i++) {
            strA01 = strA01 + c7uArrA0A[i].A02() + A01(20, 2, 35);
        }
        return strA01 + c7uArrA0A[c7uArrA0A.length - 1].A02();
    }

    public static String A02(String str, C7U[] c7uArr) {
        StringBuilder sb = new StringBuilder(A01(56, 7, 106));
        for (int i = 0; i < c7uArr.length - 1; i++) {
            sb.append(c7uArr[i].A01);
            int i2 = A02[2].length();
            if (i2 != 3) {
                throw new RuntimeException();
            }
            A02[4] = "CXWyM2Ol";
            sb.append(A01(20, 2, 35));
        }
        sb.append(c7uArr[c7uArr.length - 1].A01);
        sb.append(A01(6, 6, 79));
        sb.append(str);
        return sb.toString();
    }

    public static String A03(String str, C7U[] c7uArr, C7U c7u) {
        return A02(str, c7uArr) + A01(12, 7, 121) + c7u.A01 + A01(2, 4, 32);
    }

    public final SQLiteDatabase A05() {
        return this.A00.A0E();
    }

    public final void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(A01(22, 13, 4) + A06() + A01(0, 2, 30) + A00() + A01(19, 1, 48));
    }

    public final void A08(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(A01(35, 21, 34) + A06());
    }

    public final boolean A09() {
        return A05().delete(A06(), null, null) > 0;
    }
}
