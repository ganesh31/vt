package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Tz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0818Tz extends AbstractC00980o {
    public static byte[] A01;
    public final /* synthetic */ C0808Tp A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{23, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL32, -23, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, -23, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, -23, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_F, -23, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_F, -23, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, -9};
    }

    public C0818Tz(C0808Tp c0808Tp) {
        this.A00 = c0808Tp;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0B(C0976a7 c0976a7) {
        this.A00.A1T(c0976a7);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0C() {
        if (this.A00.A0G != null) {
            this.A00.A0G.AA4();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0F(InterfaceC00970n interfaceC00970n) {
        if (this.A00.A0A != null) {
            this.A00.A0A.A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00980o
    public final void A0G(JA ja) {
        this.A00.A11().A0E().A2b(LC.A01(this.A00.A00), ja.A03().getErrorCode(), ja.A04());
        if (this.A00.A0G != null) {
            this.A00.A0G.AAv(ja);
        }
    }
}
