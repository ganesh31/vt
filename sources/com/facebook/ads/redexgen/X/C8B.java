package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.dto.AdCookieData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.8B, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C8B {
    public static byte[] A0F;
    public static final AdPlacementType A0G;
    public static final String A0H;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public AdPlacementType A0B;
    public boolean A0D;
    public List<AdCookieData> A0C = null;
    public final long A0E = System.currentTimeMillis();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8B(java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C8B.<init>(java.util.Map):void");
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0F = new byte[]{Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECTF, 1, 29, 16, 18, 20, 28, 20, 31, 5, Ev3Constants.Opcode.RL32, 25, 20, 24, 22, 25, 5, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL8, 39, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.MOVEF_32, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ8, 35, Ev3Constants.Opcode.MOVE16_8, 32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, 14, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, 23, 26, 19, 6, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT32};
    }

    static {
        A02();
        A0H = C8B.class.getSimpleName();
        A0G = AdPlacementType.UNKNOWN;
    }

    public static C8B A00(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, String.valueOf(jSONObject.opt(next)));
        }
        return new C8B(map);
    }

    public final int A03() {
        return this.A02 * 1000;
    }

    public final int A04() {
        return this.A03;
    }

    public final int A05() {
        return this.A06;
    }

    public final int A06() {
        return this.A07;
    }

    public final int A07() {
        return this.A08;
    }

    public final int A08() {
        return this.A09;
    }

    public final int A09() {
        return this.A0A;
    }

    public final long A0A() {
        return this.A04 * 1000;
    }

    public final long A0B() {
        return this.A05 * 1000;
    }

    public final long A0C() {
        return this.A0E;
    }

    public final AdPlacementType A0D() {
        return this.A0B;
    }

    public final boolean A0E() {
        return this.A0D;
    }
}
