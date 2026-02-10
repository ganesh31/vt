package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WM extends AbstractC0361Bj {
    public static byte[] A05;
    public static String[] A06 = {"S6oix22WW3XrOL6PgcbxfAkEtHdPkPhf", "4OWz7hl1Zq8qyI8tM", "clV1g7mDIxTidmwZ1CuuG8s1lTi1VXAM", "4pPGx9", "ltKNubnfMHDxlo41G", "61sVTIAUswj0oFXzD6", "V6Pb0wOPN8cWCdQmqK9dHxyDUr6EkDd0", "qXRSabgl4tCI0bSRqPqCbhaUnodlSpfB"};
    public int A00;
    public int A01;
    public boolean A02;
    public final C0492Hc A03;
    public final C0492Hc A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_16, 127, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, 43, Ev3Constants.Opcode.MOVE8_16, 39, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVE8_32};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC0361Bj
    public final void A0B(C0492Hc c0492Hc, long j) throws C9Y {
        int iA0E = c0492Hc.A0E();
        long jA09 = j + (c0492Hc.A09() * 1000);
        if (iA0E == 0 && !this.A02) {
            C0492Hc c0492Hc2 = new C0492Hc(new byte[c0492Hc.A04()]);
            c0492Hc.A0c(c0492Hc2.A00, 0, c0492Hc.A04());
            C0510Hu c0510HuA00 = C0510Hu.A00(c0492Hc2);
            this.A01 = c0510HuA00.A02;
            super.A00.A5X(Format.A03(null, A00(28, 9, 110), null, -1, -1, c0510HuA00.A03, c0510HuA00.A01, -1.0f, c0510HuA00.A04, -1, c0510HuA00.A00, null));
            this.A02 = true;
            return;
        }
        if (iA0E == 1 && this.A02) {
            byte[] bArr = this.A03.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i = 4 - this.A01;
            int i2 = 0;
            while (c0492Hc.A04() > 0) {
                c0492Hc.A0c(this.A03.A00, i, this.A01);
                this.A03.A0Y(0);
                int iA0H = this.A03.A0H();
                this.A04.A0Y(0);
                super.A00.AEX(this.A04, 4);
                super.A00.AEX(c0492Hc, iA0H);
                i2 = i2 + 4 + iA0H;
            }
            super.A00.AEY(jA09, this.A00 != 1 ? 0 : 1, i2, 0, null);
        }
    }

    static {
        A01();
    }

    public WM(InterfaceC0360Bh interfaceC0360Bh) {
        super(interfaceC0360Bh);
        this.A04 = new C0492Hc(HY.A03);
        this.A03 = new C0492Hc(4);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0361Bj
    public final boolean A0C(C0492Hc c0492Hc) throws WN {
        int frameType = c0492Hc.A0E();
        int header = frameType >> 4;
        int i = header & 15;
        int i2 = frameType & 15;
        if (i2 == 7) {
            this.A00 = i;
            if (A06[2].charAt(25) == 118) {
                throw new RuntimeException();
            }
            A06[5] = "9goNtADcrLhK1amHV7";
            return i != 5;
        }
        throw new WN(A00(0, 28, 46) + i2);
    }
}
