package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Vd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0848Vd implements InterfaceC0379Cj {
    public static byte[] A03;
    public InterfaceC0360Bh A00;
    public C0504Ho A01;
    public boolean A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, 20, Ev3Constants.Opcode.JR_NAN, 22, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT32, 8, 14};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0379Cj
    public final void A4B(C0492Hc c0492Hc) {
        if (!this.A02) {
            if (this.A01.A05() == -9223372036854775807L) {
                return;
            }
            this.A00.A5X(Format.A02(null, A00(0, 20, 99), this.A01.A05()));
            this.A02 = true;
        }
        int iA04 = c0492Hc.A04();
        this.A00.AEX(c0492Hc, iA04);
        this.A00.AEY(this.A01.A04(), 1, iA04, 0, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0379Cj
    public final void A8X(C0504Ho c0504Ho, BX bx, C0384Cp c0384Cp) {
        this.A01 = c0504Ho;
        c0384Cp.A05();
        this.A00 = bx.AFc(c0384Cp.A03(), 4);
        this.A00.A5X(Format.A0B(c0384Cp.A04(), A00(0, 20, 99), null, -1, null));
    }
}
