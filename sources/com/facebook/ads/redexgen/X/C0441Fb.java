package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Fb, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0441Fb {
    public static byte[] A00;
    public static String[] A01 = {"UAa0Z", "y84zlLC7EVblAi9s6IjzDwtWlv", "hWSmc3nAoC6lO20JdXQ8UQAJh4", "HAxIJdFwG2BHjJ6kBVBijNmfixc4v4eM", "sMFPtSIIwmEBUNkX5nfAspCddytOxG7k", "XuEZcwrwjFPAmN9wFCdffjeuCf3K5K0k", "0bJFkLVdjL4ExnLkyIfxNw93FYOhEgu9", "GtmYUKm65Uny9K5bn1TkELKUpeSnjSJ3"};
    public static final int A02;
    public static final int A03;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE32_8, 30, 26, Ev3Constants.Opcode.RL32, 15, 18, 23, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ8, 31, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, 31, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ16, 31, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, 31, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, 31, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQF, 31, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTF, 17};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 21 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A03(long j, C0492Hc c0492Hc, InterfaceC0360Bh[] interfaceC0360BhArr) {
        while (c0492Hc.A04() > 1) {
            int iA00 = A00(c0492Hc);
            int iA002 = A00(c0492Hc);
            int iA06 = c0492Hc.A06();
            if (A01[3].charAt(16) != 'B') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "sJRWMhzWyXWsYNwcYdMxu9waYeZJW4nD";
            strArr[5] = "JDck5DNLGL8VXNpOftdo1S17ghv9bSuy";
            int iA07 = iA06 + iA002;
            if (iA002 == -1 || iA002 > c0492Hc.A04()) {
                Log.w(A01(0, 7, 76), A01(15, 45, 8));
                iA07 = c0492Hc.A07();
            } else if (iA00 == 4 && iA002 >= 8) {
                int iA0E = c0492Hc.A0E();
                int iA0I = c0492Hc.A0I();
                int iA08 = iA0I == 49 ? c0492Hc.A08() : 0;
                int iA0E2 = c0492Hc.A0E();
                if (iA0I == 47) {
                    c0492Hc.A0Z(1);
                }
                boolean z = iA0E == 181 && (iA0I == 49 || iA0I == 47) && iA0E2 == 3;
                if (iA0I == 49) {
                    z &= iA08 == A03 || iA08 == A02;
                }
                if (z) {
                    int iA0E3 = c0492Hc.A0E() & 31;
                    c0492Hc.A0Z(1);
                    int i = iA0E3 * 3;
                    int iA062 = c0492Hc.A06();
                    for (InterfaceC0360Bh interfaceC0360Bh : interfaceC0360BhArr) {
                        c0492Hc.A0Y(iA062);
                        interfaceC0360Bh.AEX(c0492Hc, i);
                        interfaceC0360Bh.AEY(j, 1, i, 0, null);
                    }
                }
            }
            c0492Hc.A0Y(iA07);
        }
    }

    static {
        A02();
        A03 = C0508Hs.A08(A01(11, 4, 88));
        A02 = C0508Hs.A08(A01(7, 4, 86));
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0005 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A00(com.facebook.ads.redexgen.X.C0492Hc r3) {
        /*
            r2 = 0
        L1:
            int r0 = r3.A04()
            if (r0 != 0) goto L1a
            r3 = -1
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C0441Fb.A01
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 5
            if (r1 == r0) goto L24
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L1a:
            int r1 = r3.A0E()
            int r2 = r2 + r1
            r0 = 255(0xff, float:3.57E-43)
            if (r1 == r0) goto L1
            return r2
        L24:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0441Fb.A01
            java.lang.String r1 = "XY7JbweA6fzPXsut6MPl2wkiFN"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "9Cope1RtGoIRUkWui2tRq11YR8"
            r0 = 1
            r2[r0] = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0441Fb.A00(com.facebook.ads.redexgen.X.Hc):int");
    }
}
