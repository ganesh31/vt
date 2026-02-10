package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: assets/audience_network.dex */
public final class W8 implements BV {
    public static byte[] A0X;
    public static String[] A0Y = {"XdJWu", "FUlE3E4RGCFuY0n1jkLa4sDNStY", "LTfWg4MeBgD", "ea2mTe", "5aN4xnjUR54", "JRDUjTwIRED0cdRjG5ryaKaac6vLzQ8c", "s80pf3iUB", "VFz"};
    public static final BY A0Z;
    public static final int A0a;
    public static final Format A0b;
    public static final byte[] A0c;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public BX A0C;
    public C8 A0D;
    public C0492Hc A0E;
    public boolean A0F;
    public boolean A0G;
    public InterfaceC0360Bh[] A0H;
    public InterfaceC0360Bh[] A0I;
    public final int A0J;
    public final SparseArray<C8> A0K;

    @Nullable
    public final DrmInitData A0L;

    @Nullable
    public final InterfaceC0360Bh A0M;

    @Nullable
    public final CH A0N;
    public final C0492Hc A0O;
    public final C0492Hc A0P;
    public final C0492Hc A0Q;
    public final C0492Hc A0R;

    @Nullable
    public final C0504Ho A0S;
    public final ArrayDeque<WE> A0T;
    public final ArrayDeque<C7> A0U;
    public final List<Format> A0V;
    public final byte[] A0W;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 35 out of bounds for length 35
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A00(C8 c8, int i, long j, int i2, C0492Hc c0492Hc, int i3) {
        int iA0H;
        int i4 = i3;
        long j2 = j;
        c0492Hc.A0Y(8);
        int iA00 = AbstractC0369Bw.A00(c0492Hc.A08());
        CH ch = c8.A05;
        CJ cj = c8.A07;
        C2 c2 = cj.A07;
        cj.A0E[i] = c0492Hc.A0H();
        cj.A0G[i] = cj.A05;
        if ((iA00 & 1) != 0) {
            long[] jArr = cj.A0G;
            jArr[i] = jArr[i] + c0492Hc.A08();
        }
        boolean z = (iA00 & 4) != 0;
        int iA0H2 = c2.A01;
        if (z) {
            iA0H2 = c0492Hc.A0H();
        }
        boolean z2 = (iA00 & 256) != 0;
        boolean z3 = (iA00 & 512) != 0;
        boolean z4 = (iA00 & 1024) != 0;
        boolean z5 = (iA00 & 2048) != 0;
        long jA0F = 0;
        if (ch.A08 != null && ch.A08.length == 1 && ch.A08[0] == 0) {
            jA0F = C0508Hs.A0F(ch.A09[0], 1000L, ch.A06);
        }
        int[] iArr = cj.A0D;
        int[] iArr2 = cj.A0C;
        long[] jArr2 = cj.A0F;
        boolean[] zArr = cj.A0I;
        boolean z6 = ch.A03 == 2 && (i2 & 1) != 0;
        int i5 = i4 + cj.A0E[i];
        long j3 = ch.A06;
        if (i > 0) {
            j2 = cj.A06;
        }
        while (i4 < i5) {
            int iA0H3 = z2 ? c0492Hc.A0H() : c2.A00;
            if (z3) {
                iA0H = c0492Hc.A0H();
            } else {
                iA0H = c2.A03;
                if (A0Y[5].charAt(2) == 'C') {
                    throw new RuntimeException();
                }
                A0Y[6] = "dkwnFPd0";
            }
            int iA08 = (i4 == 0 && z) ? iA0H2 : z4 ? c0492Hc.A08() : c2.A01;
            if (z5) {
                iArr2[i4] = (int) ((c0492Hc.A08() * 1000) / j3);
            } else {
                iArr2[i4] = 0;
            }
            jArr2[i4] = C0508Hs.A0F(j2, 1000L, j3) - jA0F;
            iArr[i4] = iA0H;
            zArr[i4] = ((iA08 >> 16) & 1) == 0 && (!z6 || i4 == 0);
            j2 += iA0H3;
            i4++;
        }
        cj.A06 = j2;
        return i5;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Pair<Long, WZ> A04(C0492Hc c0492Hc, long j) throws C9Y {
        long jA0N;
        long jA0N2;
        c0492Hc.A0Y(8);
        int iA01 = AbstractC0369Bw.A01(c0492Hc.A08());
        c0492Hc.A0Z(4);
        long jA0M = c0492Hc.A0M();
        if (iA01 == 0) {
            jA0N = c0492Hc.A0M();
            jA0N2 = j + c0492Hc.A0M();
        } else {
            jA0N = c0492Hc.A0N();
            jA0N2 = j + c0492Hc.A0N();
        }
        long jA0F = C0508Hs.A0F(jA0N, 1000000L, jA0M);
        c0492Hc.A0Z(2);
        int iA0I = c0492Hc.A0I();
        int[] iArr = new int[iA0I];
        long[] jArr = new long[iA0I];
        long[] jArr2 = new long[iA0I];
        long[] jArr3 = new long[iA0I];
        long jA0F2 = jA0F;
        for (int i = 0; i < iA0I; i++) {
            int iA08 = c0492Hc.A08();
            if ((Integer.MIN_VALUE & iA08) != 0) {
                throw new C9Y(A0A(581, 28, 126));
            }
            long jA0M2 = c0492Hc.A0M();
            iArr[i] = Integer.MAX_VALUE & iA08;
            jArr[i] = jA0N2;
            jArr3[i] = jA0F2;
            jA0N += jA0M2;
            jA0F2 = C0508Hs.A0F(jA0N, 1000000L, jA0M);
            jArr2[i] = jA0F2 - jArr3[i];
            c0492Hc.A0Z(4);
            jA0N2 += iArr[i];
        }
        return Pair.create(Long.valueOf(jA0F), new WZ(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 12 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C8 A09(C0492Hc c0492Hc, SparseArray<C8> sparseArray) {
        c0492Hc.A0Y(8);
        int iA00 = AbstractC0369Bw.A00(c0492Hc.A08());
        C8 c8A08 = A08(sparseArray, c0492Hc.A08());
        if (c8A08 == null) {
            return null;
        }
        if ((iA00 & 1) != 0) {
            long jA0N = c0492Hc.A0N();
            c8A08.A07.A05 = jA0N;
            c8A08.A07.A04 = jA0N;
        }
        C2 c2 = c8A08.A04;
        c8A08.A07.A07 = new C2((iA00 & 2) != 0 ? c0492Hc.A0H() - 1 : c2.A02, (iA00 & 8) != 0 ? c0492Hc.A0H() : c2.A00, (iA00 & 16) != 0 ? c0492Hc.A0H() : c2.A03, (iA00 & 32) != 0 ? c0492Hc.A0H() : c2.A01);
        return c8A08;
    }

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0X, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0X = new byte[]{Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ32, 23, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NAN, 23, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, 23, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, 23, 22, 10, 23, 6, 23, 31, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQF, 30, 25, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTF, 18, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, 18, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, 18, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTEQ32, 18, 19, 15, 18, 3, 18, 26, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, 27, 28, Ev3Constants.Opcode.MOVE32_16, 13, 30, 24, 18, 26, 17, 11, 26, 27, Ev3Constants.Opcode.MOVE8_32, 15, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVE32_32, 7, 11, 13, 30, 28, 11, 16, 13, 0, Ev3Constants.Opcode.RL32, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, 32, 39, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GT16, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MOVE8_F, 26, 30, 25, Ev3Constants.Opcode.SELECTF, 30, 11, 16, 18, Ev3Constants.Opcode.SELECTF, 27, 26, 25, 22, 17, 26, 12, Ev3Constants.Opcode.SELECTF, 26, 7, 11, 26, 17, 27, 26, 27, Ev3Constants.Opcode.SELECTF, 30, 11, 16, 18, Ev3Constants.Opcode.SELECTF, 12, 22, 5, 26, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, 10, 17, 12, 10, 15, 15, 16, 13, 11, 26, 27, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, 30, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ32, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVEF_F, 22, 29, 20, 7, 27, Ev3Constants.Opcode.CP_NEQF, 30, 26, 0, 30, 18, 7, 16, 27, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQF, 15, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_EQ32, 16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, 43, 127, 43, Ev3Constants.Opcode.MOVE8_8, 127, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_F, 127, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, 127, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_32, 43, 127, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL8, 127, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, 43, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_TRUE, 5, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, 5, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, 5, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, 5, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_FALSE, 11, 14, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE16_32, 14, 12, 21, 21, 12, 11, 2, Ev3Constants.Opcode.CP_LT16, 4, 17, 10, 8, Ev3Constants.Opcode.CP_LT16, 18, 12, 17, 13, Ev3Constants.Opcode.CP_LT16, 9, 0, 11, 2, 17, 13, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ16, 16, 11, 22, 16, 21, 21, 10, 23, 17, 0, 1, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVEF_32, 5, 14, 19, 27, 14, 8, 31, 14, 15, Ev3Constants.Opcode.CP_GTF, 6, 4, 4, 29, Ev3Constants.Opcode.CP_GTF, 9, 4, 19, Ev3Constants.Opcode.CP_LT16, 13, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, 32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_GTEQ8, 43, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, 127, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE32_32, 13, 30, 5, 13, 14, 0, 9, Ev3Constants.Opcode.CP_EQ8, 0, 9, 2, 11, 24, 4, Ev3Constants.Opcode.CP_EQ8, 8, 9, 31, 15, 30, 5, 28, 24, 5, 3, 2, Ev3Constants.Opcode.CP_EQ8, 5, 2, Ev3Constants.Opcode.CP_EQ8, 31, 11, 28, 8, Ev3Constants.Opcode.CP_EQ8, 10, 3, 25, 2, 8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT8, 25, 2, 31, 25, 28, 28, 3, 30, 24, 9, 8, Ev3Constants.Opcode.CP_LT16, 31, 14, 14, 18, 23, 29, 31, 10, 23, 17, 16, Ev3Constants.Opcode.CP_NEQ16, 6, Ev3Constants.Opcode.CP_NEQF, 27, 19, 13, 25, 3, 21, 25, 23, 23, 8, 5, 4, 14, Ev3Constants.Opcode.CP_EQ32, 9, 4, 23, 2, 6, 25, 20, 21, 31, Ev3Constants.Opcode.SELECTF, 29, 0, Ev3Constants.Opcode.CP_LT8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0K(WE we) throws C9Y {
        HD.A06(this.A0N == null, A0A(532, 20, 12));
        DrmInitData drmInitDataA05 = this.A0L;
        if (drmInitDataA05 == null) {
            drmInitDataA05 = A05(we.A02);
        }
        WE weA06 = we.A06(AbstractC0369Bw.A0n);
        SparseArray<C2> sparseArray = new SparseArray<>();
        long jA01 = -9223372036854775807L;
        int size = weA06.A02.size();
        for (int i = 0; i < size; i++) {
            WD wd = weA06.A02.get(i);
            if (((AbstractC0369Bw) wd).A00 == AbstractC0369Bw.A1N) {
                Pair<Integer, C2> pairA03 = A03(wd.A00);
                sparseArray.put(((Integer) pairA03.first).intValue(), (C2) pairA03.second);
            } else if (((AbstractC0369Bw) wd).A00 == AbstractC0369Bw.A0g) {
                jA01 = A01(wd.A00);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = we.A01.size();
        for (int i2 = 0; i2 < size2; i2++) {
            WE we2 = we.A01.get(i2);
            if (((AbstractC0369Bw) we2).A00 == AbstractC0369Bw.A1M) {
                CH chA0C = C1.A0C(we2, we.A07(AbstractC0369Bw.A0o), jA01, drmInitDataA05, (this.A0J & 16) != 0, false);
                if (chA0C != null) {
                    sparseArray2.put(chA0C.A00, chA0C);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.A0K.size() != 0) {
            HD.A04(this.A0K.size() == size3);
            for (int i3 = 0; i3 < size3; i3++) {
                CH ch = (CH) sparseArray2.valueAt(i3);
                this.A0K.get(ch.A00).A07(ch, A06(sparseArray, ch.A00));
            }
            return;
        }
        for (int i4 = 0; i4 < size3; i4++) {
            CH ch2 = (CH) sparseArray2.valueAt(i4);
            C8 c8 = new C8(this.A0C.AFc(i4, ch2.A03));
            c8.A07(ch2, A06(sparseArray, ch2.A00));
            this.A0K.put(ch2.A00, c8);
            this.A08 = Math.max(this.A08, ch2.A04);
        }
        A0C();
        this.A0C.A5G();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0M(WE we, SparseArray<C8> sparseArray, int i, byte[] bArr) throws C9Y {
        C8 c8A09 = A09(we.A07(AbstractC0369Bw.A1J).A00, sparseArray);
        if (c8A09 == null) {
            return;
        }
        CJ cj = c8A09.A07;
        long jA02 = cj.A06;
        c8A09.A04();
        if (we.A07(AbstractC0369Bw.A1I) != null && (i & 2) == 0) {
            jA02 = A02(we.A07(AbstractC0369Bw.A1I).A00);
        }
        A0N(we, c8A09, jA02, i);
        CI ciA00 = c8A09.A05.A00(cj.A07.A02);
        WD wdA07 = we.A07(AbstractC0369Bw.A0v);
        if (wdA07 != null) {
            A0P(ciA00, wdA07.A00, cj);
        }
        WD wdA072 = we.A07(AbstractC0369Bw.A0u);
        if (wdA072 != null) {
            A0S(wdA072.A00, cj);
        }
        WD wdA073 = we.A07(AbstractC0369Bw.A11);
        if (wdA073 != null) {
            A0T(wdA073.A00, cj);
        }
        WD wdA074 = we.A07(AbstractC0369Bw.A0y);
        WD wdA075 = we.A07(AbstractC0369Bw.A12);
        if (wdA074 != null && wdA075 != null) {
            A0V(wdA074.A00, wdA075.A00, ciA00 != null ? ciA00.A02 : null, cj);
        }
        int size = we.A02.size();
        for (int i2 = 0; i2 < size; i2++) {
            WD wd = we.A02.get(i2);
            if (A0Y[7].length() != 3) {
                throw new RuntimeException();
            }
            A0Y[7] = "89j";
            WD wd2 = wd;
            if (((AbstractC0369Bw) wd2).A00 == AbstractC0369Bw.A1R) {
                A0U(wd2.A00, cj, bArr);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0P(CI ci, C0492Hc c0492Hc, CJ cj) throws C9Y {
        int i = ci.A00;
        c0492Hc.A0Y(8);
        if ((AbstractC0369Bw.A00(c0492Hc.A08()) & 1) == 1) {
            c0492Hc.A0Z(8);
        }
        int iA0E = c0492Hc.A0E();
        int iA0H = c0492Hc.A0H();
        if (iA0H != cj.A00) {
            throw new C9Y(A0A(290, 17, 20) + iA0H + A0A(0, 2, 62) + cj.A00);
        }
        int i2 = 0;
        if (iA0E == 0) {
            boolean[] zArr = cj.A0H;
            for (int i3 = 0; i3 < iA0H; i3++) {
                int iA0E2 = c0492Hc.A0E();
                i2 += iA0E2;
                zArr[i3] = iA0E2 > i;
            }
        } else {
            i2 = 0 + (iA0E * iA0H);
            Arrays.fill(cj.A0H, 0, iA0H, iA0E > i);
        }
        cj.A02(i2);
        if (A0Y[6].length() == 17) {
            throw new RuntimeException();
        }
        String[] strArr = A0Y;
        strArr[2] = "tC3WLCXP6DZ";
        strArr[4] = "0Zxl8CEli3D";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0V(C0492Hc c0492Hc, C0492Hc c0492Hc2, String str, CJ cj) throws C9Y {
        c0492Hc.A0Y(8);
        int iA08 = c0492Hc.A08();
        if (c0492Hc.A08() != A0a) {
            return;
        }
        if (AbstractC0369Bw.A01(iA08) == 1) {
            c0492Hc.A0Z(4);
        }
        if (c0492Hc.A08() != 1) {
            throw new C9Y(A0A(50, 39, 80));
        }
        c0492Hc2.A0Y(8);
        int iA082 = c0492Hc2.A08();
        if (c0492Hc2.A08() != A0a) {
            return;
        }
        int iA01 = AbstractC0369Bw.A01(iA082);
        if (iA01 == 1) {
            if (c0492Hc2.A0M() == 0) {
                throw new C9Y(A0A(TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 55, 11));
            }
        } else if (iA01 >= 2) {
            c0492Hc2.A0Z(4);
        }
        if (c0492Hc2.A0M() != 1) {
            throw new C9Y(A0A(89, 39, 85));
        }
        c0492Hc2.A0Z(1);
        int iA0E = c0492Hc2.A0E();
        int i = (iA0E & 240) >> 4;
        int i2 = iA0E & 15;
        boolean z = c0492Hc2.A0E() == 1;
        if (z) {
            int iA0E2 = c0492Hc2.A0E();
            byte[] bArr = new byte[16];
            c0492Hc2.A0c(bArr, 0, bArr.length);
            byte[] bArr2 = null;
            if (z && iA0E2 == 0) {
                int iA0E3 = c0492Hc2.A0E();
                bArr2 = new byte[iA0E3];
                c0492Hc2.A0c(bArr2, 0, iA0E3);
            }
            cj.A0A = true;
            cj.A08 = new CI(z, str, iA0E2, bArr, i, i2, bArr2);
        }
    }

    static {
        A0D();
        A0Z = new W9();
        A0a = C0508Hs.A08(A0A(682, 4, 23));
        A0c = new byte[]{Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, -101, Ev3Constants.Opcode.CP_EQF, 20, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MATH, -12};
        A0b = Format.A02(null, A0A(664, 18, 25), Long.MAX_VALUE);
    }

    public W8() {
        this(0);
    }

    public W8(int i) {
        this(i, null);
    }

    public W8(int i, @Nullable C0504Ho c0504Ho) {
        this(i, c0504Ho, null, null);
    }

    public W8(int i, @Nullable C0504Ho c0504Ho, @Nullable CH ch, @Nullable DrmInitData drmInitData) {
        this(i, c0504Ho, ch, drmInitData, Collections.emptyList());
    }

    public W8(int i, @Nullable C0504Ho c0504Ho, @Nullable CH ch, @Nullable DrmInitData drmInitData, List<Format> closedCaptionFormats) {
        this(i, c0504Ho, ch, drmInitData, closedCaptionFormats, null);
    }

    public W8(int i, @Nullable C0504Ho c0504Ho, @Nullable CH ch, @Nullable DrmInitData drmInitData, List<Format> closedCaptionFormats, @Nullable InterfaceC0360Bh interfaceC0360Bh) {
        this.A0J = (ch != null ? 8 : 0) | i;
        this.A0S = c0504Ho;
        this.A0N = ch;
        this.A0L = drmInitData;
        this.A0V = Collections.unmodifiableList(closedCaptionFormats);
        this.A0M = interfaceC0360Bh;
        this.A0O = new C0492Hc(16);
        this.A0R = new C0492Hc(HY.A03);
        this.A0Q = new C0492Hc(5);
        this.A0P = new C0492Hc();
        this.A0W = new byte[16];
        this.A0T = new ArrayDeque<>();
        this.A0U = new ArrayDeque<>();
        this.A0K = new SparseArray<>();
        this.A08 = -9223372036854775807L;
        this.A0A = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        A0B();
    }

    public static long A01(C0492Hc c0492Hc) {
        c0492Hc.A0Y(8);
        int fullAtom = c0492Hc.A08();
        return AbstractC0369Bw.A01(fullAtom) == 0 ? c0492Hc.A0M() : c0492Hc.A0N();
    }

    public static long A02(C0492Hc c0492Hc) {
        c0492Hc.A0Y(8);
        int fullAtom = c0492Hc.A08();
        int version = AbstractC0369Bw.A01(fullAtom);
        return version == 1 ? c0492Hc.A0N() : c0492Hc.A0M();
    }

    public static Pair<Integer, C2> A03(C0492Hc c0492Hc) {
        c0492Hc.A0Y(12);
        int defaultSampleDescriptionIndex = c0492Hc.A08();
        int trackId = c0492Hc.A0H();
        int defaultSampleFlags = c0492Hc.A0H();
        int defaultSampleSize = c0492Hc.A0H();
        int defaultSampleDuration = c0492Hc.A08();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new C2(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A05(List<WD> list) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            WD wd = list.get(i);
            int leafChildrenSize = ((AbstractC0369Bw) wd).A00;
            if (leafChildrenSize == AbstractC0369Bw.A0s) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = wd.A00.A00;
                UUID uuidA03 = CE.A03(bArr);
                int leafChildrenSize2 = A0Y[3].length();
                if (leafChildrenSize2 != 6) {
                    throw new RuntimeException();
                }
                A0Y[7] = "tzO";
                if (uuidA03 == null) {
                    Log.w(A0A(128, 22, 24), A0A(437, 42, 58));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidA03, A0A(696, 9, 23), bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private C2 A06(SparseArray<C2> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (C2) HD.A01(sparseArray.get(i));
    }

    public static C8 A07(SparseArray<C8> sparseArray) {
        C8 c8 = null;
        long trunOffset = Long.MAX_VALUE;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            C8 c8ValueAt = sparseArray.valueAt(i);
            int i2 = c8ValueAt.A02;
            if (A0Y[1].length() == 5) {
                throw new RuntimeException();
            }
            A0Y[0] = "VXm0n";
            if (i2 != c8ValueAt.A07.A02) {
                long nextTrackRunOffset = c8ValueAt.A07.A0G[c8ValueAt.A02];
                if (nextTrackRunOffset < trunOffset) {
                    c8 = c8ValueAt;
                    trunOffset = nextTrackRunOffset;
                }
            }
        }
        return c8;
    }

    @Nullable
    public static C8 A08(SparseArray<C8> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    private void A0B() {
        this.A02 = 0;
        this.A00 = 0;
    }

    /* JADX WARN: Incorrect condition in loop: B:19:0x006e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0C() {
        /*
            r6 = this;
            com.facebook.ads.redexgen.X.Bh[] r0 = r6.A0I
            if (r0 != 0) goto L48
            r0 = 2
            com.facebook.ads.redexgen.X.Bh[] r0 = new com.facebook.ads.redexgen.X.InterfaceC0360Bh[r0]
            r6.A0I = r0
            r5 = 0
            com.facebook.ads.redexgen.X.Bh r2 = r6.A0M
            if (r2 == 0) goto L15
            com.facebook.ads.redexgen.X.Bh[] r1 = r6.A0I
            int r0 = r5 + 1
            r1[r5] = r2
            r5 = r0
        L15:
            int r0 = r6.A0J
            r4 = 4
            r0 = r0 & r4
            if (r0 == 0) goto L2e
            com.facebook.ads.redexgen.X.Bh[] r3 = r6.A0I
            int r2 = r5 + 1
            com.facebook.ads.redexgen.X.BX r1 = r6.A0C
            android.util.SparseArray<com.facebook.ads.redexgen.X.C8> r0 = r6.A0K
            int r0 = r0.size()
            com.facebook.ads.redexgen.X.Bh r0 = r1.AFc(r0, r4)
            r3[r5] = r0
            r5 = r2
        L2e:
            com.facebook.ads.redexgen.X.Bh[] r0 = r6.A0I
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r5)
            com.facebook.ads.redexgen.X.Bh[] r0 = (com.facebook.ads.redexgen.X.InterfaceC0360Bh[]) r0
            r6.A0I = r0
            com.facebook.ads.redexgen.X.Bh[] r4 = r6.A0I
            int r3 = r4.length
            r2 = 0
        L3c:
            if (r2 >= r3) goto L48
            r1 = r4[r2]
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = com.facebook.ads.redexgen.X.W8.A0b
            r1.A5X(r0)
            int r2 = r2 + 1
            goto L3c
        L48:
            com.facebook.ads.redexgen.X.Bh[] r3 = r6.A0H
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.W8.A0Y
            r0 = 6
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 17
            if (r1 == r0) goto L93
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.W8.A0Y
            java.lang.String r1 = "8HQd7O"
            r0 = 3
            r2[r0] = r1
            if (r3 != 0) goto L92
            java.util.List<com.facebook.ads.internal.exoplayer2.thirdparty.Format> r0 = r6.A0V
            int r0 = r0.size()
            com.facebook.ads.redexgen.X.Bh[] r0 = new com.facebook.ads.redexgen.X.InterfaceC0360Bh[r0]
            r6.A0H = r0
            r3 = 0
        L6b:
            com.facebook.ads.redexgen.X.Bh[] r0 = r6.A0H
            int r0 = r0.length
            if (r3 >= r0) goto L92
            com.facebook.ads.redexgen.X.BX r2 = r6.A0C
            android.util.SparseArray<com.facebook.ads.redexgen.X.C8> r0 = r6.A0K
            int r0 = r0.size()
            int r1 = r0 + 1
            int r1 = r1 + r3
            r0 = 3
            com.facebook.ads.redexgen.X.Bh r1 = r2.AFc(r1, r0)
            java.util.List<com.facebook.ads.internal.exoplayer2.thirdparty.Format> r0 = r6.A0V
            java.lang.Object r0 = r0.get(r3)
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = (com.facebook.ads.internal.exoplayer2.thirdparty.Format) r0
            r1.A5X(r0)
            com.facebook.ads.redexgen.X.Bh[] r0 = r6.A0H
            r0[r3] = r1
            int r3 = r3 + 1
            goto L6b
        L92:
            return
        L93:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.W8.A0C():void");
    }

    private void A0E(long j) {
        while (!this.A0U.isEmpty()) {
            C7 c7RemoveFirst = this.A0U.removeFirst();
            this.A03 -= c7RemoveFirst.A00;
            long jA06 = j + c7RemoveFirst.A01;
            C0504Ho c0504Ho = this.A0S;
            if (c0504Ho != null) {
                jA06 = c0504Ho.A06(jA06);
            }
            InterfaceC0360Bh[] interfaceC0360BhArr = this.A0I;
            if (A0Y[7].length() != 3) {
                throw new RuntimeException();
            }
            A0Y[7] = "ltl";
            for (InterfaceC0360Bh interfaceC0360Bh : interfaceC0360BhArr) {
                interfaceC0360Bh.AEY(jA06, 1, c7RemoveFirst.A00, this.A03, null);
            }
        }
    }

    private void A0F(long j) throws C9Y {
        while (!this.A0T.isEmpty() && this.A0T.peek().A00 == j) {
            A0I(this.A0T.pop());
        }
        A0B();
    }

    private void A0G(BW bw) throws InterruptedException, IOException {
        int i = ((int) this.A07) - this.A00;
        C0492Hc c0492Hc = this.A0E;
        if (c0492Hc != null) {
            bw.readFully(c0492Hc.A00, 8, i);
            int atomPayloadSize = this.A01;
            A0O(new WD(atomPayloadSize, this.A0E), bw.A7P());
        } else {
            bw.AFJ(i);
        }
        A0F(bw.A7P());
        String[] strArr = A0Y;
        String str = strArr[2];
        String str2 = strArr[4];
        int atomPayloadSize2 = str.length();
        if (atomPayloadSize2 != str2.length()) {
            throw new RuntimeException();
        }
        A0Y[1] = "jmSEpbOdW733bHBoDHkBty1cmj";
    }

    private void A0H(BW bw) throws InterruptedException, IOException {
        C8 c8ValueAt = null;
        long j = Long.MAX_VALUE;
        int size = this.A0K.size();
        for (int i = 0; i < size; i++) {
            C8 nextTrackBundle = this.A0K.valueAt(i);
            CJ cj = nextTrackBundle.A07;
            if (cj.A0B && cj.A04 < j) {
                j = cj.A04;
                c8ValueAt = this.A0K.valueAt(i);
            }
        }
        if (c8ValueAt == null) {
            this.A02 = 3;
            return;
        }
        int iA7P = (int) (j - bw.A7P());
        if (iA7P >= 0) {
            bw.AFJ(iA7P);
            c8ValueAt.A07.A04(bw);
            return;
        }
        throw new C9Y(A0A(307, 39, 39));
    }

    private void A0I(WE we) throws C9Y {
        if (((AbstractC0369Bw) we).A00 == AbstractC0369Bw.A0k) {
            A0K(we);
            return;
        }
        int i = ((AbstractC0369Bw) we).A00;
        int i2 = AbstractC0369Bw.A0j;
        String[] strArr = A0Y;
        if (strArr[2].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        A0Y[6] = "QeKmRdkmErMZReeQj8";
        if (i == i2) {
            A0J(we);
            return;
        }
        if (this.A0T.isEmpty()) {
            return;
        }
        WE wePeek = this.A0T.peek();
        if (A0Y[6].length() != 17) {
            A0Y[1] = "g8UpS1NyodMZ5eBXtPatKQwsoR";
            wePeek.A08(we);
        } else {
            A0Y[5] = "mkv5is6F5Mu6y6USr0b4mkDGodGLaqlp";
            wePeek.A08(we);
        }
    }

    private void A0J(WE we) throws C9Y {
        DrmInitData drmInitDataA05;
        A0L(we, this.A0K, this.A0J, this.A0W);
        if (this.A0L != null) {
            drmInitDataA05 = null;
        } else {
            List<WD> list = we.A02;
            int trackCount = A0Y[3].length();
            if (trackCount != 6) {
                throw new RuntimeException();
            }
            String[] strArr = A0Y;
            strArr[2] = "YTpzURZBrt0";
            strArr[4] = "jDJUPBNch9x";
            drmInitDataA05 = A05(list);
        }
        if (drmInitDataA05 != null) {
            int i = this.A0K.size();
            for (int trackCount2 = 0; trackCount2 < i; trackCount2++) {
                this.A0K.valueAt(trackCount2).A06(drmInitDataA05);
            }
        }
        if (this.A0A != -9223372036854775807L) {
            int size = this.A0K.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.A0K.valueAt(i2).A05(this.A0A);
            }
            this.A0A = -9223372036854775807L;
        }
    }

    public static void A0L(WE we, SparseArray<C8> sparseArray, int i, byte[] bArr) throws C9Y {
        int size = we.A01.size();
        for (int i2 = 0; i2 < size; i2++) {
            WE child = we.A01.get(i2);
            int i3 = ((AbstractC0369Bw) child).A00;
            int moofContainerChildrenSize = AbstractC0369Bw.A1L;
            if (i3 == moofContainerChildrenSize) {
                A0M(child, sparseArray, i, bArr);
            }
        }
    }

    public static void A0N(WE we, C8 c8, long j, int totalSampleCount) {
        int i = 0;
        int i2 = 0;
        List<WD> list = we.A02;
        int size = list.size();
        for (int trunSampleCount = 0; trunSampleCount < size; trunSampleCount++) {
            WD wd = list.get(trunSampleCount);
            if (((AbstractC0369Bw) wd).A00 == AbstractC0369Bw.A1O) {
                C0492Hc trunData = wd.A00;
                trunData.A0Y(12);
                int iA0H = trunData.A0H();
                if (iA0H > 0) {
                    i2 += iA0H;
                    i++;
                }
            }
        }
        c8.A02 = 0;
        c8.A00 = 0;
        c8.A01 = 0;
        c8.A07.A03(i, i2);
        int i3 = 0;
        int trunStartPosition = 0;
        for (int i4 = 0; i4 < size; i4++) {
            WD wd2 = list.get(i4);
            int trunIndex = ((AbstractC0369Bw) wd2).A00;
            if (trunIndex == AbstractC0369Bw.A1O) {
                trunStartPosition = A00(c8, i3, j, totalSampleCount, wd2.A00, trunStartPosition);
                i3++;
            }
        }
    }

    private void A0O(WD wd, long j) throws C9Y {
        if (!this.A0T.isEmpty()) {
            this.A0T.peek().A09(wd);
            return;
        }
        if (((AbstractC0369Bw) wd).A00 == AbstractC0369Bw.A13) {
            Pair<Long, WZ> pairA04 = A04(wd.A00, j);
            this.A0B = ((Long) pairA04.first).longValue();
            this.A0C.AEd((InterfaceC0357Be) pairA04.second);
            this.A0F = true;
            return;
        }
        if (((AbstractC0369Bw) wd).A00 != AbstractC0369Bw.A0Q) {
            return;
        }
        A0Q(wd.A00);
    }

    private void A0Q(C0492Hc c0492Hc) {
        InterfaceC0360Bh[] interfaceC0360BhArr = this.A0I;
        if (interfaceC0360BhArr == null || interfaceC0360BhArr.length == 0) {
            return;
        }
        c0492Hc.A0Y(12);
        int sampleSize = c0492Hc.A04();
        c0492Hc.A0Q();
        c0492Hc.A0Q();
        long jA0M = c0492Hc.A0M();
        long timescale = c0492Hc.A0M();
        long jA0F = C0508Hs.A0F(timescale, 1000000L, jA0M);
        for (InterfaceC0360Bh interfaceC0360Bh : this.A0I) {
            c0492Hc.A0Y(12);
            interfaceC0360Bh.AEX(c0492Hc, sampleSize);
        }
        long j = this.A0B;
        if (j != -9223372036854775807L) {
            long jA06 = j + jA0F;
            C0504Ho c0504Ho = this.A0S;
            if (c0504Ho != null) {
                jA06 = c0504Ho.A06(jA06);
            }
            for (InterfaceC0360Bh interfaceC0360Bh2 : this.A0I) {
                interfaceC0360Bh2.AEY(jA06, 1, sampleSize, 0, null);
            }
            return;
        }
        this.A0U.addLast(new C7(jA0F, sampleSize));
        this.A03 += sampleSize;
    }

    public static void A0R(C0492Hc c0492Hc, int i, CJ cj) throws C9Y {
        c0492Hc.A0Y(i + 8);
        int fullAtom = c0492Hc.A08();
        int flags = AbstractC0369Bw.A00(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 == 0) {
            int fullAtom3 = flags & 2;
            boolean z = fullAtom3 != 0;
            int sampleCount = c0492Hc.A0H();
            int fullAtom4 = cj.A00;
            if (sampleCount == fullAtom4) {
                Arrays.fill(cj.A0H, 0, sampleCount, z);
                int fullAtom5 = c0492Hc.A04();
                cj.A02(fullAtom5);
                cj.A05(c0492Hc);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(A0A(290, 17, 20));
            sb.append(sampleCount);
            sb.append(A0A(0, 2, 62));
            int fullAtom6 = cj.A00;
            sb.append(fullAtom6);
            throw new C9Y(sb.toString());
        }
        throw new C9Y(A0A(381, 56, 66));
    }

    public static void A0S(C0492Hc c0492Hc, CJ cj) throws C9Y {
        c0492Hc.A0Y(8);
        int flags = c0492Hc.A08();
        int fullAtom = AbstractC0369Bw.A00(flags) & 1;
        if (fullAtom == 1) {
            c0492Hc.A0Z(8);
        }
        int iA0H = c0492Hc.A0H();
        if (iA0H == 1) {
            int entryCount = AbstractC0369Bw.A01(flags);
            cj.A04 += entryCount == 0 ? c0492Hc.A0M() : c0492Hc.A0N();
        } else {
            throw new C9Y(A0A(552, 29, 63) + iA0H);
        }
    }

    public static void A0T(C0492Hc c0492Hc, CJ cj) throws C9Y {
        A0R(c0492Hc, 0, cj);
    }

    public static void A0U(C0492Hc c0492Hc, CJ cj, byte[] bArr) throws C9Y {
        c0492Hc.A0Y(8);
        c0492Hc.A0c(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0c)) {
            return;
        }
        A0R(c0492Hc, 16, cj);
    }

    public static boolean A0W(int i) {
        return i == AbstractC0369Bw.A0k || i == AbstractC0369Bw.A1M || i == AbstractC0369Bw.A0e || i == AbstractC0369Bw.A0i || i == AbstractC0369Bw.A17 || i == AbstractC0369Bw.A0j || i == AbstractC0369Bw.A1L || i == AbstractC0369Bw.A0n || i == AbstractC0369Bw.A0O;
    }

    public static boolean A0X(int i) {
        if (i != AbstractC0369Bw.A0W && i != AbstractC0369Bw.A0d && i != AbstractC0369Bw.A0o && i != AbstractC0369Bw.A13 && i != AbstractC0369Bw.A1B) {
            int i2 = AbstractC0369Bw.A1I;
            if (A0Y[6].length() != 17) {
                A0Y[0] = "0bfDB";
                if (i != i2 && i != AbstractC0369Bw.A1J && i != AbstractC0369Bw.A1K && i != AbstractC0369Bw.A1N && i != AbstractC0369Bw.A1O && i != AbstractC0369Bw.A0s && i != AbstractC0369Bw.A0v) {
                    int i3 = AbstractC0369Bw.A0u;
                    if (A0Y[1].length() != 5) {
                        A0Y[5] = "GM1eDi9JpLsxcWxFcWWsCjSZthCJdr4f";
                        if (i != i3 && i != AbstractC0369Bw.A11 && i != AbstractC0369Bw.A1R && i != AbstractC0369Bw.A0y && i != AbstractC0369Bw.A12 && i != AbstractC0369Bw.A0P) {
                            int i4 = AbstractC0369Bw.A0g;
                            if (A0Y[3].length() == 6) {
                                A0Y[7] = "Eu3";
                                if (i != i4 && i != AbstractC0369Bw.A0Q) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        if (r2 >= r8) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        r2 = r11.A7P() - r10.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008a, code lost:
    
        if (r10.A01 != com.facebook.ads.redexgen.X.AbstractC0369Bw.A0j) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008c, code lost:
    
        r9 = r10.A0K.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        if (r8 >= r9) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        r0 = r10.A0K.valueAt(r8).A07;
        r0.A03 = r2;
        r0.A04 = r2;
        r0.A05 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00af, code lost:
    
        if (com.facebook.ads.redexgen.X.W8.A0Y[3].length() == 6) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b1, code lost:
    
        r7 = com.facebook.ads.redexgen.X.W8.A0Y;
        r7[2] = "tKeeSnEBB5V";
        r7[4] = "1ppH9MP2kpM";
        r8 = r8 + 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c0, code lost:
    
        com.facebook.ads.redexgen.X.W8.A0Y[0] = "GrBVN";
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d4, code lost:
    
        if (r2 >= r8) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012c, code lost:
    
        if (r10.A01 != com.facebook.ads.redexgen.X.AbstractC0369Bw.A0c) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x012e, code lost:
    
        r10.A0D = null;
        r10.A09 = r10.A07 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0137, code lost:
    
        if (r10.A0F != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0139, code lost:
    
        r10.A0C.AEd(new com.facebook.ads.redexgen.X.WU(r10.A08, r2));
        r10.A0F = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0147, code lost:
    
        r10.A02 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0159, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(2, 48, 114));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0163, code lost:
    
        if (A0X(r10.A01) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0165, code lost:
    
        r3 = r10.A00;
        r2 = com.facebook.ads.redexgen.X.W8.A0Y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0177, code lost:
    
        if (r2[2].length() == r2[4].length()) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017f, code lost:
    
        com.facebook.ads.redexgen.X.W8.A0Y[7] = "6Yw";
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0186, code lost:
    
        if (r3 != 8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0188, code lost:
    
        r2 = r10.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018c, code lost:
    
        if (r2 > 2147483647L) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x018e, code lost:
    
        r10.A0E = new com.facebook.ads.redexgen.X.C0492Hc((int) r2);
        java.lang.System.arraycopy(r10.A0O.A00, 0, r10.A0E.A00, 0, 8);
        r10.A02 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01a8, code lost:
    
        if (r10.A07 > 2147483647L) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01aa, code lost:
    
        r10.A0E = null;
        r10.A02 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01b5, code lost:
    
        if (A0W(r10.A01) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01b7, code lost:
    
        r5 = (r11.A7P() + r10.A07) - 8;
        r10.A0T.push(new com.facebook.ads.redexgen.X.WE(r10.A01, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01d4, code lost:
    
        if (r10.A07 != r10.A00) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d6, code lost:
    
        A0F(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d9, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01da, code lost:
    
        A0B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ed, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(gnu.kawa.functions.LispEscapeFormat.ESCAPE_NORMAL, 49, 53));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fd, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(com.google.appinventor.components.runtime.util.FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SEEK, 51, 24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020c, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(479, 53, 2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0Y(com.facebook.ads.redexgen.X.BW r11) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.W8.A0Y(com.facebook.ads.redexgen.X.BW):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0109 A[PHI: r0 r1 r5 r7 r8
      0x0109: PHI (r0v80 com.facebook.ads.redexgen.X.Ho) = (r0v9 com.facebook.ads.redexgen.X.Ho), (r0v84 com.facebook.ads.redexgen.X.Ho) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r1v6 long) = (r1v4 long), (r1v10 long) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r5v3 com.facebook.ads.redexgen.X.CH) = (r5v0 com.facebook.ads.redexgen.X.CH), (r5v4 com.facebook.ads.redexgen.X.CH) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r7v3 com.facebook.ads.redexgen.X.Bh) = (r7v0 com.facebook.ads.redexgen.X.Bh), (r7v4 com.facebook.ads.redexgen.X.Bh) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r8v3 int) = (r8v0 int), (r8v4 int) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A0Z(com.facebook.ads.redexgen.X.BW r19) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.W8.A0Z(com.facebook.ads.redexgen.X.BW):boolean");
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A0C = bx;
        CH ch = this.A0N;
        if (ch != null) {
            C8 c8 = new C8(bx.AFc(0, ch.A03));
            c8.A07(this.A0N, new C2(0, 0, 0, 0));
            this.A0K.put(0, c8);
            A0C();
            this.A0C.A5G();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0355Bc c0355Bc) throws InterruptedException, IOException {
        while (true) {
            int i = this.A02;
            if (A0Y[6].length() == 17) {
                throw new RuntimeException();
            }
            A0Y[6] = "Adcvl3OLLWBEEjCvRjB7l1tHvWvuGk";
            if (i != 0) {
                if (i == 1) {
                    A0G(bw);
                } else if (i != 2) {
                    if (A0Z(bw)) {
                        return 0;
                    }
                } else {
                    A0H(bw);
                }
            } else if (!A0Y(bw)) {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j, long j2) {
        int size = this.A0K.size();
        for (int i = 0; i < size; i++) {
            this.A0K.valueAt(i).A04();
        }
        this.A0U.clear();
        this.A03 = 0;
        this.A0A = j2;
        this.A0T.clear();
        A0B();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return CF.A03(bw);
    }
}
