package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class CF {
    public static byte[] A00;
    public static String[] A01 = {"bdaFL9zMZ", "I63pCoSBBbO7fDlHhIa7BrZ6Ava1cIF3", "x5nJfB3W8HSDeHix", "yyLZDQNtNFC811gZWNvs8tiPSoT", "kE4kWLsRx96QKHczqOKboI9lp", "rJUZcTDeN", "z735Hr0viTdtcy9jRTmcNapxWooAX9zU", "rl5X7GmnpjWHRCYLou0FtooQfFV"};
    public static final int[] A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[0].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A01[3] = "MWn";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 122);
            if (A01[7].length() == 12) {
                throw new RuntimeException();
            }
            A01[7] = "KMAr4";
            i4++;
        }
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.COM_SET, 8, Ev3Constants.Opcode.COM_GET, 2, 25, Ev3Constants.Opcode.CP_EQ16, 24, Ev3Constants.Opcode.CP_GT8, -8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, -5, 22, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, 25, Ev3Constants.Opcode.WRITEF, 3, 12, -20, 32, 43, -17, 14, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, 17, Ev3Constants.Opcode.COM_REMOVE, -67, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_GT8, 18, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_OPEN, -32, 4, 25, 6, Ev3Constants.Opcode.COM_SET, 19, -31, 35, Ev3Constants.Opcode.WRITE16, 27, 24, Ev3Constants.Opcode.XOR16, -28, 12, 26, 7, Ev3Constants.Opcode.COM_TEST, 23, Ev3Constants.Opcode.OR16, 29, -32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVEF_16, 1, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT8, 9, -9, 1, -3, Ev3Constants.Opcode.ARRAY_READ, 9, 19, 15, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, 14, 7, 7, 12, 24, 27, -33, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND32, -10, -7, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_SPEED};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A05(com.facebook.ads.redexgen.X.BW r16, boolean r17) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.CF.A05(com.facebook.ads.redexgen.X.BW, boolean):boolean");
    }

    static {
        A01();
        A02 = new int[]{C0508Hs.A08(A00(79, 4, 69)), C0508Hs.A08(A00(59, 4, 52)), C0508Hs.A08(A00(63, 4, 84)), C0508Hs.A08(A00(67, 4, 91)), C0508Hs.A08(A00(71, 4, 20)), C0508Hs.A08(A00(75, 4, 38)), C0508Hs.A08(A00(43, 4, 41)), C0508Hs.A08(A00(55, 4, 42)), C0508Hs.A08(A00(51, 4, 57)), C0508Hs.A08(A00(87, 4, 49)), C0508Hs.A08(A00(91, 4, 122)), C0508Hs.A08(A00(0, 4, 39)), C0508Hs.A08(A00(4, 4, 108)), C0508Hs.A08(A00(19, 4, 63)), C0508Hs.A08(A00(23, 4, 97)), C0508Hs.A08(A00(8, 4, 75)), C0508Hs.A08(A00(12, 4, 105)), C0508Hs.A08(A00(31, 4, 120)), C0508Hs.A08(A00(27, 4, 15)), C0508Hs.A08(A00(47, 4, 51)), C0508Hs.A08(A00(83, 4, 41)), C0508Hs.A08(A00(35, 4, 120)), C0508Hs.A08(A00(95, 4, 11)), C0508Hs.A08(A00(39, 4, 16))};
    }

    public static boolean A02(int i) {
        if ((i >>> 8) == C0508Hs.A08(A00(16, 3, 34))) {
            return true;
        }
        for (int i2 : A02) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean A03(BW bw) throws InterruptedException, IOException {
        return A05(bw, true);
    }

    public static boolean A04(BW bw) throws InterruptedException, IOException {
        return A05(bw, false);
    }
}
