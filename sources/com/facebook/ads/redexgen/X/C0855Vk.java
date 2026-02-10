package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Vk, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0855Vk implements InterfaceC0373Cb {
    public static byte[] A06;
    public static String[] A07 = {"3GVDuA8wFVUyMgpUpbIewfrR9H99KrEk", "JlICi14zqaUcthBIG11pWTw91wh2yVCw", "SCc1nWfYKQsHAUfYf8T5wZndFViKre8j", "glAeXwJzdtWksZ9B0aFClAzpFAfPstjY", "", "MoUOfVVsEVomZ5Pq9PB", "UtG2kZW99inEJ5Gw9pPEuhVI3SuCWANI", "WpnQHVSEOc3lam6iocwMhSGypVEKzNDF"};
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC0360Bh A03;
    public boolean A04;
    public final C0492Hc A05 = new C0492Hc(10);

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[3].charAt(3) == 'p') {
                throw new RuntimeException();
            }
            A07[3] = "8BWuaIrledIbOr1Vvmzlm7GxjPqtlOKX";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 54);
            i4++;
        }
    }

    public static void A01() {
        A06 = new byte[]{Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ32, 29, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, 29, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, 14, 29, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ32, 22, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_EQ8, 13, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, 43, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND32, 35, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LT16, 35, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GTEQ16};
    }

    static {
        A01();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0078, code lost:
    
        if (51 != r6) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
    
        if (51 != r6) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b8, code lost:
    
        r8.A05.A0Z(3);
        r8.A01 = r8.A05.A0D() + 10;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A4B(com.facebook.ads.redexgen.X.C0492Hc r9) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0855Vk.A4B(com.facebook.ads.redexgen.X.Hc):void");
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4Y(BX bx, C0384Cp c0384Cp) {
        c0384Cp.A05();
        this.A03 = bx.AFc(c0384Cp.A03(), 4);
        this.A03.A5X(Format.A0B(c0384Cp.A04(), A00(35, 15, 124), null, -1, null));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADM() {
        int i;
        if (!this.A04 || (i = this.A01) == 0 || this.A00 != i) {
            return;
        }
        this.A03.AEY(this.A02, 1, i, 0, null);
        this.A04 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADN(long j, boolean z) {
        if (!z) {
            return;
        }
        this.A04 = true;
        this.A02 = j;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void AEb() {
        this.A04 = false;
    }
}
