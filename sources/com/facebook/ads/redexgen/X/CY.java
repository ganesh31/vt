package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class CY {
    public static byte[] A00;
    public static String[] A01 = {"7VlHbmI4sHauhoCWaFlUZM9mZRV70mzp", "LqGkn09UNvdqUAgssIpSCyoRJ1iI6QKK", "ZmFU8Mfu7g0bs6JKYNiQ5l9NQyV6", "IM1BduvbFOrOx4pkelis2wS2axXVXfJJ", "7P5Q", "68Q2Pgf", "FTYWHoYlDOl1N68V4e618z2hAoSaWMYg", "QxGNaBvq4MkZwy6AnQRq9NbnhINTK41p"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static CX A04(C0492Hc c0492Hc) throws C9Y {
        A0A(1, c0492Hc, false);
        long jA0K = c0492Hc.A0K();
        int iA0E = c0492Hc.A0E();
        long jA0K2 = c0492Hc.A0K();
        int iA0A = c0492Hc.A0A();
        int iA0A2 = c0492Hc.A0A();
        int iA0A3 = c0492Hc.A0A();
        int iA0E2 = c0492Hc.A0E();
        return new CX(jA0K, iA0E, jA0K2, iA0A, iA0A2, iA0A3, (int) Math.pow(2.0d, iA0E2 & 15), (int) Math.pow(2.0d, (iA0E2 & 240) >> 4), (c0492Hc.A0E() & 1) > 0, Arrays.copyOf(c0492Hc.A00, c0492Hc.A07()));
    }

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, 28, 1, 9, 28, 26, 13, 28, 29, Ev3Constants.Opcode.CP_GTEQ16, 26, 17, 24, 11, 24, 26, 13, 28, 11, 10, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECT32, 15, 22, 11, 27, 16, 10, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, 18, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, 18, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ16, 18, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT16, 18, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, 18, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQ32, 18, Ev3Constants.Opcode.JR_GT16, 2, Ev3Constants.Opcode.CP_GT32, 7, 4, 30, 18, 2, Ev3Constants.Opcode.CP_GT32, 6, 1, 30, 18, 2, Ev3Constants.Opcode.CP_GT32, 6, 0, Ev3Constants.Opcode.JR_EQF, 18, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, 18, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, 11, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ16, 11, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, 11, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, 0, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT16, 0, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQ32, 0, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ32, 0, 17, 0, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ8, 0, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT16, 26, 0, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_16, 35, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_8, 35, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_32, 35, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, 39, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, 35, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR32, 16, 19, 19, 23, 9, 12, Ev3Constants.Opcode.SELECT8, 8, 5, 12, 25, Ev3Constants.Opcode.SELECT8, 27, 14, 25, 29, 8, 25, 14, Ev3Constants.Opcode.SELECT8, 8, 20, 29, 18, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECT8, 18, 19, 8, Ev3Constants.Opcode.SELECT8, 24, 25, 31, 19, 24, 29, 30, 16, 25, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, 13, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTF, 13, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GT8, 13, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_NAN, 13, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT32, 13, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, 13, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, 13, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, 32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ32, 32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ32, 32, Ev3Constants.Opcode.MOVE8_32, 32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQF, 32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, 32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, 6, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ32, 6, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTEQ8, 28, 6};
        if (A01[2].length() != 28) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "mgdhOJqoKNbrHZTmAlzuBC741swozh2A";
        strArr[0] = "We2DdWBOrlseFOiGq0myNglhwb5nF2sN";
    }

    static {
        A06();
    }

    public static int A00(int i) {
        int val = 0;
        while (i > 0) {
            val++;
            i >>>= 1;
        }
        return val;
    }

    public static long A01(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bf, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c1, code lost:
    
        if (r12 == 1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c3, code lost:
    
        if (r12 != r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        r14.A03(32);
        r14.A03(32);
        r4 = r14.A02(4) + 1;
        r14.A03(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d5, code lost:
    
        if (r12 != 1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d7, code lost:
    
        if (r9 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d9, code lost:
    
        r0 = A01(r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
    
        r0 = (int) (r4 * r0);
        r14.A03(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
    
        return new com.facebook.ads.redexgen.X.CU(r9, r10, r11, r12, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00eb, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
    
        r0 = r10 * r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f3, code lost:
    
        if (r12 <= 2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0114, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A05(228, 42, 126) + r12);
     */
    /* JADX WARN: Incorrect condition in loop: B:25:0x0083 */
    /* JADX WARN: Incorrect condition in loop: B:8:0x0025 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.CU A02(com.facebook.ads.redexgen.X.CS r14) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.CY.A02(com.facebook.ads.redexgen.X.CS):com.facebook.ads.redexgen.X.CU");
    }

    public static CV A03(C0492Hc c0492Hc) throws C9Y {
        A0A(3, c0492Hc, false);
        int length = (int) c0492Hc.A0K();
        String strA0S = c0492Hc.A0S(length);
        int length2 = strA0S.length();
        int i = 7 + 4 + length2;
        long jA0K = c0492Hc.A0K();
        int length3 = (int) jA0K;
        String[] strArr = new String[length3];
        int i2 = i + 4;
        int i3 = 0;
        while (true) {
            long j = i3;
            if (A01[3].charAt(18) != 'i') {
                throw new RuntimeException();
            }
            A01[5] = "ziwCMa4";
            if (j < jA0K) {
                int length4 = (int) c0492Hc.A0K();
                strArr[i3] = c0492Hc.A0S(length4);
                int length5 = strArr[i3].length();
                i2 = i2 + 4 + length5;
                i3++;
            } else {
                int length6 = c0492Hc.A0E();
                if ((length6 & 1) != 0) {
                    return new CV(strA0S, strArr, i2 + 1);
                }
                String vendor = A05(198, 30, 84);
                throw new C9Y(vendor);
            }
        }
    }

    public static void A07(int i, CS cs) throws C9Y {
        int j;
        int iA02 = cs.A02(6) + 1;
        for (int i2 = 0; i2 < iA02; i2++) {
            int iA022 = cs.A02(16);
            if (iA022 != 0) {
                Log.e(A05(0, 10, 32), A05(270, 41, 7) + iA022);
            } else {
                if (cs.A04()) {
                    j = cs.A02(4) + 1;
                } else {
                    j = 1;
                }
                if (cs.A04()) {
                    int i3 = cs.A02(8);
                    int i4 = i3 + 1;
                    for (int i5 = 0; i5 < i4; i5++) {
                        int mappingsCount = i - 1;
                        cs.A03(A00(mappingsCount));
                        int mappingsCount2 = i - 1;
                        cs.A03(A00(mappingsCount2));
                    }
                }
                int mappingsCount3 = cs.A02(2);
                if (mappingsCount3 == 0) {
                    if (j > 1) {
                        for (int i6 = 0; i6 < i; i6++) {
                            cs.A03(4);
                            String[] strArr = A01;
                            String str = strArr[6];
                            String str2 = strArr[0];
                            int iCharAt = str.charAt(31);
                            int mappingsCount4 = str2.charAt(31);
                            if (iCharAt == mappingsCount4) {
                                throw new RuntimeException();
                            }
                            String[] strArr2 = A01;
                            strArr2[6] = "Wlyx46da0LhUJCMQF7d9pJYsMbXYpIdM";
                            strArr2[0] = "HglI0wxUFDuveiNJ2qiTiY5BYhneBiG1";
                        }
                    }
                    for (int mappingsCount5 = 0; mappingsCount5 < j; mappingsCount5++) {
                        cs.A03(8);
                        cs.A03(8);
                        cs.A03(8);
                    }
                } else {
                    throw new C9Y(A05(ErrorMessages.ERROR_NXT_INVALID_FILE_NAME, 58, 29));
                }
            }
        }
    }

    public static void A08(CS cs) throws C9Y {
        int iA02 = cs.A02(6) + 1;
        for (int j = 0; j < iA02; j++) {
            int iA022 = cs.A02(16);
            if (iA022 == 0) {
                cs.A03(8);
                cs.A03(16);
                cs.A03(16);
                cs.A03(6);
                cs.A03(8);
                int floorCount = cs.A02(4);
                int floorCount2 = floorCount + 1;
                for (int i = 0; i < floorCount2; i++) {
                    cs.A03(8);
                }
            } else {
                if (iA022 != 1) {
                    throw new C9Y(A05(114, 41, 34) + iA022);
                }
                int j2 = cs.A02(5);
                int i2 = -1;
                int[] classDimensions = new int[j2];
                for (int floorCount3 = 0; floorCount3 < j2; floorCount3++) {
                    classDimensions[floorCount3] = cs.A02(4);
                    if (classDimensions[floorCount3] > i2) {
                        i2 = classDimensions[floorCount3];
                    }
                }
                int[] iArr = new int[i2 + 1];
                for (int partitions = 0; partitions < iArr.length; partitions++) {
                    iArr[partitions] = cs.A02(3) + 1;
                    int iA023 = cs.A02(2);
                    if (iA023 > 0) {
                        cs.A03(8);
                    }
                    for (int floorCount4 = 0; floorCount4 < (1 << iA023); floorCount4++) {
                        cs.A03(8);
                    }
                }
                cs.A03(2);
                int partitions2 = cs.A02(4);
                int i3 = 0;
                int floorCount5 = 0;
                for (int i4 = 0; i4 < j2; i4++) {
                    i3 += iArr[classDimensions[i4]];
                    while (floorCount5 < i3) {
                        cs.A03(partitions2);
                        floorCount5++;
                    }
                }
            }
        }
    }

    public static void A09(CS cs) throws C9Y {
        int iA02 = cs.A02(6) + 1;
        for (int i = 0; i < iA02; i++) {
            int residueCount = cs.A02(16);
            if (residueCount <= 2) {
                cs.A03(24);
                cs.A03(24);
                cs.A03(24);
                int iA022 = cs.A02(6) + 1;
                cs.A03(8);
                int[] iArr = new int[iA022];
                for (int i2 = 0; i2 < iA022; i2++) {
                    int iA023 = 0;
                    int residueCount2 = cs.A02(3);
                    if (cs.A04()) {
                        iA023 = cs.A02(5);
                    }
                    iArr[i2] = (iA023 * 8) + residueCount2;
                }
                for (int i3 = 0; i3 < iA022; i3++) {
                    for (int i4 = 0; i4 < 8; i4++) {
                        int residueCount3 = iArr[i3];
                        if ((residueCount3 & (1 << i4)) != 0) {
                            cs.A03(8);
                        }
                    }
                }
            } else {
                throw new C9Y(A05(363, 43, 2));
            }
        }
    }

    public static boolean A0A(int i, C0492Hc c0492Hc, boolean z) throws C9Y {
        if (c0492Hc.A04() < 7) {
            if (z) {
                return false;
            }
            throw new C9Y(A05(464, 18, 36) + c0492Hc.A04());
        }
        if (c0492Hc.A0E() != i) {
            if (z) {
                return false;
            }
            throw new C9Y(A05(93, 21, 41) + Integer.toHexString(i));
        }
        if (c0492Hc.A0E() != 118 || c0492Hc.A0E() != 111 || c0492Hc.A0E() != 114 || c0492Hc.A0E() != 98 || c0492Hc.A0E() != 105 || c0492Hc.A0E() != 115) {
            if (z) {
                return false;
            }
            throw new C9Y(A05(10, 28, 123));
        }
        return true;
    }

    public static CW[] A0B(CS cs) {
        int iA02 = cs.A02(6) + 1;
        CW[] cwArr = new CW[iA02];
        for (int windowType = 0; windowType < iA02; windowType++) {
            boolean zA04 = cs.A04();
            int iA022 = cs.A02(16);
            int i = cs.A02(16);
            cwArr[windowType] = new CW(zA04, iA022, i, cs.A02(8));
        }
        return cwArr;
    }

    public static CW[] A0C(C0492Hc c0492Hc, int i) throws C9Y {
        A0A(5, c0492Hc, false);
        int iA0E = c0492Hc.A0E() + 1;
        CS cs = new CS(c0492Hc.A00);
        int numberOfBooks = c0492Hc.A06();
        cs.A03(numberOfBooks * 8);
        for (int numberOfBooks2 = 0; numberOfBooks2 < iA0E; numberOfBooks2++) {
            A02(cs);
        }
        int numberOfBooks3 = cs.A02(6);
        int timeCount = numberOfBooks3 + 1;
        for (int i2 = 0; i2 < timeCount; i2++) {
            int numberOfBooks4 = cs.A02(16);
            if (numberOfBooks4 != 0) {
                throw new C9Y(A05(311, 52, 47));
            }
        }
        A08(cs);
        A09(cs);
        A07(i, cs);
        CW[] cwArrA0B = A0B(cs);
        if (cs.A04()) {
            return cwArrA0B;
        }
        throw new C9Y(A05(155, 43, 85));
    }
}
