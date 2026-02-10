package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class W4 implements CO {
    public static byte[] A0C;
    public static String[] A0D = {"qlUqm53dx2wRFYI19yFYkvkmPQFopPfK", "kfzPj4jiKhQrTstJ9wOtTomcMDMJFI2R", "tio4jxSpdKgrcMNksdh3F2ai0PxCizyi", "S5qskWqDqPkhPpuUuuvRcKySD9vc4n0H", "X67UodKHNvmZa3DnASt4fZlpL2cJMcNV", "01LnOYH7rGQp5f5o2UGBiyg7bnJQxBa8", "qDTiiMVukWANjWrPbJo4riKeblMOo1tu", "5dAWhKcmsHilqUXjq3PFXu2GkNxyPnDG"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public final long A08;
    public final long A09;
    public final CN A0A = new CN();
    public final CR A0B;

    public static String A09(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0C = new byte[]{22, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_LTEQ32};
    }

    static {
        A0A();
    }

    public W4(long j, long j2, CR cr, int i, long j3) {
        HD.A03(j >= 0 && j2 > j);
        this.A0B = cr;
        this.A09 = j;
        this.A08 = j2;
        if (i == j2 - j) {
            this.A07 = j3;
            this.A00 = 3;
        } else {
            this.A00 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A00(long j, long j2, long j3) {
        long j4 = this.A08;
        long j5 = this.A09;
        long j6 = j + ((((j4 - j5) * j2) / this.A07) - j3);
        if (j6 < j5) {
            j6 = this.A09;
        }
        long j7 = this.A08;
        if (j6 >= j7) {
            return j7 - 1;
        }
        return j6;
    }

    private final long A01(long j, BW bw) throws InterruptedException, IOException {
        if (this.A04 == this.A01) {
            return -(this.A05 + 2);
        }
        long jA7P = bw.A7P();
        if (A0D(bw, this.A01)) {
            this.A0A.A03(bw, false);
            bw.AES();
            long j2 = j - this.A0A.A05;
            int i = this.A0A.A01 + this.A0A.A00;
            if (j2 < 0 || j2 > 72000) {
                if (j2 < 0) {
                    this.A01 = jA7P;
                    this.A02 = this.A0A.A05;
                } else {
                    long initialPosition = bw.A7P();
                    this.A04 = initialPosition + i;
                    this.A05 = this.A0A.A05;
                    long initialPosition2 = this.A01;
                    if ((initialPosition2 - this.A04) + i < 100000) {
                        bw.AFJ(i);
                        long initialPosition3 = this.A05;
                        return -(initialPosition3 + 2);
                    }
                }
                long initialPosition4 = this.A01;
                long j3 = this.A04;
                String[] strArr = A0D;
                if (strArr[4].charAt(12) == strArr[0].charAt(12)) {
                    throw new RuntimeException();
                }
                A0D[3] = "zvKF8WQUI0SajHpo4Xv9v8DHT9e2MTPL";
                if (initialPosition4 - j3 < 100000) {
                    this.A01 = j3;
                    return j3;
                }
                long j4 = i;
                long j5 = j2 > 0 ? 1L : 2L;
                long jA7P2 = bw.A7P();
                long j6 = this.A01;
                long granuleDistance = this.A04;
                long initialPosition5 = this.A02;
                long nextPosition = (jA7P2 - (j4 * j5)) + (((j6 - granuleDistance) * j2) / (initialPosition5 - this.A05));
                return Math.min(Math.max(nextPosition, granuleDistance), this.A01 - 1);
            }
            bw.AFJ(i);
            return -(this.A0A.A05 + 2);
        }
        long j7 = this.A04;
        if (j7 != jA7P) {
            return j7;
        }
        throw new IOException(A09(0, 25, 22));
    }

    private final long A02(BW bw) throws InterruptedException, IOException {
        A0C(bw);
        this.A0A.A02();
        while (true) {
            int i = this.A0A.A04;
            String[] strArr = A0D;
            if (strArr[4].charAt(12) == strArr[0].charAt(12)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[1] = "8L7HD1AI4we5ropKbStlQEIIPOmJrEUL";
            strArr2[2] = "xLnKc6RM4Edpr9DSdPLSxPAMnW98GKHb";
            if ((i & 4) == 4 || bw.A7P() >= this.A08) {
                break;
            }
            this.A0A.A03(bw, false);
            bw.AFJ(this.A0A.A01 + this.A0A.A00);
        }
        return this.A0A.A05;
    }

    private final long A03(BW bw, long j, long j2) throws InterruptedException, IOException {
        this.A0A.A03(bw, false);
        while (this.A0A.A05 < j) {
            bw.AFJ(this.A0A.A01 + this.A0A.A00);
            j2 = this.A0A.A05;
            this.A0A.A03(bw, false);
        }
        bw.AES();
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.CO
    /* renamed from: A07, reason: merged with bridge method [inline-methods] */
    public final W5 A4V() {
        CL cl = null;
        if (this.A07 != 0) {
            return new W5(this);
        }
        return null;
    }

    private final void A0B() {
        this.A04 = this.A09;
        this.A01 = this.A08;
        this.A05 = 0L;
        this.A02 = this.A07;
    }

    private final void A0C(BW bw) throws InterruptedException, IOException {
        if (A0D(bw, this.A08)) {
        } else {
            throw new EOFException();
        }
    }

    private final boolean A0D(BW bw, long j) throws InterruptedException, IOException {
        long jMin = Math.min(3 + j, this.A08);
        byte[] bArr = new byte[2048];
        int i = bArr.length;
        while (true) {
            if (bw.A7P() + i > jMin && (i = (int) (jMin - bw.A7P())) < 4) {
                return false;
            }
            bw.ADQ(bArr, 0, i, false);
            for (int i2 = 0; i2 < i - 3; i2++) {
                int peekLength = bArr[i2];
                if (peekLength == 79 && bArr[i2 + 1] == 103 && bArr[i2 + 2] == 103) {
                    int peekLength2 = bArr[i2 + 3];
                    if (peekLength2 == 83) {
                        bw.AFJ(i2);
                        return true;
                    }
                }
            }
            bw.AFJ(i - 3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.CO
    public final long ADq(BW bw) throws InterruptedException, IOException {
        long currentGranule;
        int i = this.A00;
        if (i == 0) {
            this.A03 = bw.A7P();
            this.A00 = 1;
            long j = this.A08 - 65307;
            if (j > this.A03) {
                return j;
            }
        } else if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            long currentGranule2 = this.A06;
            if (currentGranule2 == 0) {
                currentGranule = 0;
            } else {
                long position = A01(currentGranule2, bw);
                if (position >= 0) {
                    return position;
                }
                long j2 = this.A06;
                long j3 = -(position + 2);
                if (A0D[3].charAt(18) != 'v') {
                    throw new RuntimeException();
                }
                A0D[5] = "dlJMt4bYi9Wd99tok2AKRnDxWagHn2V7";
                currentGranule = A03(bw, j2, j3);
            }
            this.A00 = 3;
            return -(2 + currentGranule);
        }
        long lastPageSearchPosition = A02(bw);
        this.A07 = lastPageSearchPosition;
        this.A00 = 3;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.CO
    public final long AFR(long j) {
        int i = this.A00;
        HD.A03(i == 3 || i == 2);
        long jA04 = 0;
        if (j != 0) {
            jA04 = this.A0B.A04(j);
        }
        this.A06 = jA04;
        this.A00 = 2;
        A0B();
        return this.A06;
    }
}
