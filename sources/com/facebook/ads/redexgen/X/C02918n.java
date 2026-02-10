package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02918n {

    @VisibleForTesting
    public static int A03;
    public static byte[] A04;

    @Nullable
    public C02908m A00;
    public boolean A01;
    public final File A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{27, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_16, -11, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, -11, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE32_32, -11, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, -11, -4, -6, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.ARRAY, -28, -25, -32, -101, Ev3Constants.Opcode.OUTPUT_RESET, -96, -18, Ev3Constants.Opcode.OUTPUT_RESET, -101, -28, -18, -101, -23, -22, -17, -101, Ev3Constants.Opcode.MAILBOX_READY, -101, -19, -32, Ev3Constants.Opcode.MAILBOX_READY, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -25, -32, -101, -31, -28, -25, -32, 24, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, -17, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, -17, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_NAN, -17, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LTF, 9, -17, -12, Ev3Constants.Opcode.MOVE8_F, -66, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_TEST, -34, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READY, -27, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, -33, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READY};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized int A05() throws IOException {
        return A00().A00;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized C8e A06(int i, byte[] bArr, int i2, int[] iArr, int i3) throws IOException {
        C02908m c02908mA00 = A00();
        boolean z = false;
        int i4 = 1;
        if (i < 0) {
            throw new IOException(String.format(Locale.US, A01(57, 29, 114), Integer.valueOf(i)));
        }
        int i5 = i;
        int i6 = 0;
        long j = -1;
        while (true) {
            if (i5 >= c02908mA00.A00) {
                break;
            }
            if ((i5 - i) + i3 >= iArr.length) {
                z = true;
                break;
            }
            long j2 = c02908mA00.A03[i5];
            long j3 = (i5 == c02908mA00.A00 - i4 ? c02908mA00.A01 : c02908mA00.A03[i5 + 1]) - j2;
            if (j == -1) {
                j = j2;
            }
            if (((int) j3) + i6 + i2 > bArr.length) {
                z = true;
                break;
            }
            i6 += (int) j3;
            iArr[(i5 - i) + i3] = (int) j3;
            i5++;
            i4 = 1;
        }
        if (i5 <= i) {
            return new C8e(z ? EnumC02828d.A03 : EnumC02828d.A04, i, i, 0);
        }
        c02908mA00.A02.seek(j);
        c02908mA00.A02.read(bArr, i2, i6);
        return new C8e(EnumC02828d.A02, i, i5, i6);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized boolean A09(byte[] bArr) throws IOException {
        C02908m c02908mA00 = A00();
        if (A05() == A03) {
            return false;
        }
        A03(c02908mA00.A00, c02908mA00.A01);
        A04(c02908mA00.A01, bArr);
        c02908mA00.A02.getFD().sync();
        c02908mA00.A00++;
        c02908mA00.A01 += bArr.length;
        return true;
    }

    static {
        A02();
        A03 = 1000;
    }

    public C02918n(File file) throws IOException {
        this.A02 = file;
        if (!file.exists()) {
            this.A00 = C02908m.A03(file);
        } else if (!file.isFile()) {
            throw new IOException(String.format(Locale.US, A01(25, 32, 30), file.getCanonicalPath()));
        }
    }

    private C02908m A00() throws IOException {
        if (!this.A01) {
            if (this.A00 == null) {
                this.A00 = C02908m.A04(this.A02);
            }
            return this.A00;
        }
        throw new IOException(A01(86, 28, 15));
    }

    private void A03(int i, long j) throws IOException {
        this.A00.A03[i] = j;
        this.A00.A02.seek(C02908m.A02(i));
        this.A00.A02.writeLong(j);
    }

    private void A04(long j, byte[] bArr) throws IOException {
        this.A00.A02.seek(j);
        this.A00.A02.write(bArr);
    }

    public final synchronized void A07() throws IOException {
        this.A01 = true;
        if (this.A00 == null) {
            return;
        }
        RandomAccessFile randomAccessFile = this.A00.A02;
        this.A00 = null;
        randomAccessFile.close();
    }

    public final synchronized void A08() throws IOException {
        if (!this.A01) {
            A07();
            if (!this.A02.delete()) {
                throw new IOException(String.format(Locale.US, A01(0, 25, 120), this.A02.getCanonicalPath()));
            }
        } else {
            throw new IOException(A01(86, 28, 15));
        }
    }
}
