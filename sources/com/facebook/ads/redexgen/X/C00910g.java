package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C00910g {
    public static byte[] A00;
    public static final String A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 21
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.AbstractC00900f A01(com.facebook.ads.redexgen.X.C0896Xc r14, com.facebook.ads.redexgen.X.InterfaceC0514Ia r15, java.lang.String r16, @androidx.annotation.Nullable android.net.Uri r17, java.util.Map<java.lang.String, java.lang.String> r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C00910g.A01(com.facebook.ads.redexgen.X.Xc, com.facebook.ads.redexgen.X.Ia, java.lang.String, android.net.Uri, java.util.Map, boolean, boolean):com.facebook.ads.redexgen.X.0f");
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, 26, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, 26, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECTF, 26, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, 26, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, 26, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, 26, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, 20, 19, 22, 3, 22, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQ16, 27, 10, 24, 24, 31, 3, 25, 4, 30, 12, 3, 39, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.XOR32, 26, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR16};
    }

    static {
        A03();
        A01 = C00910g.class.getSimpleName();
    }

    @Nullable
    public static AbstractC00900f A00(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, String str, @Nullable Uri uri, Map<String, String> extraData) {
        return A01(c0896Xc, interfaceC0514Ia, str, uri, extraData, true, false);
    }

    public static boolean A04(String str) {
        return A02(82, 5, 117).equalsIgnoreCase(str) || A02(55, 9, 15).equalsIgnoreCase(str);
    }
}
