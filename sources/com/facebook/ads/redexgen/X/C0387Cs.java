package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Cs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0387Cs {
    public static byte[] A00;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static VW A00(BW bw) throws InterruptedException, IOException {
        HD.A01(bw);
        C0492Hc c0492Hc = new C0492Hc(16);
        if (C0386Cr.A00(bw, c0492Hc).A00 != C0508Hs.A08(A01(111, 4, 112))) {
            return null;
        }
        int iA02 = 4;
        bw.ADP(c0492Hc.A00, 0, 4);
        c0492Hc.A0Y(0);
        int iA08 = c0492Hc.A08();
        int iA082 = C0508Hs.A08(A01(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 4, 13));
        String strA01 = A01(199, 15, 13);
        if (iA08 != iA082) {
            Log.e(strA01, A01(115, 25, 27) + iA08);
            return null;
        }
        C0386Cr c0386CrA00 = C0386Cr.A00(bw, c0492Hc);
        while (c0386CrA00.A00 != C0508Hs.A08(A01(218, 4, 32))) {
            bw.A3L((int) c0386CrA00.A01);
            c0386CrA00 = C0386Cr.A00(bw, c0492Hc);
        }
        HD.A04(c0386CrA00.A01 >= 16);
        bw.ADP(c0492Hc.A00, 0, 16);
        c0492Hc.A0Y(0);
        int iA0C = c0492Hc.A0C();
        int iA0C2 = c0492Hc.A0C();
        int iA0B = c0492Hc.A0B();
        int iA0B2 = c0492Hc.A0B();
        int iA0C3 = c0492Hc.A0C();
        int iA0C4 = c0492Hc.A0C();
        int i = (iA0C2 * iA0C4) / 8;
        if (iA0C3 != i) {
            throw new C9Y(A01(57, 26, 48) + i + A01(10, 7, 62) + iA0C3);
        }
        if (iA0C == 1) {
            iA02 = C0508Hs.A02(iA0C4);
        } else if (iA0C != 3) {
            if (iA0C != 65534) {
                Log.e(strA01, A01(166, 29, 30) + iA0C);
                return null;
            }
            iA02 = C0508Hs.A02(iA0C4);
        } else if (iA0C4 != 32) {
            iA02 = 0;
        }
        if (iA02 != 0) {
            bw.A3L(((int) c0386CrA00.A01) - 16);
            return new VW(iA0C2, iA0B, iA0B2, iA0C3, iA0C4, iA02);
        }
        Log.e(strA01, A01(140, 26, 101) + iA0C4 + A01(0, 10, 35) + iA0C);
        return null;
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{39, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, 39, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, 39, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ32, 32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQF, 24, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTF, 24, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, 24, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, 24, 16, Ev3Constants.Opcode.CP_LT32, 10, 127, Ev3Constants.Opcode.JR_GTEQ32, 19, 17, 24, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, 24, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, 3, 24, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, 2, 24, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, 127, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT16, 14, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR, 14, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ8, 14, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, 20, 14, 6, 29, 18, 18, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, 31, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ16, 31, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTF, 5, 31, 20, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 22, 0, 23, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, 26, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ8, 26, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, 26, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECTF, 0, 26, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQF, 10, 15, 26, 15, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.AND8};
    }

    public static void A03(BW bw, VW vw) throws InterruptedException, IOException {
        HD.A01(bw);
        HD.A01(vw);
        bw.AES();
        C0492Hc c0492Hc = new C0492Hc(8);
        C0386Cr c0386CrA00 = C0386Cr.A00(bw, c0492Hc);
        while (c0386CrA00.A00 != C0508Hs.A08(A01(214, 4, 74))) {
            Log.w(A01(199, 15, 13), A01(83, 28, 10) + c0386CrA00.A00);
            long j = c0386CrA00.A01 + 8;
            if (c0386CrA00.A00 == C0508Hs.A08(A01(111, 4, 112))) {
                j = 12;
            }
            if (j <= 2147483647L) {
                bw.AFJ((int) j);
                c0386CrA00 = C0386Cr.A00(bw, c0492Hc);
            } else {
                throw new C9Y(A01(17, 40, 28) + c0386CrA00.A00);
            }
        }
        bw.AFJ(8);
        vw.A06(bw.A7P(), c0386CrA00.A01);
    }
}
