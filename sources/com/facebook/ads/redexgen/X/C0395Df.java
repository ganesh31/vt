package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.facebook.ads.redexgen.X.Df, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0395Df implements Handler.Callback, VB, GL, ES, C9C, InterfaceC03139j {
    public static byte[] A0V;
    public static String[] A0W = {"TSIQGmaqgvrUxo0yYDewkVNDuuioOpPV", "LhstooR1wZsH8RVMZSyyF7FJZ5wrHutR", "WZmkRBn8iXpnqDBIN644YOqcruHieEQJ", "OBm1ApV8rqkCiyt7FxArHXpNA0", "RSLtmQKc5IgtmDXEpea3qKBmF", "cT5hSyxhu4oYAFMn61C1ja3cHbuAf9wl", "QQz6Qig88n9IGtqyO", "pBG4ezF2k8D44jdvacVEPM0q7VNUtk0G"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public C9O A04;
    public C9Z A05;
    public ET A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public InterfaceC0888Wu[] A0C;
    public final long A0D;
    public final Handler A0E;
    public final HandlerThread A0F;
    public final C0891Wx A0G;
    public final InterfaceC0889Wv A0H;
    public final C9U A0J;
    public final C03219s A0L;
    public final C03229t A0M;
    public final GM A0N;
    public final GN A0O;
    public final HG A0P;
    public final HQ A0Q;
    public final ArrayList<C9M> A0R;
    public final boolean A0S;
    public final InterfaceC0888Wu[] A0T;
    public final InterfaceC03179n[] A0U;
    public final C9X A0K = new C9X();
    public C03209q A06 = C03209q.A03;
    public final C9N A0I = new C9N();

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0V, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A07() throws IOException, C9F {
        long jAFm = this.A0P.AFm();
        A0I();
        if (!this.A0K.A0P()) {
            A0B();
            A0R(jAFm, 10L);
            return;
        }
        C9V c9vA0G = this.A0K.A0G();
        C0505Hp.A02(A06(150, 10, 20));
        A0J();
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        c9vA0G.A08.A4s(this.A05.A0A - this.A0D, this.A0S);
        boolean z = true;
        boolean z2 = true;
        for (InterfaceC0888Wu interfaceC0888Wu : this.A0C) {
            interfaceC0888Wu.AEH(this.A03, jElapsedRealtime);
            boolean z3 = true;
            z = z && interfaceC0888Wu.A8h();
            boolean z4 = interfaceC0888Wu.A8r() || interfaceC0888Wu.A8h() || A0s(interfaceC0888Wu);
            if (!z4) {
                interfaceC0888Wu.A9m();
            }
            if (!z2 || !z4) {
                z3 = false;
            }
            z2 = z3;
        }
        if (!z2) {
            A0B();
        }
        long j = c9vA0G.A02.A01;
        if (z && ((j == -9223372036854775807L || j <= this.A05.A0A) && c9vA0G.A02.A05)) {
            A0N(4);
            A0H();
        } else if (this.A05.A00 == 2 && A0u(z2)) {
            A0N(3);
            if (this.A08) {
                A0G();
            }
        } else if (this.A05.A00 == 3) {
            int length = this.A0C.length;
            String[] strArr = A0W;
            if (strArr[4].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[4] = "Eggx5Ft4Lgnx6HVrotcHBkscR";
            strArr2[3] = "Urp4oA4mdP1paz0o5Y10JqXrCe";
            if (length != 0 ? !z2 : !A0q()) {
                this.A09 = this.A08;
                A0N(2);
                A0H();
            }
        }
        if (this.A05.A00 == 2) {
            for (InterfaceC0888Wu interfaceC0888Wu2 : this.A0C) {
                interfaceC0888Wu2.A9m();
            }
        }
        boolean z5 = this.A08;
        if (A0W[7].charAt(9) != '8') {
            throw new RuntimeException();
        }
        A0W[5] = "rTELFOhgZqImPwKgVJI0nXuoysvpkaxO";
        if ((z5 && this.A05.A00 == 3) || this.A05.A00 == 2) {
            A0R(jAFm, 10L);
        } else if (this.A0C.length == 0 || this.A05.A00 == 4) {
            this.A0Q.AEE(2);
        } else {
            A0R(jAFm, 1000L);
        }
        C0505Hp.A00();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0E() throws com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0395Df.A0E():void");
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0I() throws java.io.IOException, com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0395Df.A0I():void");
    }

    public static void A0K() {
        byte[] bArr = {Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT32, 16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ8, 43, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ8, 43, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT16, 127, 43, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ16, 127, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQ16, 43, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.OR32, 24, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR16, 43, 35, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ16};
        String[] strArr = A0W;
        if (strArr[1].charAt(10) == strArr[0].charAt(10)) {
            throw new RuntimeException();
        }
        A0W[7] = "OuUcfGxYs8HKuxzYIQS3N8YCcqwYwO9D";
        A0V = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A0S(C9L c9l) throws C9F {
        if (c9l.A01 != this.A07) {
            return;
        }
        AbstractC03239u abstractC03239u = this.A05.A03;
        AbstractC03239u abstractC03239u2 = c9l.A00;
        Object obj = c9l.A02;
        this.A0K.A0N(abstractC03239u2);
        this.A05 = this.A05.A03(abstractC03239u2, obj);
        A0F();
        int i = this.A01;
        if (i > 0) {
            this.A0I.A03(i);
            this.A01 = 0;
            C9O c9o = this.A04;
            if (c9o != null) {
                Pair<Integer, Long> pairA04 = A04(c9o, true);
                this.A04 = null;
                if (pairA04 == null) {
                    A08();
                    return;
                }
                int iIntValue = ((Integer) pairA04.first).intValue();
                long jLongValue = ((Long) pairA04.second).longValue();
                ER erA0L = this.A0K.A0L(iIntValue, jLongValue);
                this.A05 = this.A05.A04(erA0L, erA0L.A01() ? 0L : jLongValue, jLongValue);
                return;
            }
            if (this.A05.A02 == -9223372036854775807L) {
                if (abstractC03239u2.A0E()) {
                    A08();
                    return;
                }
                Pair<Integer, Long> pairA05 = A05(abstractC03239u2, abstractC03239u2.A05(this.A0B), -9223372036854775807L);
                int iIntValue2 = ((Integer) pairA05.first).intValue();
                long jLongValue2 = ((Long) pairA05.second).longValue();
                ER erA0L2 = this.A0K.A0L(iIntValue2, jLongValue2);
                this.A05 = this.A05.A04(erA0L2, erA0L2.A01() ? 0L : jLongValue2, jLongValue2);
                return;
            }
            return;
        }
        int i2 = this.A05.A04.A02;
        long j = this.A05.A01;
        if (abstractC03239u.A0E()) {
            if (abstractC03239u2.A0E()) {
                return;
            }
            ER erA0L3 = this.A0K.A0L(i2, j);
            this.A05 = this.A05.A04(erA0L3, erA0L3.A01() ? 0L : j, j);
            return;
        }
        C9V c9vA0E = this.A0K.A0E();
        int iA04 = abstractC03239u2.A04(c9vA0E == null ? abstractC03239u.A0A(i2, this.A0L, true).A03 : c9vA0E.A09);
        if (iA04 != -1) {
            if (iA04 != i2) {
                this.A05 = this.A05.A01(iA04);
            }
            ER er = this.A05.A04;
            if (er.A01()) {
                ER erA0L4 = this.A0K.A0L(iA04, j);
                if (!erA0L4.equals(er)) {
                    this.A05 = this.A05.A04(erA0L4, A02(erA0L4, erA0L4.A01() ? 0L : j), j);
                    return;
                }
            }
            if (this.A0K.A0U(er, this.A03)) {
                return;
            }
            A0j(false);
            return;
        }
        int iA01 = A01(i2, abstractC03239u, abstractC03239u2);
        if (A0W[2].charAt(12) == 'N') {
            throw new RuntimeException();
        }
        String[] strArr = A0W;
        strArr[4] = "W6zkXP9eIZkyJx4uPbHf9NTX6";
        strArr[3] = "m3yrwIeXeqUIkhQgLJp1WNCsrl";
        if (iA01 == -1) {
            A08();
            return;
        }
        Pair<Integer, Long> pairA052 = A05(abstractC03239u2, abstractC03239u2.A09(iA01, this.A0L).A00, -9223372036854775807L);
        int iIntValue3 = ((Integer) pairA052.first).intValue();
        long jLongValue3 = ((Long) pairA052.second).longValue();
        ER erA0L5 = this.A0K.A0L(iIntValue3, jLongValue3);
        abstractC03239u2.A0A(iIntValue3, this.A0L, true);
        if (c9vA0E != null) {
            Object obj2 = this.A0L.A03;
            c9vA0E.A02 = c9vA0E.A02.A00(-1);
            while (c9vA0E.A01 != null) {
                c9vA0E = c9vA0E.A01;
                if (c9vA0E.A09.equals(obj2)) {
                    C9X c9x = this.A0K;
                    C9W c9w = c9vA0E.A02;
                    if (A0W[2].charAt(12) == 'N') {
                        throw new RuntimeException();
                    }
                    A0W[5] = "ODoCru5Men7rnsumvsVlRJsOWyiHNrdt";
                    c9vA0E.A02 = c9x.A0J(c9w, iIntValue3);
                } else {
                    c9vA0E.A02 = c9vA0E.A02.A00(-1);
                }
            }
        }
        boolean zA01 = erA0L5.A01();
        if (A0W[6].length() != 17) {
            throw new RuntimeException();
        }
        A0W[7] = "hRbRvIJE18IQkSZp4h0fxN12mLMfZDhd";
        this.A05 = this.A05.A04(erA0L5, A02(erA0L5, zA01 ? 0L : jLongValue3), jLongValue3);
    }

    static {
        A0K();
    }

    public C0395Df(InterfaceC0888Wu[] interfaceC0888WuArr, GM gm, GN gn, C9U c9u, boolean z, int i, boolean z2, Handler handler, InterfaceC0889Wv interfaceC0889Wv, HG hg) {
        this.A0T = interfaceC0888WuArr;
        this.A0N = gm;
        this.A0O = gn;
        this.A0J = c9u;
        this.A08 = z;
        this.A02 = i;
        this.A0B = z2;
        this.A0E = handler;
        this.A0H = interfaceC0889Wv;
        this.A0P = hg;
        this.A0D = c9u.A5o();
        this.A0S = c9u.AEU();
        this.A05 = new C9Z(AbstractC03239u.A01, -9223372036854775807L, TrackGroupArray.A04, gn);
        this.A0U = new InterfaceC03179n[interfaceC0888WuArr.length];
        for (int i2 = 0; i2 < interfaceC0888WuArr.length; i2++) {
            interfaceC0888WuArr[i2].AEw(i2);
            this.A0U[i2] = interfaceC0888WuArr[i2].A61();
        }
        this.A0G = new C0891Wx(this, hg);
        this.A0R = new ArrayList<>();
        this.A0C = new InterfaceC0888Wu[0];
        this.A0M = new C03229t();
        this.A0L = new C03219s();
        gm.A00(this);
        this.A0F = new HandlerThread(A06(21, 29, 0), -16);
        this.A0F.start();
        this.A0Q = hg.A4M(this.A0F.getLooper(), this);
    }

    private int A00() {
        AbstractC03239u abstractC03239u = this.A05.A03;
        if (abstractC03239u.A0E()) {
            return 0;
        }
        return abstractC03239u.A0B(abstractC03239u.A05(this.A0B), this.A0M).A00;
    }

    private int A01(int i, AbstractC03239u abstractC03239u, AbstractC03239u abstractC03239u2) {
        int iA03 = i;
        int maxIterations = -1;
        int iA00 = abstractC03239u.A00();
        for (int i2 = 0; i2 < iA00 && maxIterations == -1; i2++) {
            iA03 = abstractC03239u.A03(iA03, this.A0L, this.A0M, this.A02, this.A0B);
            if (iA03 == -1) {
                break;
            }
            maxIterations = abstractC03239u2.A04(abstractC03239u.A0A(iA03, this.A0L, true).A03);
        }
        return maxIterations;
    }

    private long A02(ER er, long j) throws C9F {
        return A03(er, j, this.A0K.A0G() != this.A0K.A0H());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long A03(com.facebook.ads.redexgen.X.ER r9, long r10, boolean r12) throws com.facebook.ads.redexgen.X.C9F {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0395Df.A03(com.facebook.ads.redexgen.X.ER, long, boolean):long");
    }

    private Pair<Integer, Long> A04(C9O c9o, boolean z) {
        int iA01;
        AbstractC03239u abstractC03239u = this.A05.A03;
        AbstractC03239u abstractC03239u2 = c9o.A02;
        if (abstractC03239u.A0E()) {
            return null;
        }
        if (abstractC03239u2.A0E()) {
            abstractC03239u2 = abstractC03239u;
        }
        try {
            Pair<Integer, Long> pairA07 = abstractC03239u2.A07(this.A0M, this.A0L, c9o.A00, c9o.A01);
            if (abstractC03239u == abstractC03239u2) {
                return pairA07;
            }
            int iA04 = abstractC03239u.A04(abstractC03239u2.A0A(((Integer) pairA07.first).intValue(), this.A0L, true).A03);
            if (iA04 != -1) {
                return Pair.create(Integer.valueOf(iA04), (Long) pairA07.second);
            }
            if (!z || (iA01 = A01(((Integer) pairA07.first).intValue(), abstractC03239u2, abstractC03239u)) == -1) {
                return null;
            }
            Pair<Integer, Long> pairA05 = A05(abstractC03239u, abstractC03239u.A09(iA01, this.A0L).A00, -9223372036854775807L);
            String[] strArr = A0W;
            if (strArr[4].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[1] = "LZRu6qU1d7MAJxELkyp6D6bqJ9pCtQWv";
            strArr2[0] = "5OOlDtGsHYXmvjCA2lYHypc4I8JTMes9";
            return pairA05;
        } catch (IndexOutOfBoundsException unused) {
            throw new C9T(abstractC03239u, c9o.A00, c9o.A01);
        }
    }

    private Pair<Integer, Long> A05(AbstractC03239u abstractC03239u, int i, long j) {
        return abstractC03239u.A07(this.A0M, this.A0L, i, j);
    }

    private void A08() {
        A0N(4);
        A0o(false, true, false);
    }

    private void A09() {
        C9V c9vA0F = this.A0K.A0F();
        long nextLoadPositionUs = c9vA0F.A06();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            A0k(false);
            return;
        }
        boolean zAFC = this.A0J.AFC(nextLoadPositionUs - c9vA0F.A08(this.A03), this.A0G.A7O().A01);
        A0k(zAFC);
        if (zAFC) {
            c9vA0F.A0F(this.A03);
        }
    }

    private void A0A() {
        int i;
        if (this.A0I.A06(this.A05)) {
            Handler handler = this.A0E;
            int i2 = this.A0I.A01;
            if (this.A0I.A03) {
                i = this.A0I.A00;
            } else {
                i = -1;
            }
            handler.obtainMessage(0, i2, i, this.A05).sendToTarget();
            this.A0I.A05(this.A05);
        }
    }

    private void A0B() throws IOException {
        C9V c9vA0F = this.A0K.A0F();
        C9V readingPeriodHolder = this.A0K.A0H();
        if (c9vA0F != null && !c9vA0F.A06) {
            if (readingPeriodHolder != null) {
                C9V loadingPeriodHolder = readingPeriodHolder.A01;
                if (loadingPeriodHolder != c9vA0F) {
                    return;
                }
            }
            InterfaceC0888Wu[] interfaceC0888WuArr = this.A0C;
            if (A0W[2].charAt(12) == 'N') {
                throw new RuntimeException();
            }
            String[] strArr = A0W;
            strArr[4] = "M2PhxJTgTMxoek0nGdRGZ8ED7";
            strArr[3] = "JhH24KrsERDOvzAX41swXn1Uhz";
            for (InterfaceC0888Wu interfaceC0888Wu : interfaceC0888WuArr) {
                if (!interfaceC0888Wu.A8H()) {
                    return;
                }
            }
            c9vA0F.A08.A9k();
        }
    }

    private void A0C() throws IOException {
        this.A0K.A0M(this.A03);
        if (this.A0K.A0Q()) {
            C9W c9wA0I = this.A0K.A0I(this.A03, this.A05);
            if (c9wA0I == null) {
                this.A07.A9l();
                return;
            }
            VA mediaPeriod = this.A0K.A0K(this.A0U, this.A0N, this.A0J.A5j(), this.A07, this.A05.A03.A0A(c9wA0I.A04.A02, this.A0L, true).A03, c9wA0I);
            mediaPeriod.ADY(this, c9wA0I.A03);
            A0k(true);
        }
    }

    private void A0D() {
        A0o(true, true, true);
        this.A0J.ACJ();
        A0N(1);
        this.A0F.quit();
        synchronized (this) {
            this.A0A = true;
            notifyAll();
        }
    }

    private void A0F() {
        for (int size = this.A0R.size() - 1; size >= 0; size--) {
            if (!A0r(this.A0R.get(size))) {
                this.A0R.get(size).A03.A0A(false);
                this.A0R.remove(size);
            }
        }
        Collections.sort(this.A0R);
    }

    private void A0G() throws C9F {
        this.A09 = false;
        this.A0G.A05();
        for (InterfaceC0888Wu interfaceC0888Wu : this.A0C) {
            interfaceC0888Wu.start();
        }
    }

    private void A0H() throws C9F {
        this.A0G.A06();
        for (InterfaceC0888Wu interfaceC0888Wu : this.A0C) {
            A0c(interfaceC0888Wu);
        }
    }

    private void A0J() throws C9F {
        long jA0C;
        if (!this.A0K.A0P()) {
            return;
        }
        C9V c9vA0G = this.A0K.A0G();
        VA va = c9vA0G.A08;
        if (A0W[6].length() != 17) {
            throw new RuntimeException();
        }
        A0W[7] = "e9etinPRA8BQH2CZknXr4yAbSJ3blA39";
        long jADt = va.ADt();
        if (jADt != -9223372036854775807L) {
            A0P(jADt);
            if (jADt != this.A05.A0A) {
                C9Z c9z = this.A05;
                ER er = c9z.A04;
                long periodPositionUs = this.A05.A01;
                this.A05 = c9z.A04(er, jADt, periodPositionUs);
                this.A0I.A04(4);
            }
        } else {
            this.A03 = this.A0G.A04();
            long jA08 = c9vA0G.A08(this.A03);
            A0Q(this.A05.A0A, jA08);
            this.A05.A0A = jA08;
        }
        C9Z c9z2 = this.A05;
        if (this.A0C.length == 0) {
            jA0C = c9vA0G.A02.A01;
        } else {
            jA0C = c9vA0G.A0C(true);
        }
        c9z2.A09 = jA0C;
    }

    private void A0L(float f) {
        for (C9V c9vA0E = this.A0K.A0E(); c9vA0E != null; c9vA0E = c9vA0E.A01) {
            GN gn = c9vA0E.A04;
            if (A0W[7].charAt(9) != '8') {
                throw new RuntimeException();
            }
            A0W[5] = "TmHCYSIZuHNmxK6kBnR58JopztOBcNrn";
            if (gn != null) {
                for (GJ gj : c9vA0E.A04.A01.A01()) {
                    if (gj != null) {
                        gj.AC2(f);
                    }
                }
            }
        }
    }

    private void A0M(int i) throws C9F {
        this.A02 = i;
        if (!this.A0K.A0R(i)) {
            A0j(true);
        }
    }

    private void A0N(int i) {
        if (this.A05.A00 != i) {
            C9Z c9zA02 = this.A05.A02(i);
            if (A0W[7].charAt(9) != '8') {
                throw new RuntimeException();
            }
            A0W[2] = "kM2qExU4ybhQ7HWfawBquzR2zjX0F4jA";
            this.A05 = c9zA02;
        }
    }

    private void A0O(int i, boolean playing, int i2) throws C9F {
        C9V c9vA0G = this.A0K.A0G();
        InterfaceC0888Wu interfaceC0888Wu = this.A0T[i];
        this.A0C[i2] = interfaceC0888Wu;
        if (interfaceC0888Wu.A7i() == 0) {
            C03189o c03189o = c9vA0G.A04.A03[i];
            String[] strArr = A0W;
            if (strArr[1].charAt(10) == strArr[0].charAt(10)) {
                throw new RuntimeException();
            }
            A0W[2] = "NYdCxyfB4qBB5fQElsuicf6C6huVudSr";
            Format[] formatArrA0v = A0v(c9vA0G.A04.A01.A00(i));
            boolean z = this.A08 && this.A05.A00 == 3;
            interfaceC0888Wu.A5D(c03189o, formatArrA0v, c9vA0G.A0A[i], this.A03, !playing && z, c9vA0G.A07());
            this.A0G.A09(interfaceC0888Wu);
            if (z) {
                interfaceC0888Wu.start();
            }
        }
    }

    private void A0P(long j) throws C9F {
        if (this.A0K.A0P()) {
            j = this.A0K.A0G().A09(j);
        }
        this.A03 = j;
        this.A0G.A07(this.A03);
        for (InterfaceC0888Wu interfaceC0888Wu : this.A0C) {
            interfaceC0888Wu.AET(this.A03);
        }
    }

    private void A0Q(long j, long j2) throws C9F {
        C9M c9m;
        if (this.A0R.isEmpty() || this.A05.A04.A01()) {
            return;
        }
        if (this.A05.A02 == j) {
            j--;
        }
        C9Z c9z = this.A05;
        if (A0W[2].charAt(12) == 'N') {
            throw new RuntimeException();
        }
        A0W[2] = "iI9novLuZIFAEfCO4qiE3Y1J9OFTcxg5";
        int i = c9z.A04.A02;
        int currentPeriodIndex = this.A00;
        C9M c9m2 = currentPeriodIndex > 0 ? this.A0R.get(currentPeriodIndex - 1) : null;
        while (c9m2 != null) {
            if (c9m2.A00 <= i) {
                int i2 = c9m2.A00;
                if (A0W[7].charAt(9) == '8') {
                    A0W[2] = "hDlIvL5rLgyE5VG4VUIth4YrdDyvlxxs";
                    if (i2 != i || c9m2.A01 <= j) {
                        break;
                    }
                } else {
                    throw new RuntimeException();
                }
            }
            this.A00--;
            int currentPeriodIndex2 = this.A00;
            c9m2 = currentPeriodIndex2 > 0 ? this.A0R.get(currentPeriodIndex2 - 1) : null;
        }
        if (this.A00 < this.A0R.size()) {
            c9m = this.A0R.get(this.A00);
        } else {
            c9m = null;
        }
        while (c9m != null && c9m.A02 != null && (c9m.A00 < i || (c9m.A00 == i && c9m.A01 <= j))) {
            this.A00++;
            if (this.A00 < this.A0R.size()) {
                c9m = this.A0R.get(this.A00);
            } else {
                c9m = null;
            }
        }
        while (c9m != null && c9m.A02 != null && c9m.A00 == i && c9m.A01 > j && c9m.A01 <= j2) {
            A0Z(c9m.A03);
            if (c9m.A03.A0B() || c9m.A03.A0D()) {
                this.A0R.remove(this.A00);
            } else {
                this.A00++;
            }
            if (this.A00 < this.A0R.size()) {
                ArrayList<C9M> arrayList = this.A0R;
                int i3 = this.A00;
                if (A0W[5].charAt(1) == 'w') {
                    throw new RuntimeException();
                }
                A0W[6] = "2inRqgHKNmW90mXz8";
                c9m = arrayList.get(i3);
            } else {
                c9m = null;
            }
        }
    }

    private void A0R(long j, long j2) {
        this.A0Q.AEE(2);
        this.A0Q.AEj(2, j + j2);
    }

    private void A0T(C9O c9o) throws Throwable {
        long jLongValue;
        ER erA0L;
        long jLongValue2;
        boolean seekPositionAdjusted;
        this.A0I.A03(1);
        Pair<Integer, Long> resolvedSeekPosition = A04(c9o, true);
        if (resolvedSeekPosition == null) {
            erA0L = new ER(A00());
            jLongValue2 = -9223372036854775807L;
            jLongValue = -9223372036854775807L;
            seekPositionAdjusted = true;
        } else {
            int iIntValue = ((Integer) resolvedSeekPosition.first).intValue();
            jLongValue = ((Long) resolvedSeekPosition.second).longValue();
            erA0L = this.A0K.A0L(iIntValue, jLongValue);
            if (erA0L.A01()) {
                jLongValue2 = 0;
                seekPositionAdjusted = true;
            } else {
                jLongValue2 = ((Long) resolvedSeekPosition.second).longValue();
                seekPositionAdjusted = c9o.A01 == -9223372036854775807L;
            }
        }
        try {
            try {
                if (this.A07 != null && this.A01 <= 0) {
                    if (A0W[5].charAt(1) != 'w') {
                        A0W[5] = "YfoxJXVxtggAgJ3C0qUN5WGXkfVCteCk";
                        try {
                            if (jLongValue2 == -9223372036854775807L) {
                                A0N(4);
                                A0o(false, true, false);
                            } else {
                                long jA5g = jLongValue2;
                                if (erA0L.equals(this.A05.A04)) {
                                    C9V c9vA0G = this.A0K.A0G();
                                    if (c9vA0G != null && jA5g != 0) {
                                        jA5g = c9vA0G.A08.A5g(jA5g, this.A06);
                                    }
                                    long contentPositionUs = AnonymousClass99.A01(jA5g);
                                    if (contentPositionUs == AnonymousClass99.A01(this.A05.A0A)) {
                                        this.A05 = this.A05.A04(erA0L, this.A05.A0A, jLongValue);
                                        if (seekPositionAdjusted) {
                                            this.A0I.A04(2);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                long jA02 = A02(erA0L, jA5g);
                                seekPositionAdjusted |= jLongValue2 != jA02;
                                if (A0W[6].length() == 17) {
                                    A0W[7] = "LtwUHLpv08wEzos7LWvR75PA6MqqEvuh";
                                    jLongValue2 = jA02;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            this.A05 = this.A05.A04(erA0L, jLongValue2, jLongValue);
                            if (seekPositionAdjusted) {
                                this.A0I.A04(2);
                            }
                            throw th;
                        }
                    }
                    throw new RuntimeException();
                }
                this.A04 = c9o;
                this.A05 = this.A05.A04(erA0L, jLongValue2, jLongValue);
                if (seekPositionAdjusted) {
                    C9N c9n = this.A0I;
                    String[] strArr = A0W;
                    if (strArr[4].length() != strArr[3].length()) {
                        A0W[6] = "NnvGpWmx2ly54VvtA";
                        c9n.A04(2);
                    } else {
                        c9n.A04(2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void A0V(@Nullable C9V c9v) throws C9F {
        C9V c9vA0G = this.A0K.A0G();
        if (c9vA0G == null || c9v == c9vA0G) {
            return;
        }
        int i = 0;
        boolean[] zArr = new boolean[this.A0T.length];
        int i2 = 0;
        while (true) {
            InterfaceC0888Wu[] interfaceC0888WuArr = this.A0T;
            if (i2 < interfaceC0888WuArr.length) {
                InterfaceC0888Wu interfaceC0888Wu = interfaceC0888WuArr[i2];
                zArr[i2] = interfaceC0888Wu.A7i() != 0;
                if (c9vA0G.A04.A00(i2)) {
                    i++;
                }
                if (zArr[i2] && (!c9vA0G.A04.A00(i2) || (interfaceC0888Wu.A8e() && interfaceC0888Wu.A7n() == c9v.A0A[i2]))) {
                    A0b(interfaceC0888Wu);
                }
                i2++;
            } else {
                this.A05 = this.A05.A05(c9vA0G.A03, c9vA0G.A04);
                A0p(zArr, i);
                return;
            }
        }
    }

    private void A0W(C03049a c03049a) {
        this.A0G.AF4(c03049a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0X(C03159l c03159l) throws C9F {
        if (c03159l.A0D()) {
            return;
        }
        try {
            c03159l.A04().A8C(c03159l.A00(), c03159l.A09());
            c03159l.A0A(true);
            String[] strArr = A0W;
            if (strArr[1].charAt(10) == strArr[0].charAt(10)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[4] = "j7cBoz179DrNpy3qD7RptXNd9";
            strArr2[3] = "0iwSWX3dM4PAnuiRq1LulMUFPW";
        } catch (Throwable th) {
            c03159l.A0A(true);
            throw th;
        }
    }

    private void A0Y(C03159l c03159l) throws C9F {
        if (c03159l.A02() == -9223372036854775807L) {
            A0Z(c03159l);
            return;
        }
        if (this.A07 == null || this.A01 > 0) {
            this.A0R.add(new C9M(c03159l));
            return;
        }
        C9M c9m = new C9M(c03159l);
        if (A0r(c9m)) {
            this.A0R.add(c9m);
            Collections.sort(this.A0R);
        } else {
            c03159l.A0A(false);
        }
    }

    private void A0Z(C03159l c03159l) throws C9F {
        if (c03159l.A03().getLooper() == this.A0Q.A72()) {
            A0X(c03159l);
            C9Z c9z = this.A05;
            if (A0W[6].length() != 17) {
                throw new RuntimeException();
            }
            A0W[5] = "cBEQE15IFXZqMCE104UHZMDgeC8qTiqN";
            if (c9z.A00 == 3 || this.A05.A00 == 2) {
                this.A0Q.AEi(2);
                return;
            }
            return;
        }
        this.A0Q.A9y(15, c03159l).sendToTarget();
    }

    private void A0a(final C03159l c03159l) {
        c03159l.A03().post(new Runnable() { // from class: com.facebook.ads.redexgen.X.9K
            public static byte[] A02;

            static {
                A01();
            }

            public static String A00(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 14);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A02 = new byte[]{Ev3Constants.Opcode.ARRAY_APPEND, -9, -18, Ev3Constants.Opcode.WRITEF, -21, -32, -8, -28, -15, Ev3Constants.Opcode.READ8, -20, -17, -21, Ev3Constants.Opcode.READ8, -19, -13, -28, -15, -19, -32, -21, Ev3Constants.Opcode.WRITE8, -27, Ev3Constants.Opcode.MAILBOX_READY, -17, -25, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, -21, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, -105, Ev3Constants.Opcode.MAILBOX_READY, -23, -23, -26, -23, -105, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, -29, -32, -19, Ev3Constants.Opcode.MAILBOX_READY, -23, -32, -27, -34, -105, -28, Ev3Constants.Opcode.MAILBOX_READY, -22, -22, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.MAILBOX_READY, -105, -26, -27, -105, Ev3Constants.Opcode.MAILBOX_READY, -17, -21, Ev3Constants.Opcode.MAILBOX_READY, -23, -27, Ev3Constants.Opcode.MAILBOX_OPEN, -29, -105, -21, -33, -23, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_SPEED};
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (C0557Jt.A02(this)) {
                    return;
                }
                try {
                    try {
                        this.A00.A0X(c03159l);
                    } catch (C9F e) {
                        Log.e(A00(0, 21, 113), A00(21, 55, 105), e);
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    C0557Jt.A00(th, this);
                }
            }
        });
    }

    private void A0b(InterfaceC0888Wu interfaceC0888Wu) throws C9F {
        this.A0G.A08(interfaceC0888Wu);
        A0c(interfaceC0888Wu);
        interfaceC0888Wu.A4q();
    }

    private void A0c(InterfaceC0888Wu interfaceC0888Wu) throws C9F {
        if (interfaceC0888Wu.A7i() == 2) {
            interfaceC0888Wu.stop();
        }
    }

    private void A0d(C03209q c03209q) {
        this.A06 = c03209q;
    }

    private void A0e(VA va) {
        if (!this.A0K.A0T(va)) {
            return;
        }
        this.A0K.A0M(this.A03);
        A09();
    }

    private void A0f(VA va) throws C9F {
        if (!this.A0K.A0T(va)) {
            return;
        }
        C9V c9vA0F = this.A0K.A0F();
        c9vA0F.A0E(this.A0G.A7O().A01);
        A0i(c9vA0F.A03, c9vA0F.A04);
        if (!this.A0K.A0P()) {
            C9V loadingPeriodHolder = this.A0K.A0C();
            A0P(loadingPeriodHolder.A02.A03);
            A0V(null);
        }
        A09();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0431Ep
    /* renamed from: A0g, reason: merged with bridge method [inline-methods] */
    public final void AAc(VA va) {
        this.A0Q.A9y(10, va).sendToTarget();
    }

    private void A0h(ET et, boolean z, boolean z2) {
        this.A01++;
        A0o(true, z, z2);
        this.A0J.onPrepared();
        this.A07 = et;
        A0N(2);
        et.ADb(this.A0H, true, this);
        this.A0Q.AEi(2);
    }

    private void A0i(TrackGroupArray trackGroupArray, GN gn) {
        this.A0J.ACo(this.A0T, trackGroupArray, gn.A01);
    }

    private void A0j(boolean z) throws C9F {
        ER er = this.A0K.A0G().A02.A04;
        long jA03 = A03(er, this.A05.A0A, true);
        if (jA03 != this.A05.A0A) {
            C9Z c9z = this.A05;
            this.A05 = c9z.A04(er, jA03, c9z.A01);
            if (z) {
                this.A0I.A04(4);
            }
        }
    }

    private void A0k(boolean z) {
        if (this.A05.A08 != z) {
            this.A05 = this.A05.A06(z);
        }
    }

    private void A0l(boolean z) throws C9F {
        this.A09 = false;
        this.A08 = z;
        if (!z) {
            A0H();
            A0J();
        } else if (this.A05.A00 == 3) {
            A0G();
            this.A0Q.AEi(2);
        } else {
            if (this.A05.A00 != 2) {
                return;
            }
            this.A0Q.AEi(2);
        }
    }

    private void A0m(boolean z) throws C9F {
        this.A0B = z;
        if (!this.A0K.A0V(z)) {
            A0j(true);
        }
    }

    private void A0n(boolean z, boolean z2) {
        A0o(true, z, z);
        this.A0I.A03(this.A01 + (z2 ? 1 : 0));
        this.A01 = 0;
        this.A0J.ACg();
        A0N(1);
    }

    private void A0o(boolean z, boolean z2, boolean z3) {
        Object obj;
        long j;
        GN gn;
        ET et;
        this.A0Q.AEE(2);
        this.A09 = false;
        this.A0G.A06();
        this.A03 = 0L;
        for (InterfaceC0888Wu interfaceC0888Wu : this.A0C) {
            try {
                A0b(interfaceC0888Wu);
            } catch (C9F | RuntimeException e) {
                Log.e(A06(0, 21, 43), A06(138, 12, 49), e);
            }
        }
        this.A0C = new InterfaceC0888Wu[0];
        this.A0K.A0O(!z2);
        A0k(false);
        if (z2) {
            this.A04 = null;
        }
        if (z3) {
            this.A0K.A0N(AbstractC03239u.A01);
            Iterator<C9M> it = this.A0R.iterator();
            while (it.hasNext()) {
                it.next().A03.A0A(false);
            }
            this.A0R.clear();
            this.A00 = 0;
        }
        AbstractC03239u abstractC03239u = z3 ? AbstractC03239u.A01 : this.A05.A03;
        if (z3) {
            obj = null;
        } else {
            obj = this.A05.A07;
        }
        ER er = z2 ? new ER(A00()) : this.A05.A04;
        long j2 = -9223372036854775807L;
        if (z2) {
            j = -9223372036854775807L;
        } else {
            j = this.A05.A0A;
        }
        if (!z2) {
            j2 = this.A05.A01;
        }
        int i = this.A05.A00;
        TrackGroupArray trackGroupArray = z3 ? TrackGroupArray.A04 : this.A05.A05;
        if (z3) {
            gn = this.A0O;
        } else {
            gn = this.A05.A06;
        }
        this.A05 = new C9Z(abstractC03239u, obj, er, j, j2, i, false, trackGroupArray, gn);
        if (z && (et = this.A07) != null) {
            et.AEB(this);
            this.A07 = null;
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x000f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A0p(boolean[] r6, int r7) throws com.facebook.ads.redexgen.X.C9F {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.Wu[] r0 = new com.facebook.ads.redexgen.X.InterfaceC0888Wu[r7]
            r5.A0C = r0
            r4 = 0
            com.facebook.ads.redexgen.X.9X r0 = r5.A0K
            com.facebook.ads.redexgen.X.9V r3 = r0.A0G()
            r2 = 0
        Lc:
            com.facebook.ads.redexgen.X.Wu[] r0 = r5.A0T
            int r0 = r0.length
            if (r2 >= r0) goto L24
            com.facebook.ads.redexgen.X.GN r0 = r3.A04
            boolean r0 = r0.A00(r2)
            if (r0 == 0) goto L21
            boolean r1 = r6[r2]
            int r0 = r4 + 1
            r5.A0O(r2, r1, r4)
            r4 = r0
        L21:
            int r2 = r2 + 1
            goto Lc
        L24:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0395Df.A0p(boolean[], int):void");
    }

    private boolean A0q() {
        C9V c9vA0G = this.A0K.A0G();
        long j = c9vA0G.A02.A01;
        if (j != -9223372036854775807L) {
            long playingPeriodDurationUs = this.A05.A0A;
            if (playingPeriodDurationUs >= j) {
                C9V c9v = c9vA0G.A01;
                if (A0W[7].charAt(9) != '8') {
                    throw new RuntimeException();
                }
                String[] strArr = A0W;
                strArr[1] = "YaIhV2LltIG4HuclCS5WOO9hjwkCXeMt";
                strArr[0] = "X0pypN8zwLPsNLuJVHuHfetSc0yM8k9B";
                if (c9v != null) {
                    C9V playingPeriodHolder = c9vA0G.A01;
                    if (!playingPeriodHolder.A06) {
                        C9V playingPeriodHolder2 = c9vA0G.A01;
                        if (playingPeriodHolder2.A02.A04.A01()) {
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean A0r(C9M c9m) {
        if (c9m.A02 == null) {
            Pair<Integer, Long> pairA04 = A04(new C9O(c9m.A03.A08(), c9m.A03.A01(), AnonymousClass99.A00(c9m.A03.A02())), false);
            if (pairA04 == null) {
                return false;
            }
            int iIntValue = ((Integer) pairA04.first).intValue();
            long jLongValue = ((Long) pairA04.second).longValue();
            AbstractC03239u abstractC03239u = this.A05.A03;
            Integer num = (Integer) pairA04.first;
            String[] strArr = A0W;
            String str = strArr[1];
            String str2 = strArr[0];
            int iCharAt = str.charAt(10);
            int index = str2.charAt(10);
            if (iCharAt == index) {
                throw new RuntimeException();
            }
            A0W[6] = "Qe4SjxIsSBa3x6HAW";
            c9m.A01(iIntValue, jLongValue, abstractC03239u.A0A(num.intValue(), this.A0L, true).A03);
        } else {
            int iA04 = this.A05.A03.A04(c9m.A02);
            if (iA04 == -1) {
                return false;
            }
            c9m.A00 = iA04;
        }
        return true;
    }

    private boolean A0s(InterfaceC0888Wu interfaceC0888Wu) {
        C9V c9vA0H = this.A0K.A0H();
        C9V readingPeriodHolder = c9vA0H.A01;
        if (readingPeriodHolder != null) {
            C9V readingPeriodHolder2 = c9vA0H.A01;
            if (readingPeriodHolder2.A06 && interfaceC0888Wu.A8H()) {
                return true;
            }
        }
        return false;
    }

    private boolean A0t(ER er, long j, C9V c9v) {
        if (er.equals(c9v.A02.A04) && c9v.A06) {
            this.A05.A03.A09(c9v.A02.A04.A02, this.A0L);
            int iA04 = this.A0L.A04(j);
            if (iA04 == -1 || this.A0L.A09(iA04) == c9v.A02.A02) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean A0u(boolean z) {
        if (this.A0C.length == 0) {
            return A0q();
        }
        if (!z) {
            return false;
        }
        if (!this.A05.A08) {
            return true;
        }
        C9V c9vA0F = this.A0K.A0F();
        long jA0C = c9vA0F.A0C(!c9vA0F.A02.A05);
        return jA0C == Long.MIN_VALUE || this.A0J.AFF(jA0C - c9vA0F.A08(this.A03), this.A0G.A7O().A01, this.A09);
    }

    @NonNull
    public static Format[] A0v(GJ gj) {
        int length = gj != null ? gj.length() : 0;
        Format[] formatArr = new Format[length];
        String[] strArr = A0W;
        String str = strArr[1];
        String str2 = strArr[0];
        int iCharAt = str.charAt(10);
        int length2 = str2.charAt(10);
        if (iCharAt == length2) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0W;
        strArr2[4] = "X04sVE4WijYjotgv6w3bASzS6";
        strArr2[3] = "U1jCIvxI6fY8JZE6Ili1DHAvIg";
        for (int i = 0; i < length; i++) {
            formatArr[i] = gj.A6o(i);
        }
        return formatArr;
    }

    public final Looper A0w() {
        return this.A0F.getLooper();
    }

    /* JADX WARN: Incorrect condition in loop: B:9:0x0010 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void A0x() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.A0A     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L7
            monitor-exit(r2)
            return
        L7:
            com.facebook.ads.redexgen.X.HQ r1 = r2.A0Q     // Catch: java.lang.Throwable -> L23
            r0 = 7
            r1.AEi(r0)     // Catch: java.lang.Throwable -> L23
            r1 = 0
        Le:
            boolean r0 = r2.A0A     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L18
            r2.wait()     // Catch: java.lang.InterruptedException -> L16 java.lang.Throwable -> L23
            goto Le
        L16:
            r1 = 1
            goto Le
        L18:
            if (r1 == 0) goto L21
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L23
            r0.interrupt()     // Catch: java.lang.Throwable -> L23
        L21:
            monitor-exit(r2)
            return
        L23:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0395Df.A0x():void");
    }

    public final void A0y(AbstractC03239u abstractC03239u, int i, long j) {
        this.A0Q.A9y(3, new C9O(abstractC03239u, i, j)).sendToTarget();
    }

    public final void A0z(ET et, boolean z, boolean z2) {
        this.A0Q.A9x(0, z ? 1 : 0, z2 ? 1 : 0, et).sendToTarget();
    }

    public final void A10(boolean z) {
        this.A0Q.A9w(1, z ? 1 : 0, 0).sendToTarget();
    }

    public final void A11(boolean z) {
        this.A0Q.A9w(6, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.C9C
    public final void AC1(C03049a c03049a) {
        this.A0E.obtainMessage(1, c03049a).sendToTarget();
        A0L(c03049a.A01);
    }

    @Override // com.facebook.ads.redexgen.X.VB
    public final void AC9(VA va) {
        this.A0Q.A9y(9, va).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.ES
    public final void ACb(ET et, AbstractC03239u abstractC03239u, Object obj) {
        this.A0Q.A9y(8, new C9L(et, abstractC03239u, obj)).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03139j
    public final synchronized void AEk(C03159l c03159l) {
        if (this.A0A) {
            Log.w(A06(0, 21, 43), A06(50, 37, 33));
            c03159l.A0A(false);
        } else {
            this.A0Q.A9y(14, c03159l).sendToTarget();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        String strA06 = A06(0, 21, 43);
        try {
            switch (message.what) {
                case 0:
                    A0h((ET) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    A0l(message.arg1 != 0);
                    break;
                case 2:
                    A07();
                    break;
                case 3:
                    A0T((C9O) message.obj);
                    break;
                case 4:
                    A0W((C03049a) message.obj);
                    break;
                case 5:
                    A0d((C03209q) message.obj);
                    break;
                case 6:
                    A0n(message.arg1 != 0, true);
                    break;
                case 7:
                    A0D();
                    return true;
                case 8:
                    A0S((C9L) message.obj);
                    break;
                case 9:
                    A0f((VA) message.obj);
                    break;
                case 10:
                    A0e((VA) message.obj);
                    break;
                case 11:
                    A0E();
                    break;
                case 12:
                    A0M(message.arg1);
                    break;
                case 13:
                    A0m(message.arg1 != 0);
                    break;
                case 14:
                    A0Y((C03159l) message.obj);
                    break;
                case 15:
                    A0a((C03159l) message.obj);
                    break;
                default:
                    return false;
            }
            A0A();
        } catch (C9F e) {
            Log.e(strA06, A06(110, 15, 98), e);
            A0n(false, false);
            this.A0E.obtainMessage(2, e).sendToTarget();
            A0A();
        } catch (IOException e2) {
            Log.e(strA06, A06(125, 13, 51), e2);
            A0n(false, false);
            this.A0E.obtainMessage(2, C9F.A00(e2)).sendToTarget();
            A0A();
        } catch (RuntimeException e3) {
            Log.e(strA06, A06(87, 23, 38), e3);
            A0n(false, false);
            this.A0E.obtainMessage(2, C9F.A02(e3)).sendToTarget();
            A0A();
        }
        return true;
    }
}
