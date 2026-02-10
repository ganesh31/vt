package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: assets/audience_network.dex */
public final class C1 {
    public static byte[] A00;
    public static String[] A01 = {"b", "1fRxwJ5XE31BEFto", "uScK6DjhwaakoKLKywWqQqJcG3f6AUTY", "4Hlq2lRki9cJUEzjlqXKmdMa0dcUUFBD", "g78w6vvkNWOU54nDIB5PtPh0iS7AkCQe", "b", "Krct3XGjvdQG30dTRHyGL58gGhCYlC87", "LauCO"};
    public static final int A02;
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Pair<long[], long[]> A05(WE we) {
        WD wdA07;
        if (we == null || (wdA07 = we.A07(AbstractC0369Bw.A0P)) == null) {
            return Pair.create(null, null);
        }
        C0492Hc c0492Hc = wdA07.A00;
        c0492Hc.A0Y(8);
        int iA01 = AbstractC0369Bw.A01(c0492Hc.A08());
        int iA0H = c0492Hc.A0H();
        long[] jArr = new long[iA0H];
        long[] jArr2 = new long[iA0H];
        for (int i = 0; i < iA0H; i++) {
            jArr[i] = iA01 == 1 ? c0492Hc.A0N() : c0492Hc.A0M();
            jArr2[i] = iA01 == 1 ? c0492Hc.A0L() : c0492Hc.A08();
            if (c0492Hc.A0U() != 1) {
                throw new IllegalArgumentException(A0I(272, 23, 92));
            }
            c0492Hc.A0Z(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0 A0B(C0492Hc c0492Hc) {
        long jA0M;
        c0492Hc.A0Y(8);
        int iA01 = AbstractC0369Bw.A01(c0492Hc.A08());
        c0492Hc.A0Z(iA01 == 0 ? 8 : 16);
        int iA08 = c0492Hc.A08();
        c0492Hc.A0Z(4);
        boolean z = true;
        String[] strArr = A01;
        if (strArr[0].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "r";
        strArr2[5] = "s";
        int iA06 = c0492Hc.A06();
        int i = iA01 == 0 ? 4 : 8;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            if (c0492Hc.A00[iA06 + i2] != -1) {
                z = false;
                break;
            }
            i2++;
        }
        if (z) {
            c0492Hc.A0Z(i);
            jA0M = -9223372036854775807L;
        } else {
            jA0M = iA01 == 0 ? c0492Hc.A0M() : c0492Hc.A0N();
            if (jA0M == 0) {
                jA0M = -9223372036854775807L;
            }
        }
        c0492Hc.A0Z(16);
        int iA082 = c0492Hc.A08();
        int iA083 = c0492Hc.A08();
        c0492Hc.A0Z(4);
        int iA084 = c0492Hc.A08();
        int iA085 = c0492Hc.A08();
        return new C0(iA08, jA0M, (iA082 == 0 && iA083 == 65536 && iA084 == (-65536) && iA085 == 0) ? 90 : (iA082 == 0 && iA083 == (-65536) && iA084 == 65536 && iA085 == 0) ? 270 : (iA082 == (-65536) && iA083 == 0 && iA084 == 0 && iA085 == (-65536)) ? 180 : 0);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 33 out of bounds for length 25
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static CH A0C(WE we, WD wd, long j, DrmInitData drmInitData, boolean z, boolean z2) throws C9Y {
        long j2 = j;
        WE weA06 = we.A06(AbstractC0369Bw.A0e);
        int iA02 = A02(weA06.A07(AbstractC0369Bw.A0W).A00);
        if (iA02 == -1) {
            return null;
        }
        C0 c0A0B = A0B(we.A07(AbstractC0369Bw.A1K).A00);
        if (j2 == -9223372036854775807L) {
            j2 = c0A0B.A02;
        }
        long jA04 = A04(wd.A00);
        if (A01[6].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        A01[7] = "VRI";
        long jA0F = j2 == -9223372036854775807L ? -9223372036854775807L : C0508Hs.A0F(j2, 1000000L, jA04);
        WE weA062 = weA06.A06(AbstractC0369Bw.A0i).A06(AbstractC0369Bw.A17);
        Pair<Long, String> pairA06 = A06(weA06.A07(AbstractC0369Bw.A0d).A00);
        C0372Bz c0372BzA0A = A0A(weA062.A07(AbstractC0369Bw.A1B).A00, c0A0B.A00, c0A0B.A01, (String) pairA06.second, drmInitData, z2);
        long[] jArr = null;
        long[] jArr2 = null;
        if (!z) {
            Pair<long[], long[]> pairA05 = A05(we.A06(AbstractC0369Bw.A0O));
            jArr = (long[]) pairA05.first;
            jArr2 = (long[]) pairA05.second;
        }
        if (c0372BzA0A.A02 == null) {
            return null;
        }
        return new CH(c0A0B.A00, iA02, ((Long) pairA06.first).longValue(), jA04, jA0F, c0372BzA0A.A02, c0372BzA0A.A01, c0372BzA0A.A03, c0372BzA0A.A00, jArr, jArr2);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static CI A0D(C0492Hc c0492Hc, int i, int i2, String str) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            c0492Hc.A0Y(i3);
            int iA08 = c0492Hc.A08();
            if (c0492Hc.A08() == AbstractC0369Bw.A1H) {
                int iA01 = AbstractC0369Bw.A01(c0492Hc.A08());
                c0492Hc.A0Z(1);
                int i4 = 0;
                int i5 = 0;
                if (iA01 == 0) {
                    c0492Hc.A0Z(1);
                } else {
                    int iA0E = c0492Hc.A0E();
                    i4 = (iA0E & 240) >> 4;
                    i5 = iA0E & 15;
                }
                boolean z = c0492Hc.A0E() == 1;
                int iA0E2 = c0492Hc.A0E();
                byte[] bArr = new byte[16];
                c0492Hc.A0c(bArr, 0, bArr.length);
                byte[] bArr2 = null;
                if (z && iA0E2 == 0) {
                    int iA0E3 = c0492Hc.A0E();
                    if (A01[3].charAt(18) == 'y') {
                        throw new RuntimeException();
                    }
                    A01[6] = "4wz2pNpdOED2I1F7uwyPx7ja9AIbtNj6";
                    bArr2 = new byte[iA0E3];
                    c0492Hc.A0c(bArr2, 0, iA0E3);
                }
                return new CI(z, str, iA0E2, bArr, i4, i5, bArr2);
            }
            i3 += iA08;
        }
        return null;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 40 out of bounds for length 40
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.CK A0E(com.facebook.ads.redexgen.X.CH r37, com.facebook.ads.redexgen.X.WE r38, com.facebook.ads.redexgen.X.BZ r39) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1.A0E(com.facebook.ads.redexgen.X.CH, com.facebook.ads.redexgen.X.WE, com.facebook.ads.redexgen.X.BZ):com.facebook.ads.redexgen.X.CK");
    }

    public static String A0I(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A00 = new byte[]{Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.OUTPUT_RESET, -107, -99, Ev3Constants.Opcode.COM_READ, -103, -98, -103, -98, -105, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.COM_READ, -99, -96, -100, -107, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.UI_DRAW, -103, -99, -107, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.COM_READ, -99, -96, Ev3Constants.Opcode.JR_LTEQ8, -107, -100, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GT32, -100, Ev3Constants.Opcode.TIMER_READ_US, -105, Ev3Constants.Opcode.BP3, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -104, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -104, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP3, -105, -102, -106, Ev3Constants.Opcode.TIMER_READ_US, -99, Ev3Constants.Opcode.JR_NEQF, -104, Ev3Constants.Opcode.JR_EQ16, -110, -97, -104, -107, Ev3Constants.Opcode.CP_GT32, -96, -108, -26, Ev3Constants.Opcode.MAILBOX_WRITE, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_CLOSE, -31, Ev3Constants.Opcode.MAILBOX_WRITE, -25, -24, Ev3Constants.Opcode.COM_TEST, -31, -28, -72, Ev3Constants.Opcode.MAILBOX_WRITE, -32, -24, Ev3Constants.Opcode.COM_TEST, -73, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_TEST, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, -25, -108, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_EQ8, -98, Ev3Constants.Opcode.COM_READ, -103, Ev3Constants.Opcode.MATH, -107, -102, -107, -102, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, 127, Ev3Constants.Opcode.OUTPUT_SPEED, -102, Ev3Constants.Opcode.TIMER_READ_US, -108, -98, -101, -102, -107, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.MATH, -96, -107, -101, -102, 127, Ev3Constants.Opcode.MATH, -103, -100, -104, Ev3Constants.Opcode.COM_READ, -97, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP1, 127, -99, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READ, -97, Ev3Constants.Opcode.OUTPUT_POWER, -99, Ev3Constants.Opcode.CP_LTEQ32, -101, -102, -97, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.OUTPUT_RESET, -97, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, -101, -102, -97, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.CP_LTEQ32, -102, Ev3Constants.Opcode.OUTPUT_SPEED, -101, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READY, -105, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -97, Ev3Constants.Opcode.OUTPUT_READY, -98, Ev3Constants.Opcode.CP_LTEQ32, -105, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, -103, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.OUTPUT_TEST, -105, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_RESET, -101, Ev3Constants.Opcode.JR_LT8, -102, -65, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.FILE, -65, Ev3Constants.Opcode.ARRAY_APPEND, -70, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, -74, -65, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -67, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.JR_NEQ16, -73, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -68, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.ARRAY_READ, -31, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READY, -30, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, Ev3Constants.Opcode.TIMER_READ_US, -30, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READY, -33, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READ_US, -29, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READ_US, -30, Ev3Constants.Opcode.MAILBOX_OPEN, -23, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_TEST, -34, -31, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READY, -29, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MAILBOX_WRITE, -34, -32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -33, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.COM_READY, -103, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_WRITE, -107, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.CP_NEQ8, -107, -107, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.CP_EQ8, -103, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MATH, -101, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STOP, -99, -101, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_LTF, -99, -101, Ev3Constants.Opcode.OUTPUT_POLARITY, -97, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -101, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_READ, -73, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READ, -69, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -74, -75, Ev3Constants.Opcode.JR_LTEQ32, -65, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -73, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQF, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.UI_DRAW, -127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP_SET, -127, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.OUTPUT_POLARITY, -74, -74, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_LTEQ16, -66, Ev3Constants.Opcode.JR_NEQF, -73, -69, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_NEQF, -70, -66, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -96, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.MEMORY_WRITE, -110, -127, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MEMORY_WRITE, -128, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.MAILBOX_WRITE, -19, Ev3Constants.Opcode.MAILBOX_READY, -31, -25, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.MAILBOX_WRITE, -28, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.JR_GTEQF, -128, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.JR_GTEQ16, -30, -10, -27, -22, -16, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -26, -30, -28, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -127, -107, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.CP_LTEQ8, -127, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.BP_SET, -127, -108, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.WRITEF, -29, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, -99, Ev3Constants.Opcode.MAILBOX_TEST, -34, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_TEST, -71, Ev3Constants.Opcode.WRITE16, -68, Ev3Constants.Opcode.ARRAY, -57, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.READ32, -71, Ev3Constants.Opcode.WRITEF, -21, -1, -18, -13, -7, -71, 0, -8, -18, -72, -18, -2, -3, -96, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_EQ32, -75, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.MAILBOX_READY, -16, -33, -28, -22, Ev3Constants.Opcode.OUTPUT_READY, -15, -23, -33, Ev3Constants.Opcode.OUTPUT_TEST, -33, -17, -18, Ev3Constants.Opcode.OUTPUT_TEST, -29, -33, -74, -21, -19, -22, -31, -28, -25, -32, -72, -25, Ev3Constants.Opcode.MAILBOX_CLOSE, -19, -69, -70, -69, Ev3Constants.Opcode.BP1, -17, -18, -17, -1, -65, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ32, -65, -65, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_GET, -71, Ev3Constants.Opcode.WRITEF, -32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READF, -127, Ev3Constants.Opcode.BP2, -127, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.BP_SET, -128, Ev3Constants.Opcode.MOVEF_F, -128, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.BP0, -110, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.BP_SET, -128, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_BUTTON, -128, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_READ, -104, -12, -20, -5, -24, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.TIMER_READ, -8, -24, -19, -18, Ev3Constants.Opcode.OUTPUT_SPEED, -26, -7, -12, -14, Ev3Constants.Opcode.OUTPUT_SPEED, -18, -8, Ev3Constants.Opcode.OUTPUT_SPEED, -14, -26, -13, -23, -26, -7, -12, -9, -2, -8, -12, -6, -13, -31, -29, Ev3Constants.Opcode.COM_READY, -30, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -71, Ev3Constants.Opcode.FILENAME, -73, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.FILENAME, -74, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.ARRAY_READ, -74, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -68, Ev3Constants.Opcode.INFO, -128, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -67, -67, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.RANDOM, -127, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.CP_LTF, -128, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.JR_GTEQF, -21, -34, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -28, Ev3Constants.Opcode.OUTPUT_POWER, -19, Ev3Constants.Opcode.OUTPUT_RESET, -21, -29, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OUTPUT_STOP, -28, -29, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STOP, -21, -27, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -108, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.KEEP_ALIVE, -102, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -103, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.CP_GTEQ16, -102, -103, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -101, Ev3Constants.Opcode.JR_LT8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 36 out of bounds for length 35
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A0K(com.facebook.ads.redexgen.X.C0492Hc r26, int r27, int r28, int r29, int r30, int r31, com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r32, com.facebook.ads.redexgen.X.C0372Bz r33, int r34) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1.A0K(com.facebook.ads.redexgen.X.Hc, int, int, int, int, int, com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData, com.facebook.ads.redexgen.X.Bz, int):void");
    }

    static {
        A0J();
        A08 = C0508Hs.A08(A0I(696, 4, 49));
        A05 = C0508Hs.A08(A0I(662, 4, 118));
        A07 = C0508Hs.A08(A0I(692, 4, 67));
        A04 = C0508Hs.A08(A0I(636, 4, 12));
        A06 = C0508Hs.A08(A0I(666, 4, 95));
        A02 = C0508Hs.A08(A0I(TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO, 4, 15));
        A03 = C0508Hs.A08(A0I(632, 4, 120));
    }

    public static float A00(C0492Hc c0492Hc, int i) {
        c0492Hc.A0Y(i + 8);
        int vSpacing = c0492Hc.A0H();
        int hSpacing = c0492Hc.A0H();
        return vSpacing / hSpacing;
    }

    public static int A01(C0492Hc c0492Hc) {
        int iA0E = c0492Hc.A0E();
        int size = iA0E & WorkQueueKt.MASK;
        while ((iA0E & 128) == 128) {
            iA0E = c0492Hc.A0E();
            int currentByte = iA0E & WorkQueueKt.MASK;
            size = (size << 7) | currentByte;
        }
        return size;
    }

    public static int A02(C0492Hc c0492Hc) {
        c0492Hc.A0Y(16);
        int iA08 = c0492Hc.A08();
        int trackType = A05;
        if (iA08 == trackType) {
            return 1;
        }
        int trackType2 = A08;
        if (iA08 == trackType2) {
            return 2;
        }
        int trackType3 = A07;
        if (iA08 == trackType3) {
            return 3;
        }
        int trackType4 = A04;
        if (iA08 == trackType4) {
            return 3;
        }
        int trackType5 = A06;
        if (iA08 == trackType5) {
            return 3;
        }
        int trackType6 = A02;
        if (iA08 == trackType6) {
            return 3;
        }
        int trackType7 = A03;
        if (iA08 == trackType7) {
            return 4;
        }
        return -1;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0006 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A03(com.facebook.ads.redexgen.X.C0492Hc r7, int r8, int r9) {
        /*
            int r3 = r7.A06()
        L4:
            int r0 = r3 - r8
            if (r0 >= r9) goto L48
            r7.A0Y(r3)
            int r6 = r7.A08()
            if (r6 <= 0) goto L46
            r4 = 1
        L12:
            r5 = 574(0x23e, float:8.04E-43)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C1.A01
            r0 = 4
            r1 = r1[r0]
            r0 = 24
            char r1 = r1.charAt(r0)
            r0 = 105(0x69, float:1.47E-43)
            if (r1 == r0) goto L29
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L29:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C1.A01
            java.lang.String r1 = "NygnrBLA11LVP9MJCR7n8rNii2RIBIyr"
            r0 = 4
            r2[r0] = r1
            r1 = 32
            r0 = 87
            java.lang.String r0 = A0I(r5, r1, r0)
            com.facebook.ads.redexgen.X.HD.A05(r4, r0)
            int r1 = r7.A08()
            int r0 = com.facebook.ads.redexgen.X.AbstractC0369Bw.A0T
            if (r1 != r0) goto L44
            return r3
        L44:
            int r3 = r3 + r6
            goto L4
        L46:
            r4 = 0
            goto L12
        L48:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1.A03(com.facebook.ads.redexgen.X.Hc, int, int):int");
    }

    public static long A04(C0492Hc c0492Hc) {
        int fullAtom = 8;
        c0492Hc.A0Y(8);
        if (AbstractC0369Bw.A01(c0492Hc.A08()) != 0) {
            fullAtom = 16;
        }
        c0492Hc.A0Z(fullAtom);
        int fullAtom2 = A01[1].length();
        if (fullAtom2 == 12) {
            throw new RuntimeException();
        }
        A01[7] = "3W9G8I03JPUdsev";
        return c0492Hc.A0M();
    }

    public static Pair<Long, String> A06(C0492Hc c0492Hc) {
        c0492Hc.A0Y(8);
        int fullAtom = AbstractC0369Bw.A01(c0492Hc.A08());
        int languageCode = fullAtom == 0 ? 8 : 16;
        c0492Hc.A0Z(languageCode);
        long jA0M = c0492Hc.A0M();
        int version = fullAtom == 0 ? 4 : 8;
        c0492Hc.A0Z(version);
        int iA0I = c0492Hc.A0I();
        StringBuilder sb = new StringBuilder();
        sb.append(A0I(0, 0, 85));
        int languageCode2 = iA0I >> 10;
        sb.append((char) ((languageCode2 & 31) + 96));
        int languageCode3 = iA0I >> 5;
        sb.append((char) ((languageCode3 & 31) + 96));
        int languageCode4 = iA0I & 31;
        sb.append((char) (languageCode4 + 96));
        return Pair.create(Long.valueOf(jA0M), sb.toString());
    }

    public static Pair<String, byte[]> A07(C0492Hc c0492Hc, int i) {
        c0492Hc.A0Y(i + 8 + 4);
        c0492Hc.A0Z(1);
        A01(c0492Hc);
        c0492Hc.A0Z(2);
        int iA0E = c0492Hc.A0E();
        if ((iA0E & 128) != 0) {
            c0492Hc.A0Z(2);
        }
        int i2 = iA0E & 64;
        if (A01[6].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        A01[4] = "xKeFRQRG14ulCThjCTH6nGG5i69swr7b";
        if (i2 != 0) {
            c0492Hc.A0Z(c0492Hc.A0I());
        }
        if ((iA0E & 32) != 0) {
            c0492Hc.A0Z(2);
        }
        c0492Hc.A0Z(1);
        A01(c0492Hc);
        String mimeType = HV.A03(c0492Hc.A0E());
        if (A0I(482, 10, 95).equals(mimeType) || A0I(501, 13, 123).equals(mimeType) || A0I(ErrorMessages.ERROR_BLUETOOTH_COULD_NOT_FIT_ELEMENT_IN_BYTE, 16, 48).equals(mimeType)) {
            Pair<String, byte[]> pairCreate = Pair.create(mimeType, null);
            int objectTypeIndication = A01[6].charAt(18);
            if (objectTypeIndication != 121) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "4";
            strArr[5] = "i";
            return pairCreate;
        }
        c0492Hc.A0Z(12);
        c0492Hc.A0Z(1);
        int flags = A01(c0492Hc);
        byte[] bArr = new byte[flags];
        c0492Hc.A0c(bArr, 0, flags);
        return Pair.create(mimeType, bArr);
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0008 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<java.lang.Integer, com.facebook.ads.redexgen.X.CI> A08(com.facebook.ads.redexgen.X.C0492Hc r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1.A08(com.facebook.ads.redexgen.X.Hc, int, int):android.util.Pair");
    }

    public static Pair<Integer, CI> A09(C0492Hc c0492Hc, int i, int i2) {
        Pair<Integer, CI> pairA08;
        int iA06 = c0492Hc.A06();
        while (true) {
            int i3 = iA06 - i;
            if (A01[3].charAt(18) == 'y') {
                throw new RuntimeException();
            }
            A01[6] = "VuSqoU71mDFleviScFynwgGpV5GSmBmr";
            if (i3 < i2) {
                c0492Hc.A0Y(iA06);
                int iA08 = c0492Hc.A08();
                HD.A05(iA08 > 0, A0I(574, 32, 87));
                int childAtomSize = c0492Hc.A08();
                int childPosition = AbstractC0369Bw.A14;
                if (childAtomSize == childPosition && (pairA08 = A08(c0492Hc, iA06, iA08)) != null) {
                    return pairA08;
                }
                iA06 += iA08;
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.C0372Bz A0A(com.facebook.ads.redexgen.X.C0492Hc r18, int r19, int r20, java.lang.String r21, com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r22, boolean r23) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1.A0A(com.facebook.ads.redexgen.X.Hc, int, int, java.lang.String, com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData, boolean):com.facebook.ads.redexgen.X.Bz");
    }

    public static Metadata A0F(WD wd, boolean z) {
        if (z) {
            return null;
        }
        C0492Hc c0492Hc = wd.A00;
        c0492Hc.A0Y(8);
        while (c0492Hc.A04() >= 8) {
            int atomPosition = c0492Hc.A06();
            int iA08 = c0492Hc.A08();
            if (c0492Hc.A08() == AbstractC0369Bw.A0h) {
                c0492Hc.A0Y(atomPosition);
                return A0H(c0492Hc, atomPosition + iA08);
            }
            c0492Hc.A0Z(iA08 - 8);
        }
        return null;
    }

    public static Metadata A0G(C0492Hc c0492Hc, int i) {
        c0492Hc.A0Z(8);
        ArrayList arrayList = new ArrayList();
        while (c0492Hc.A06() < i) {
            Metadata.Entry entryA01 = C9.A01(c0492Hc);
            if (entryA01 != null) {
                arrayList.add(entryA01);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Metadata A0H(C0492Hc c0492Hc, int i) {
        c0492Hc.A0Z(12);
        while (true) {
            int iA06 = c0492Hc.A06();
            if (A01[2].charAt(2) == 't') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "B";
            strArr[5] = "e";
            if (iA06 < i) {
                int iA062 = c0492Hc.A06();
                int atomType = c0492Hc.A08();
                int atomSize = c0492Hc.A08();
                int atomPosition = AbstractC0369Bw.A0a;
                if (atomSize == atomPosition) {
                    c0492Hc.A0Y(iA062);
                    return A0G(c0492Hc, iA062 + atomType);
                }
                int atomPosition2 = atomType - 8;
                c0492Hc.A0Z(atomPosition2);
            } else {
                return null;
            }
        }
    }

    public static void A0L(C0492Hc c0492Hc, int i, int i2, int i3, int i4, String str, C0372Bz c0372Bz) throws C9Y {
        String strA0I;
        c0492Hc.A0Y(i2 + 8 + 8);
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i == AbstractC0369Bw.A03) {
            strA0I = A0I(295, 20, 18);
        } else if (i == AbstractC0369Bw.A1P) {
            strA0I = A0I(388, 28, 55);
            int i5 = (i3 - 8) - 8;
            byte[] bArr = new byte[i5];
            c0492Hc.A0c(bArr, 0, i5);
            listSingletonList = Collections.singletonList(bArr);
        } else if (i == AbstractC0369Bw.A1X) {
            strA0I = A0I(367, 21, 9);
        } else if (i == AbstractC0369Bw.A19) {
            strA0I = A0I(295, 20, 18);
            j = 0;
        } else if (i == AbstractC0369Bw.A0A) {
            strA0I = A0I(342, 25, 56);
            c0372Bz.A01 = 1;
        } else {
            throw new IllegalStateException();
        }
        c0372Bz.A02 = Format.A09(Integer.toString(i4), strA0I, null, -1, 0, str, -1, null, j, listSingletonList);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x019c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A0M(com.facebook.ads.redexgen.X.C0492Hc r31, int r32, int r33, int r34, int r35, java.lang.String r36, boolean r37, com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData r38, com.facebook.ads.redexgen.X.C0372Bz r39, int r40) throws com.facebook.ads.redexgen.X.C9Y {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1.A0M(com.facebook.ads.redexgen.X.Hc, int, int, int, int, java.lang.String, boolean, com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData, com.facebook.ads.redexgen.X.Bz, int):void");
    }

    public static boolean A0N(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        int latestDelayIndex = C0508Hs.A06(3, 0, length);
        int lastIndex = jArr.length;
        return jArr[0] <= j2 && j2 < jArr[latestDelayIndex] && jArr[C0508Hs.A06(lastIndex - 3, 0, length)] < j3 && j3 <= j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] A0O(com.facebook.ads.redexgen.X.C0492Hc r7, int r8, int r9) {
        /*
            int r3 = r8 + 8
        L2:
            int r4 = r3 - r8
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C1.A01
            r0 = 0
            r1 = r2[r0]
            r0 = 5
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L1c
        L16:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L1c:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C1.A01
            java.lang.String r1 = "hiyhCkw83qioTZht4ycME2aPtqNlSya0"
            r0 = 2
            r2[r0] = r1
            if (r4 >= r9) goto L59
            r7.A0Y(r3)
            int r6 = r7.A08()
            int r5 = r7.A08()
            int r4 = com.facebook.ads.redexgen.X.AbstractC0369Bw.A0r
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C1.A01
            r0 = 2
            r1 = r1[r0]
            r0 = 2
            char r1 = r1.charAt(r0)
            r0 = 116(0x74, float:1.63E-43)
            if (r1 == r0) goto L16
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C1.A01
            java.lang.String r1 = "K"
            r0 = 0
            r2[r0] = r1
            java.lang.String r1 = "V"
            r0 = 5
            r2[r0] = r1
            if (r5 != r4) goto L57
            byte[] r1 = r7.A00
            int r0 = r3 + r6
            byte[] r0 = java.util.Arrays.copyOfRange(r1, r3, r0)
            return r0
        L57:
            int r3 = r3 + r6
            goto L2
        L59:
            r3 = 0
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C1.A01
            r0 = 4
            r1 = r1[r0]
            r0 = 24
            char r1 = r1.charAt(r0)
            r0 = 105(0x69, float:1.47E-43)
            if (r1 == r0) goto L6a
            return r3
        L6a:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C1.A01
            java.lang.String r1 = "op0Xll27WP2wTMdM3NyEU8fL7oyu7ROp"
            r0 = 6
            r2[r0] = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C1.A0O(com.facebook.ads.redexgen.X.Hc, int, int):byte[]");
    }
}
