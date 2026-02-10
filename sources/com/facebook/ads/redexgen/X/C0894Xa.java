package com.facebook.ads.redexgen.X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Xa, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0894Xa extends C7a {
    public static byte[] A00;
    public static String[] A01 = {"jrDlnlrK", "iy84zN2ZyMyHjuWhjHotEPEqpiKyPe89", "dhX4OOJDnXlCZP9pL8vYTq2cDSC1Ep0f", "V5wGJKV", "mjidYuf4", "f2fONlBHJxOBrlG7qLTpq6ivaaiBfV2e", "tNB7OhzIAdgb5rZvvS5ZVqcHEeMF5GsI", "2zYeFugNugInNaPrLN78SJaAZY8hyaCl"};
    public static final C7U A02;
    public static final C7U A03;
    public static final C7U A04;
    public static final C7U A05;
    public static final C7U A06;
    public static final C7U A07;
    public static final C7U A08;
    public static final C7U A09;
    public static final C7U A0A;
    public static final C7U[] A0B;
    public static final String A0C;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-102, -73, -102, -71, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -96, Ev3Constants.Opcode.OUTPUT_RESET, -96, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -22, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_WRITE, -28, Ev3Constants.Opcode.OUTPUT_STOP, -107, -100, -107, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ8, -106, Ev3Constants.Opcode.OUTPUT_RESET, -97, -99, Ev3Constants.Opcode.JR_NEQ8, -75, Ev3Constants.Opcode.FILENAME, -75, -66, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.OUTPUT_POLARITY, -104, -107, Ev3Constants.Opcode.OUTPUT_RESET, -107, Ev3Constants.Opcode.JR_NEQ8, -11, -25, -18, -25, -27, -10, Ev3Constants.Opcode.ARRAY_WRITE, 5, 17, 23, 16, 22, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_WRITE, -24, -12, -15, -17, Ev3Constants.Opcode.ARRAY_WRITE, 7, 24, 7, 16, 22, 21, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -110, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_EQ16, -99, -97, -106, -102, Ev3Constants.Opcode.RANDOM, -97, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.JR_EQ16, -104, -110, Ev3Constants.Opcode.OUTPUT_START, -19, -34, -15, -19, -71, -21, -34, -33, -34, -21, -34, -25, Ev3Constants.Opcode.MAILBOX_READY, -34, -20, -71, 13, 8, 4, -2, 7, 12, -71, -24, -25, -71, -18, -23, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, -19, -34, -71, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, -20, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, -71, -24, -25, -71, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, -27, -34, -19, -34, -71, -21, -34, -20, -19, -21, -30, Ev3Constants.Opcode.MAILBOX_READY, -19, -17, 2, 2, -13, -5, -2, 2, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READ, -69, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -65, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -73, -67, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -4, 13, -4, 5, 11, 10, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -75, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -73, -68, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_POSITION, -100, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_START, -104, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_START, -100, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -110, Ev3Constants.Opcode.OUTPUT_POLARITY, -100, -96, -104, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.FILENAME, -96, -101, -105, Ev3Constants.Opcode.COM_READ, -102, Ev3Constants.Opcode.BP3, -107, Ev3Constants.Opcode.KEEP_ALIVE, -32, -27, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA};
    }

    static {
        A04();
        A04 = new C7U(0, A00(159, 8, 31), A00(73, 16, 35));
        A09 = new C7U(1, A00(207, 8, 2), A00(89, 59, 111));
        String strA00 = A00(4, 7, 49);
        A05 = new C7U(2, A00(173, 8, 25), strA00);
        String strA002 = A00(69, 4, 81);
        A0A = new C7U(3, A00(215, 4, 66), strA002);
        String strA003 = A00(11, 4, 110);
        A08 = new C7U(4, A00(203, 4, 55), strA003);
        A07 = new C7U(5, A00(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY, 12, 9), strA003);
        A06 = new C7U(6, A00(181, 10, 19), strA002);
        A03 = new C7U(7, A00(155, 4, 29), strA002);
        A02 = new C7U(8, A00(148, 7, 100), strA00);
        A0B = new C7U[]{A04, A09, A05, A0A, A08, A07, A06, A03, A02};
        A0C = C7a.A02(A00(167, 6, 109), A0B);
    }

    public C0894Xa(C7W c7w) {
        super(c7w);
    }

    @Override // com.facebook.ads.redexgen.X.C7a
    public final String A06() {
        return A00(167, 6, 109);
    }

    @Override // com.facebook.ads.redexgen.X.C7a
    public final C7U[] A0A() {
        return A0B;
    }

    public final Cursor A0B() {
        return A05().rawQuery(A00(42, 27, 120), null);
    }

    public final Cursor A0C() {
        return A05().rawQuery(A0C, null);
    }

    public final Cursor A0D(String str) {
        return A05().rawQuery(A00(15, 27, 38) + A04.A01 + A00(0, 4, 80), new String[]{str});
    }

    public final String A0E(String str, int i, String str2, double d, double d2, String str3, Map<String, String> map) throws SQLException {
        String string = UUID.randomUUID().toString();
        ContentValues contentValues = new ContentValues(9);
        String eventId = A04.A01;
        contentValues.put(eventId, string);
        String eventId2 = A09.A01;
        contentValues.put(eventId2, str);
        contentValues.put(A05.A01, Integer.valueOf(i));
        String eventId3 = A0A.A01;
        contentValues.put(eventId3, str2);
        contentValues.put(A08.A01, Double.valueOf(d));
        contentValues.put(A07.A01, Double.valueOf(d2));
        String eventId4 = A06.A01;
        contentValues.put(eventId4, str3);
        String str4 = A03.A01;
        String eventId5 = map != null ? new JSONObject(map).toString() : null;
        contentValues.put(str4, eventId5);
        if (A01[2].charAt(6) == '9') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "s3YvQaCKhotLBtEqHITMzm2bHxiojI5j";
        strArr[5] = "6LuOsEhvTekWWK5Zi4EuC4VUkJbxKkeL";
        contentValues.put(A02.A01, (Integer) 0);
        SQLiteDatabase sQLiteDatabaseA05 = A05();
        String eventId6 = A00(167, 6, 109);
        sQLiteDatabaseA05.insertOrThrow(eventId6, null, contentValues);
        return string;
    }

    public final boolean A0F(String str) {
        SQLiteDatabase sQLiteDatabaseA05 = A05();
        StringBuilder sb = new StringBuilder();
        sb.append(A04.A01);
        sb.append(A00(0, 4, 80));
        return sQLiteDatabaseA05.delete(A00(167, 6, 109), sb.toString(), new String[]{str}) > 0;
    }
}
