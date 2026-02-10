package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class VX implements BV {
    public static byte[] A05;
    public static String[] A06 = {"4UYaWsXN1cGpTlRGsO1EVWVYv3mJMVWU", "hbK8JAe0mxfaYRX1PJWZwY", "A0tXjRJ", "osk77A0r9", "0YYQ7Ec", "0ahCLR5uyRlwKx93emwBc8GJDT750HRT", "YIO", "F1mMZvBQ8EiEftVGCLgPL0zcj9avMacR"};
    public static final BY A07;
    public int A00;
    public int A01;
    public BX A02;
    public InterfaceC0360Bh A03;
    public VW A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, 0, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, 0, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT8, 0, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, 0, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, 14, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_TRUE, 2, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_GT32};
    }

    static {
        A01();
        A07 = new VY();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A02 = bx;
        this.A03 = bx.AFc(0, 1);
        this.A04 = null;
        bx.A5G();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0355Bc c0355Bc) throws InterruptedException, IOException {
        if (this.A04 == null) {
            this.A04 = C0387Cs.A00(bw);
            VW vw = this.A04;
            if (vw != null) {
                this.A03.A5X(Format.A06(null, A00(39, 9, 113), null, vw.A00(), 32768, this.A04.A03(), this.A04.A04(), this.A04.A02(), null, null, 0, null));
                this.A00 = this.A04.A01();
            } else {
                throw new C9Y(A00(0, 39, 126));
            }
        }
        VW vw2 = this.A04;
        if (A06[0].charAt(24) != 'v') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "XBd";
        strArr[3] = "hS3DTCCH9";
        if (!vw2.A07()) {
            C0387Cs.A03(bw, this.A04);
            this.A02.AEd(this.A04);
        }
        int iAEW = this.A03.AEW(bw, 32768 - this.A01, true);
        if (iAEW != -1) {
            this.A01 += iAEW;
        }
        int i = this.A01 / this.A00;
        if (i > 0) {
            long jA05 = this.A04.A05(bw.A7P() - this.A01);
            int i2 = this.A00 * i;
            this.A01 -= i2;
            this.A03.AEY(jA05, 1, i2, this.A01, null);
        }
        return iAEW == -1 ? -1 : 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j, long j2) {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return C0387Cs.A00(bw) != null;
    }
}
