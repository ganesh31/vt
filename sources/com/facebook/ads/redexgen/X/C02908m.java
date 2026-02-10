package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C02908m {
    public static byte[] A04;
    public int A00;
    public long A01;
    public final RandomAccessFile A02;
    public final long[] A03;

    static {
        A06();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C02908m A04(File file) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, A05(416, 3, 41));
            if (file.length() < A00()) {
                throw new IOException(String.format(Locale.US, A05(50, 27, 73), Long.valueOf(file.length()), Long.valueOf(A00())));
            }
            long j = randomAccessFile.readLong();
            if (j != -360011992771067903L) {
                throw new IOException(String.format(Locale.US, A05(180, 27, 8), Long.valueOf(j), -360011992771067903L));
            }
            long j2 = randomAccessFile.readLong();
            if (j2 < 0 || j2 > 100000) {
                throw new IOException(String.format(Locale.US, A05(77, 40, 47), Long.valueOf(j2)));
            }
            if (randomAccessFile.length() < A02((int) j2)) {
                throw new IOException(String.format(Locale.US, A05(117, 63, 43), Long.valueOf(j2), Long.valueOf(file.length())));
            }
            long[] jArr = new long[(int) j2];
            for (int i = 0; i < jArr.length; i++) {
                jArr[i] = randomAccessFile.readLong();
            }
            return new C02908m(randomAccessFile, jArr, randomAccessFile.length());
        } catch (IOException unused) {
            if (0 != 0) {
                A07(null);
            }
            throw new IOException(String.format(Locale.US, A05(26, 24, 0), file.getCanonicalPath()));
        }
    }

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A04 = new byte[]{-57, -30, -22, -19, -26, -27, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -11, -16, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -28, -13, -26, -30, -11, -26, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -25, -22, -19, -26, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_START, -12, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MATH, -107, -104, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.CP_EQ8, -96, -101, Ev3Constants.Opcode.CP_EQ8, -101, -100, Ev3Constants.Opcode.COM_READ, -102, Ev3Constants.Opcode.CP_EQ8, -110, -107, -104, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, -97, Ev3Constants.Opcode.CP_NEQF, -69, -34, -31, Ev3Constants.Opcode.MAILBOX_READ, -107, -102, Ev3Constants.Opcode.MAILBOX_WRITE, -107, Ev3Constants.Opcode.COM_WRITEFILE, -18, -23, Ev3Constants.Opcode.MAILBOX_READ, -24, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -107, -31, Ev3Constants.Opcode.MAILBOX_READ, -24, -24, -107, -23, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_REMOVE, -29, -107, -102, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.ARRAY_APPEND, -57, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.JR_GTEQF, -65, Ev3Constants.Opcode.FILE, -66, -57, -68, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.JR_GTEQF, -68, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITEF, -68, -57, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.JR_GTEQF, -128, -65, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.FILE, -66, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE16, -65, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.WRITE32, -57, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE32, -99, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, -68, Ev3Constants.Opcode.JR_LTEQF, -69, -68, -70, Ev3Constants.Opcode.ARRAY_READ, -72, Ev3Constants.Opcode.READ16, -68, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.JR_LTEQF, -72, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READF, -72, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.FILENAME, -67, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, -69, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.READ16, -68, -70, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ16, -69, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_LTEQF, -71, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.JR_LTEQF, -65, -72, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, -69, Ev3Constants.Opcode.JR_LTEQF, -71, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READF, -68, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.JR_GTEQ32, -99, -96, -103, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -107, -101, -99, -105, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, -104, Ev3Constants.Opcode.CP_LTEQ8, -99, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_READ, -103, -107, -104, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.OUTPUT_STOP, -102, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, -104, Ev3Constants.Opcode.OUTPUT_POSITION, -66, -68, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, -67, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, -67, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.READ8, -65, -65, Ev3Constants.Opcode.WRITE8, -66, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, -67, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_GTEQ16, -69, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.READF, -66, -68, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, -67, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, -67, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.READ8, -65, -65, Ev3Constants.Opcode.WRITE8, -66, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, -67, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MEMORY_USAGE, -127, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MEMORY_USAGE, -127, Ev3Constants.Opcode.COM_READY, -57, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_TEST, -127, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MEMORY_USAGE, -127, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, -127, Ev3Constants.Opcode.COM_READ, -127, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.FILENAME, -127, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MEMORY_USAGE, -127, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_TEST, -127, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_SET, -127, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MATH, -127, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, -127, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_SET, -127, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_READ, 127, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.ARRAY_READ, 127, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, 127, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_GET, 127, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_GET, 127, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, 127, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, 127, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.ARRAY_APPEND, 127, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEDATA, 127, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.ARRAY_READ, -107, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TEST, -74, Ev3Constants.Opcode.OUTPUT_READ, -73, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.OUTPUT_READ, -69, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_START, -73, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.OUTPUT_POWER, -73, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.OUTPUT_SPEED, -72, -73, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -74, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.OUTPUT_POWER, -73, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_POLARITY, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ8};
    }

    /* JADX WARN: Incorrect condition in loop: B:14:0x0032 */
    /* JADX WARN: Incorrect condition in loop: B:4:0x000e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C02908m(java.io.RandomAccessFile r12, long[] r13, long r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C02908m.<init>(java.io.RandomAccessFile, long[], long):void");
    }

    public static long A00() {
        return 16L;
    }

    private final long A01() {
        return A00() + (this.A03.length * 8);
    }

    public static long A02(int i) {
        return A00() + (i * 8);
    }

    public static C02908m A03(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, A05(416, 3, 41));
        try {
            randomAccessFile.writeLong(-360011992771067903L);
            randomAccessFile.writeLong(C02918n.A03);
            randomAccessFile.write(new byte[C02918n.A03 * 8]);
            randomAccessFile.getFD().sync();
            return new C02908m(randomAccessFile, new long[C02918n.A03], randomAccessFile.length());
        } catch (IOException unused) {
            A07(randomAccessFile);
            throw new IOException(String.format(Locale.US, A05(0, 26, 85), file.getCanonicalPath()));
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A07(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (Exception unused) {
        }
    }
}
