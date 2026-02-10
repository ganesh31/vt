package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WZ implements InterfaceC0357Be {
    public static byte[] A06;
    public static String[] A07 = {"HjdDham6vZahXcTgWUbgEUyOKT1h9oJK", "zmqCaLmLP1EpiJCwLkXvkq6", "CCbuEfBP0uWpi7Hb1GvcX1U", "o4gQJY", "SL8jfjRVMuAieuHRUGCaPmGht5z7gRIo", "vKspY8ykEL6aMh62Xj5Lb9b4d0l6Zd9e", "qubnoWgXtnI1btvkRUNPdfYA8lWuJej8", "m2UxGDvrz36qppfZRjFAvHiLdTY4MpZ4"};
    public final int A00;
    public final int[] A01;
    public final long[] A02;
    public final long[] A03;
    public final long[] A04;
    public final long A05;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[4].charAt(10) != 'A') {
                throw new RuntimeException();
            }
            A07[4] = "JIPli7exaIAIPM4JFFKoxJbhk98Su8Fy";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 64);
            i4++;
        }
    }

    public static void A02() {
        A06 = new byte[]{-102, -67, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -11, 6, 3, -14, 5, -6, 0, -1, 4, -26, 4, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MATH, -127, Ev3Constants.Opcode.COM_READY, -57, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, -98, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ8, 27, 17, Ev3Constants.Opcode.OR32, 13, 27, -27, Ev3Constants.Opcode.ARRAY_APPEND, -72, 12, 1, 5, -3, -19, 11, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.COM_WRITEDATA, -33, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITEF, -30, -110, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READDATA, -34, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.OUTPUT_POLARITY};
    }

    static {
        A02();
    }

    public WZ(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.A01 = iArr;
        this.A03 = jArr;
        this.A02 = jArr2;
        this.A04 = jArr3;
        this.A00 = iArr.length;
        int i = this.A00;
        if (i > 0) {
            this.A05 = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.A05 = 0L;
        }
    }

    private final int A00(long j) {
        return C0508Hs.A0B(this.A04, j, true, true);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final long A6Y() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final C0356Bd A7a(long j) {
        int iA00 = A00(j);
        C0358Bf c0358Bf = new C0358Bf(this.A04[iA00], this.A03[iA00]);
        if (c0358Bf.A01 < j) {
            int chunkIndex = this.A00;
            if (iA00 != chunkIndex - 1) {
                int chunkIndex2 = iA00 + 1;
                long j2 = this.A04[chunkIndex2];
                int chunkIndex3 = iA00 + 1;
                C0358Bf seekPoint = new C0358Bf(j2, this.A03[chunkIndex3]);
                return new C0356Bd(c0358Bf, seekPoint);
            }
        }
        return new C0356Bd(c0358Bf);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final boolean A8v() {
        return true;
    }

    public final String toString() {
        return A01(42, 18, 42) + this.A00 + A01(25, 8, 104) + Arrays.toString(this.A01) + A01(15, 10, 33) + Arrays.toString(this.A03) + A01(33, 9, 88) + Arrays.toString(this.A04) + A01(1, 14, 81) + Arrays.toString(this.A02) + A01(0, 1, 49);
    }
}
