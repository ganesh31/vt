package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class W0 implements BV {
    public static byte[] A03;
    public static final BY A04;
    public BX A00;
    public CR A01;
    public boolean A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.TIMER_READ_US, -110, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.CP_LT32, -102, -107, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP3, -102, Ev3Constants.Opcode.BP3, -104, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.TIMER_READ_US, -108, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READ_US, -102, -103, -102, -104, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.CP_LT32, -102, -97, -106, Ev3Constants.Opcode.BP3};
    }

    static {
        A02();
        A04 = new W1();
    }

    public static C0492Hc A00(C0492Hc c0492Hc) {
        c0492Hc.A0Y(0);
        return c0492Hc;
    }

    private boolean A03(BW bw) throws InterruptedException, IOException {
        CN cn2 = new CN();
        if (!cn2.A03(bw, true) || (cn2.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(cn2.A00, 8);
        C0492Hc c0492Hc = new C0492Hc(length);
        bw.ADP(c0492Hc.A00, 0, length);
        if (W2.A04(A00(c0492Hc))) {
            this.A01 = new W2();
        } else if (C0865Vx.A06(A00(c0492Hc))) {
            this.A01 = new C0865Vx();
        } else {
            if (!C0867Vz.A04(A00(c0492Hc))) {
                return false;
            }
            this.A01 = new C0867Vz();
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A00 = bx;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0355Bc c0355Bc) throws InterruptedException, IOException {
        if (this.A01 == null) {
            if (A03(bw)) {
                bw.AES();
            } else {
                throw new C9Y(A01(0, 34, 1));
            }
        }
        if (!this.A02) {
            InterfaceC0360Bh interfaceC0360BhAFc = this.A00.AFc(0, 1);
            this.A00.A5G();
            this.A01.A06(this.A00, interfaceC0360BhAFc);
            this.A02 = true;
        }
        return this.A01.A02(bw, c0355Bc);
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j, long j2) {
        CR cr = this.A01;
        if (cr != null) {
            cr.A05(j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        try {
            return A03(bw);
        } catch (C9Y unused) {
            return false;
        }
    }
}
