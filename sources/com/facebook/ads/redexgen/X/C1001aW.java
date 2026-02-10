package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.aW, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1001aW implements C0G {
    public static byte[] A03;
    public File A00;
    public RandomAccessFile A01;
    public final C0B A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-99, -34, -16, -99, -31, -26, -16, -32, -99, -32, -34, -32, -27, -30, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -73, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_READY, -71, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_LT32, -65, 8, 18, -65, 2, 14, 12, 15, 11, 4, 19, 4, 3, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MEMORY_USAGE, 25, 20, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.JR_LT32, -100, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_POLARITY, -103, -100, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.KEEP_ALIVE, -99, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.CP_EQF, -110, -101, -108, Ev3Constants.Opcode.KEEP_ALIVE, -99, Ev3Constants.Opcode.CP_EQF, -107, -104, -101, -108, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.STRINGS, -66, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.FILE, -66, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, -105, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.FILE, -66, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.COM_READDATA, -2, -2, -5, -2, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -17, -8, -5, -1, -11, -6, -13, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -14, -11, -8, -15, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -22, 23, 23, 20, 23, Ev3Constants.Opcode.MEMORY_USAGE, 20, 21, 10, 19, 14, 19, 12, Ev3Constants.Opcode.MEMORY_USAGE, -65, -20, -20, -23, -20, -102, -20, -33, Ev3Constants.Opcode.MAILBOX_TEST, -34, -29, -24, -31, -102, -26, -33, -24, -31, -18, -30, -102, -23, -32, -102, -32, -29, -26, -33, -102, -106, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.ARRAY_READ, -74, -65, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -66, -70, -65, -72, Ev3Constants.Opcode.JR_NEQ16, -73, -70, -67, -74, Ev3Constants.Opcode.JR_NEQ16, -20, 25, 25, 22, 25, -57, 28, 26, 16, 21, 14, -57, 13, 16, 19, 12, -57, Ev3Constants.Opcode.COM_WRITEFILE, 4, 4, 1, 4, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 9, 4, -5, 6, -5, 0, -7, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -73, -10, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -12, 11, 6, -9, 5, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 6, 1, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -73, 5, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -8, 4, 1, -1, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -12, 7, -8, -8, -9, 4, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 9, -5, 6, -6, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 5, -5, 12, -9, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -73, -10, -34, 18, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A07() throws C0999aU {
        if (A09()) {
            return;
        }
        A06();
        File file = new File(this.A00.getParentFile(), this.A00.getName().substring(0, this.A00.getName().length() - A00(48, 9, 15).length()));
        if (!this.A00.renameTo(file)) {
            throw new C0999aU(A00(166, 20, 40) + this.A00 + A00(44, 4, 124) + file + A00(14, 16, 28));
        }
        this.A00 = file;
        try {
            this.A01 = new RandomAccessFile(this.A00, A00(256, 1, 67));
        } catch (IOException e) {
            throw new C0999aU(A00(123, 14, 124) + this.A00 + A00(0, 14, 84), e);
        }
    }

    public C1001aW(File file, C0B c0b) throws C0999aU {
        File file2;
        try {
            if (c0b != null) {
                this.A02 = c0b;
                File directory = file.getParentFile();
                C0E.A06(directory);
                boolean zExists = file.exists();
                if (zExists) {
                    file2 = file;
                } else {
                    file2 = new File(file.getParentFile(), file.getName() + A00(48, 9, 15));
                }
                this.A00 = file2;
                this.A01 = new RandomAccessFile(this.A00, zExists ? A00(256, 1, 67) : A00(257, 2, 119));
                return;
            }
            throw new NullPointerException();
        } catch (IOException e) {
            throw new C0999aU(A00(186, 17, 126) + file + A00(0, 14, 84), e);
        }
    }

    private boolean A02(File file) {
        return file.getName().endsWith(A00(48, 9, 15));
    }

    public final synchronized int A03() throws C0999aU {
        try {
        } catch (IOException e) {
            throw new C0999aU(A00(137, 29, 81) + this.A00, e);
        }
        return (int) this.A01.length();
    }

    public final File A04() {
        return this.A00;
    }

    public final synchronized void A05() throws C0999aU {
        try {
            this.A01.setLength(0L);
        } catch (IOException e) {
            throw new C0999aU(A00(57, 16, 6), e);
        }
    }

    public final synchronized void A06() throws C0999aU {
        try {
            this.A01.close();
            this.A02.AFb(this.A00);
        } catch (IOException e) {
            throw new C0999aU(A00(104, 19, 99) + this.A00, e);
        }
    }

    public final synchronized void A08(byte[] bArr, int i) throws C0999aU {
        try {
            if (!A09()) {
                this.A01.seek(A03());
                this.A01.write(bArr, 0, i);
            } else {
                throw new C0999aU(A00(73, 31, 52) + this.A00 + A00(30, 14, 118));
            }
        } catch (IOException e) {
            throw new C0999aU(String.format(Locale.US, A00(203, 53, 105), Integer.valueOf(i), this.A01, Integer.valueOf(bArr.length)), e);
        }
    }

    public final synchronized boolean A09() {
        return !A02(this.A00);
    }
}
