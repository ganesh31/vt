package com.facebook.ads.redexgen.X;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.AsyncTask;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: com.facebook.ads.redexgen.X.7W, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C7W {
    public static byte[] A04;
    public static String[] A05 = {"qJOvsPrm5BQkhL6wLJahauzjA45r7dQz", "hfx8x2hkXgxq19RSFkkqiaOe1zMy03Qo", "bV5o7GaQth4ZZOPd4LFtWwXjKNVB8lua", "1EyYFmGpmEhL9EWyl0I1ptwRPtnJxpez", "F", "i", "plO80lk7YnGQvaXazMopbLIwOg8MB0TR", "EzLFA06L6a2SQhX4934tm7serJXXg4XA"};
    public static final String A06;
    public static final Lock A07;
    public static final Lock A08;
    public static final ReentrantReadWriteLock A09;
    public SQLiteOpenHelper A00;
    public final C0895Xb A01;
    public final XZ A03 = new XZ(this);
    public final C0894Xa A02 = new C0894Xa(this);

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A05[3].charAt(0) != '1') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[0] = "6YOEgEHO6bjbd5au9bSAefu6W5tI3Dak";
            strArr[6] = "kgOgsYcmlOEy6T8oxoaixHiO6WRSp1D2";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 115);
            i4++;
        }
    }

    public static void A07() {
        A04 = new byte[]{-31, -2, -31, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.WRITE32, -11, 22, Ev3Constants.Opcode.XOR8, 24, -67, -29, -17, -20, -22, -67, Ev3Constants.Opcode.COM_SET, -2, 3, -3, 2, Ev3Constants.Opcode.COM_SET, -108, Ev3Constants.Opcode.FILE, -67, Ev3Constants.Opcode.ARRAY, -67, Ev3Constants.Opcode.READ8, -108, -106, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND, -106, Ev3Constants.Opcode.MAILBOX_CLOSE, 12, 15, 1, 2, 15, Ev3Constants.Opcode.MAILBOX_CLOSE, -1, 22, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_REMOVE, 9, -5, 10, Ev3Constants.Opcode.COM_REMOVE, -98, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, -98, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.FILENAME, 11, 3, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, 22, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, -13, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, -13, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LTF, 23, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE32_8, -13, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, -13, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, -13, Ev3Constants.Opcode.XOR8, 28, -13, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, -12, Ev3Constants.Opcode.OR16, 19, 26, 19, 17, Ev3Constants.Opcode.OR32, -18, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, -4, 39, Ev3Constants.Opcode.OR32, 22, 19, Ev3Constants.Opcode.AND32, 23, -14, 43, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, -9, -14, -18, -24, -15, -10};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A0J() {
        for (int i = 0; i < A0M().length; i++) {
        }
        if (this.A00 != null) {
            this.A00.close();
            this.A00 = null;
        }
    }

    static {
        A07();
        StringBuilder sb = new StringBuilder();
        sb.append(A05(107, 14, 91));
        sb.append(XZ.A02.A01);
        String strA05 = A05(58, 2, 51);
        sb.append(strA05);
        String strA052 = A05(142, 6, 16);
        sb.append(strA052);
        String strA053 = A05(60, 1, 106);
        sb.append(strA053);
        sb.append(XZ.A01.A01);
        sb.append(strA05);
        String strA054 = A05(136, 6, 111);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A04.A01);
        sb.append(strA05);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A05.A01);
        sb.append(strA05);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A0A.A01);
        sb.append(strA05);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A08.A01);
        sb.append(strA05);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A07.A01);
        sb.append(strA05);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A06.A01);
        sb.append(strA05);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A03.A01);
        sb.append(strA05);
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A02.A01);
        sb.append(A05(11, 6, 42));
        sb.append(strA054);
        sb.append(A05(17, 6, 65));
        sb.append(strA052);
        sb.append(A05(30, 4, 3));
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A09.A01);
        sb.append(A05(0, 3, 78));
        sb.append(strA052);
        sb.append(strA053);
        sb.append(XZ.A02.A01);
        sb.append(A05(34, 10, 74));
        sb.append(strA054);
        sb.append(strA053);
        sb.append(C0894Xa.A08.A01);
        sb.append(A05(7, 4, 98));
        A06 = sb.toString();
        A09 = new ReentrantReadWriteLock();
        A07 = A09.readLock();
        A08 = A09.writeLock();
    }

    public C7W(C0895Xb c0895Xb) {
        this.A01 = c0895Xb;
    }

    private synchronized SQLiteDatabase A00() {
        if (this.A00 == null) {
            final C0895Xb c0895Xb = this.A01;
            this.A00 = new SQLiteOpenHelper(c0895Xb, this) { // from class: com.facebook.ads.redexgen.X.7X
                public static byte[] A01;
                public static String[] A02 = {"JShIJu3JRfHt43ypO9GqFaXtQU", "Uet3LTw8rLJmru1DFWkYPrIPq9yjzQ4", "LBYTyoU1fD8w8O4ue", "ZxNu1nQjo2XkCjw5ERk40jWGoeLjYM9V", "VhJY3C97J7J84q76u4hEYHgB0g", "Ro8Wdk2EPx5GRn22XYsr1QjtSyjSX", "SdOPztDY16h0BPmxgfN82QFEWJhjV", "9YM807W9r6X84VXv6l9L7RtBJQk8UQ"};
                public static final String A03;
                public final C7W A00;

                public static String A00(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
                    for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                        bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 76);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A02() {
                    A01 = new byte[]{17, 1, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ16, 1, 17, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_NEQ16, 20, 7, 20, 31, 5, 2, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, 127, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.RL8, 35, Ev3Constants.Opcode.CP_LT16, 32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_LT16, 6, 23, 4, 22, 13, 0, 22, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_GTEQ16, 127};
                }

                static {
                    A02();
                    A03 = C7X.class.getSimpleName();
                }

                {
                    super(c0895Xb, A01(c0895Xb), (SQLiteDatabase.CursorFactory) null, 4);
                    if (this != null) {
                        this.A00 = this;
                        return;
                    }
                    throw new IllegalArgumentException(A00(41, 32, 87));
                }

                public static String A01(C0895Xb c0895Xb2) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
                    Locale locale = Locale.US;
                    Object[] objArr = {A00(0, 0, 95)};
                    String processName = A00(126, 8, 81);
                    String str = String.format(locale, processName, objArr);
                    if (!IK.A21(c0895Xb2)) {
                        return str;
                    }
                    String defaultDbName = c0895Xb2.getPackageName();
                    String processName2 = ProcessUtils.getProcessName(c0895Xb2);
                    if (!defaultDbName.equals(processName2) && !TextUtils.isEmpty(processName2)) {
                        String defaultDbName2 = '_' + processName2;
                        return String.format(Locale.US, processName, defaultDbName2);
                    }
                    return str;
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                    for (C7a c7a : this.A00.A0M()) {
                        c7a.A07(sQLiteDatabase);
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                    for (C7a c7a : this.A00.A0M()) {
                        c7a.A08(sQLiteDatabase);
                        c7a.A07(sQLiteDatabase);
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onOpen(SQLiteDatabase sQLiteDatabase) throws SQLException {
                    super.onOpen(sQLiteDatabase);
                    if (!sQLiteDatabase.isReadOnly()) {
                        sQLiteDatabase.execSQL(A00(101, 25, 68));
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                    if (i == 2 && i2 >= 3) {
                        String strA00 = A00(73, 28, 41);
                        if (A02[7].length() != 30) {
                            throw new RuntimeException();
                        }
                        A02[3] = "Uy0CZyDaBZXeJSQ63Y80hAJR5wsAelR7";
                        sQLiteDatabase.execSQL(strA00);
                    }
                    if (i <= 3 && i2 >= 4) {
                        C7U c7u = C0894Xa.A02;
                        sQLiteDatabase.execSQL(A00(11, 30, 61) + c7u.A01 + A00(0, 1, 125) + c7u.A02 + A00(1, 10, 109));
                    }
                }
            };
        }
        return this.A00.getWritableDatabase();
    }

    private synchronized SQLiteDatabase A01() {
        SQLiteException e = null;
        for (int i = 0; i < 10; i++) {
            try {
            } catch (SQLiteException e2) {
                e = e2;
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
        this.A01.A07().A9C(A05(128, 8, 84), C02717s.A0v, new C02727t(e));
        throw e;
        return A00();
    }

    public final int A08(int i) {
        A08.lock();
        try {
            return A0E().delete(A05(136, 6, 111), C0894Xa.A02.A01 + A05(3, 4, 28), new String[]{String.valueOf(i - 1)});
        } finally {
            A08.unlock();
        }
    }

    public final Cursor A09() {
        A07.lock();
        try {
            return this.A02.A0B();
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0A() {
        A07.lock();
        try {
            return this.A02.A0C();
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0B() {
        A07.lock();
        try {
            return this.A03.A0B();
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0C(int i) {
        A07.lock();
        try {
            return A0E().rawQuery(A06 + A05(23, 7, 1) + String.valueOf(i), null);
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0D(String str) {
        A07.lock();
        try {
            return this.A02.A0D(str);
        } finally {
            A07.unlock();
        }
    }

    public final SQLiteDatabase A0E() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return A01();
        }
        throw new IllegalStateException(A05(64, 43, 96));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7Z != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
    public final <T> AsyncTask A0F(final C7Z<T> c7z, final C8W<T> c8w) {
        Executor executor = LQ.A07;
        final C0895Xb c0895Xb = this.A01;
        return LN.A00(executor, new AsyncTask<Void, Void, T>(c0895Xb, c7z, c8w) { // from class: com.facebook.ads.redexgen.X.7V
            public static byte[] A04;
            public static String[] A05 = {"65r9CRdv0GoLRVNVjbjXzJK5P2ycj7FG", "0CWnyuhck9HOQgwCfxzQ09GVkx", "IEC2mc7xTTQi8lqWDODmms9jEFByhoZx", "6exEWFSZK9oTcnxcvUurXohDGqhdlb0H", "22QzghXqrFZ4DBGtDF", "dbvBYMdgslkBJuEWD9uCPJqFmtTt8cU5", "jZC4Ivj", "4jv2LQemXeCXPfpssPDUuPD2TleIiZzb"};
            public C7Y A00;
            public final C0895Xb A01;
            public final C7Z<T> A02;
            public final C8W<T> A03;

            public static String A01(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    int i5 = (bArrCopyOfRange[i4] - i3) - 116;
                    if (A05[7].charAt(12) != 'P') {
                        throw new RuntimeException();
                    }
                    A05[6] = "VTML";
                    bArrCopyOfRange[i4] = (byte) i5;
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A04 = new byte[]{31, 28, Ev3Constants.Opcode.INIT_BYTES, 28, 29, 28, Ev3Constants.Opcode.RL32, 32};
            }

            static {
                A02();
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7Z != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
            {
                this.A02 = c7z;
                this.A03 = c8w;
                this.A01 = c0895Xb;
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            private final T A00(Void... voidArr) throws Throwable {
                if (C0557Jt.A02(this)) {
                    return null;
                }
                if (A05[6].length() == 11) {
                    throw new RuntimeException();
                }
                A05[2] = "4eGiZ19xQ4OxGjIavdFldPBRBlbWR0DL";
                T tA03 = null;
                try {
                    try {
                        tA03 = this.A02.A03();
                        this.A00 = this.A02.A00();
                        return tA03;
                    } catch (Exception e) {
                        this.A01.A07().A9C(A01(0, 8, 71), C02717s.A0w, new C02727t(e));
                        this.A00 = C7Y.A09;
                        return tA03;
                    }
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                    return null;
                }
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ Object doInBackground(Void[] voidArr) throws Throwable {
                if (C0557Jt.A02(this)) {
                    return null;
                }
                try {
                    return A00(voidArr);
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                    return null;
                }
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            @Override // android.os.AsyncTask
            public final void onPostExecute(T result) throws Throwable {
                if (C0557Jt.A02(this)) {
                    return;
                }
                try {
                    if (this.A00 == null) {
                        this.A03.A02(result);
                    } else {
                        this.A03.A01(this.A00.A02(), this.A00.A03());
                    }
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                }
            }
        }, new Void[0]);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    public final AsyncTask A0G(String str, int i, String str2, double d, double d2, String str3, Map<String, String> data, C8W<String> c8w) {
        return A0F(new C0410Du(this, str2, str, i, d, d2, str3, data), c8w);
    }

    public final void A0H() {
        A08.lock();
        try {
            this.A02.A09();
            this.A03.A09();
        } finally {
            A08.unlock();
        }
    }

    public final void A0I() {
        A08.lock();
        try {
            this.A03.A0D(this.A01);
        } finally {
            A08.unlock();
        }
    }

    public final boolean A0K(String str) {
        A08.lock();
        try {
            boolean zA0F = this.A02.A0F(str);
            Lock lock = A08;
            String[] strArr = A05;
            if (strArr[7].charAt(23) != strArr[1].charAt(23)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[4] = "8";
            strArr2[5] = "N";
            lock.unlock();
            return zA0F;
        } catch (Throwable th) {
            A08.unlock();
            throw th;
        }
    }

    public final boolean A0L(String str) throws SQLException {
        boolean z;
        A08.lock();
        try {
            A0E().execSQL(A05(121, 7, 95) + A05(136, 6, 111) + A05(44, 5, 67) + C0894Xa.A02.A01 + A05(61, 1, 83) + C0894Xa.A02.A01 + A05(56, 2, 49) + A05(49, 7, 11) + C0894Xa.A04.A01 + A05(62, 2, 26), new String[]{str});
            z = true;
        } catch (SQLiteException unused) {
            z = false;
        }
        A08.unlock();
        String[] strArr = A05;
        if (strArr[0].charAt(2) != strArr[6].charAt(2)) {
            throw new RuntimeException();
        }
        A05[2] = "LEhHmvsdsEQXOsQ0B1AVwqczGhJrofDk";
        return z;
    }

    public final C7a[] A0M() {
        return new C7a[]{this.A03, this.A02};
    }
}
