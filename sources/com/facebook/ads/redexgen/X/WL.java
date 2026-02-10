package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WL implements InterfaceC0364Bn {
    public static byte[] A07;
    public static String[] A08 = {"S6y5l6jxI9", "6mnEH66ZFffSlH4yeHJS8qNG", "YOAMbMDgHDJdJlquETda64yXe2Dsnigk", "hsyrHKVntalAWTsGKMDD", "vPfGZ", "fU8euoLNwl", "f8hQ6WKdo4yu3", "0USUeFTSnT76dGHmDwgcSkrJJgtZvyOb"};
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC0365Bp A03;
    public final byte[] A06 = new byte[8];
    public final ArrayDeque<C0363Bm> A05 = new ArrayDeque<>();
    public final C0368Bu A04 = new C0368Bu();

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A07 = new byte[]{Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_TEST, -108, -97, -100, -105, Ev3Constants.Opcode.CP_NEQF, -104, -97, -104, -96, -104, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STOP, -104, Ev3Constants.Opcode.CP_NEQF, -100, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -65, -68, -73, Ev3Constants.Opcode.JR_NEQF, -71, -65, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -57, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.FILENAME, -68, Ev3Constants.Opcode.WRITE16, -72, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.JR_NEQF, -27, 10, 18, -3, 8, 5, 0, -68, 5, 10, 16, 1, 3, 1, 14, -68, 15, 5, 22, 1, Ev3Constants.Opcode.COM_REMOVE, -68, -127, Ev3Constants.Opcode.OUTPUT_RESET, -96, -105, -100, -107, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -102, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -101, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -100, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -105, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_EQ32};
    }

    static {
        A05();
    }

    private double A00(BW bw, int i) throws InterruptedException, IOException {
        long jA02 = A02(bw, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) jA02);
        }
        return Double.longBitsToDouble(jA02);
    }

    private long A01(BW bw) throws InterruptedException, IOException {
        bw.AES();
        while (true) {
            bw.ADP(this.A06, 0, 4);
            int iA00 = C0368Bu.A00(this.A06[0]);
            if (iA00 != -1 && iA00 <= 4) {
                int iA01 = (int) C0368Bu.A01(this.A06, iA00, false);
                if (this.A03.A8m(iA01)) {
                    bw.AFJ(iA00);
                    return iA01;
                }
            }
            bw.AFJ(1);
        }
    }

    private long A02(BW bw, int i) throws InterruptedException, IOException {
        bw.readFully(this.A06, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            long value = this.A06[i2] & 255;
            j = (j << 8) | value;
        }
        return j;
    }

    private String A04(BW bw, int i) throws InterruptedException, IOException {
        if (i == 0) {
            return A03(0, 0, 103);
        }
        byte[] bArr = new byte[i];
        bw.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0364Bn
    public final void A8W(InterfaceC0365Bp interfaceC0365Bp) {
        this.A03 = interfaceC0365Bp;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0364Bn
    public final boolean ADr(BW bw) throws InterruptedException, IOException {
        HD.A04(this.A03 != null);
        while (true) {
            if (!this.A05.isEmpty()) {
                long jA7P = bw.A7P();
                C0363Bm c0363BmPeek = this.A05.peek();
                if (A08[4].length() == 19) {
                    throw new RuntimeException();
                }
                A08[1] = "iTM85rd";
                if (jA7P >= c0363BmPeek.A01) {
                    this.A03.A5F(this.A05.pop().A00);
                    return true;
                }
            }
            if (this.A01 == 0) {
                long jA05 = this.A04.A05(bw, true, false, 4);
                if (jA05 == -2) {
                    jA05 = A01(bw);
                }
                if (jA05 == -1) {
                    return false;
                }
                this.A00 = (int) jA05;
                this.A01 = 1;
            }
            if (this.A01 == 1) {
                this.A02 = this.A04.A05(bw, false, true, 8);
                this.A01 = 2;
            }
            int iA6Z = this.A03.A6Z(this.A00);
            if (iA6Z != 0) {
                if (iA6Z == 1) {
                    long jA7P2 = bw.A7P();
                    this.A05.push(new C0363Bm(this.A00, jA7P2 + this.A02));
                    this.A03.AFO(this.A00, jA7P2, this.A02);
                    this.A01 = 0;
                    return true;
                }
                if (iA6Z == 2) {
                    long j = this.A02;
                    if (j <= 8) {
                        this.A03.A8a(this.A00, A02(bw, (int) j));
                        this.A01 = 0;
                        return true;
                    }
                    throw new C9Y(A03(41, 22, 116) + this.A02);
                }
                if (iA6Z == 3) {
                    long j2 = this.A02;
                    if (j2 <= 2147483647L) {
                        this.A03.AFW(this.A00, A04(bw, (int) j2));
                        this.A01 = 0;
                        return true;
                    }
                    throw new C9Y(A03(63, 21, 6) + this.A02);
                }
                if (iA6Z == 4) {
                    this.A03.A3s(this.A00, (int) this.A02, bw);
                    this.A01 = 0;
                    return true;
                }
                if (iA6Z == 5) {
                    long j3 = this.A02;
                    if (j3 == 4 || j3 == 8) {
                        InterfaceC0365Bp interfaceC0365Bp = this.A03;
                        int i = this.A00;
                        int type = (int) this.A02;
                        interfaceC0365Bp.A5T(i, A00(bw, type));
                        if (A08[7].charAt(2) != 'S') {
                            A08[2] = "x8X2xTnJq9Kheln0ABdW7PO8kghsREvE";
                            this.A01 = 0;
                            return true;
                        }
                        A08[4] = "mGqeeb15RRoJ11oGs7LhfnjQvY";
                        this.A01 = 0;
                        return true;
                    }
                    throw new C9Y(A03(21, 20, 43) + this.A02);
                }
                throw new C9Y(A03(0, 21, 11) + iA6Z);
            }
            int type2 = (int) this.A02;
            bw.AFJ(type2);
            this.A01 = 0;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0364Bn
    public final void reset() {
        this.A01 = 0;
        this.A05.clear();
        this.A04.A06();
    }
}
