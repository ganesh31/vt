package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Cy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0391Cy implements WG {
    public static byte[] A05;
    public static String[] A06 = {"ilqNaxLa84KwPxLclQkuXaDAjXKjVBay", "YYRGnxFlW9XodSzMr5d0AgWnEUGN8SAb", "TFjL0s25LaCBEteV0vZTEC31LOIwZtzx", "GUmZTVO9tTTKl3Mpcsedxo5lbewk1Lj3", "rxyeYW6RMQKKTnfalukPqNZ2KBfsB6S5", "mDRU4t7MoPNm7z5QI5KjgmazMAxk28NE", "eki8tF0EBXj6l5GM9f5RfEnwS82fHKRK", "1REkWmsZMDj0bgzORsQu3VEtsLn99tZ6"};
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long[] A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C0391Cy A01(long j, long j2, Bb bb, C0492Hc c0492Hc) {
        int iA0H;
        int i = bb.A04;
        int i2 = bb.A03;
        int iA08 = c0492Hc.A08();
        if ((iA08 & 1) != 1 || (iA0H = c0492Hc.A0H()) == 0) {
            return null;
        }
        long jA0F = C0508Hs.A0F(iA0H, i * 1000000, i2);
        if ((iA08 & 6) != 6) {
            return new C0391Cy(j2, bb.A02, jA0F);
        }
        long jA0H = c0492Hc.A0H();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = c0492Hc.A0E();
        }
        if (j != -1 && j != j2 + jA0H) {
            Log.w(A02(27, 10, 25), A02(2, 25, 119) + j + A02(0, 2, 77) + (j2 + jA0H));
        }
        return new C0391Cy(j2, bb.A02, jA0F, jA0H, jArr);
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 111);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-24, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL16, 6, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, 6, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTF, 6, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, 32, 6, -32, -15, -10, -17, Ev3Constants.Opcode.MAILBOX_TEST, -19, -19, -13, -19, -6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.WG
    public final long A7q(long j) {
        long j2 = j - this.A02;
        if (!A8v()) {
            return 0L;
        }
        int i = this.A00;
        String[] strArr = A06;
        if (strArr[5].charAt(8) == strArr[2].charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[5] = "W8nk4dNFk5UYs2ixe7nvUw2jVo0XpVlf";
        strArr2[2] = "94Ku6bJ3HPlMD7WZMvisRyq3A9jYmrd2";
        if (j2 <= i) {
            return 0L;
        }
        double d = (j2 * 256.0d) / this.A01;
        int iA0B = C0508Hs.A0B(this.A04, (long) d, true, true);
        long jA00 = A00(iA0B);
        long j3 = this.A04[iA0B];
        long jA002 = A00(iA0B + 1);
        return Math.round((jA002 - jA00) * (j3 == (iA0B == 99 ? 256L : this.A04[iA0B + 1]) ? 0.0d : (d - j3) / (r8 - j3))) + jA00;
    }

    static {
        A03();
    }

    public C0391Cy(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    public C0391Cy(long j, int i, long j2, long j3, long[] jArr) {
        this.A02 = j;
        this.A00 = i;
        this.A03 = j2;
        this.A01 = j3;
        this.A04 = jArr;
    }

    private long A00(int i) {
        return (this.A03 * i) / 100;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final long A6Y() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final C0356Bd A7a(long j) {
        double prevScaledPosition;
        if (!A8v()) {
            return new C0356Bd(new C0358Bf(0L, this.A02 + this.A00));
        }
        long jA0E = C0508Hs.A0E(j, 0L, this.A03);
        double d = (jA0E * 100.0d) / this.A03;
        if (d <= 0.0d) {
            prevScaledPosition = 0.0d;
        } else if (d >= 100.0d) {
            prevScaledPosition = 256.0d;
        } else {
            int i = (int) d;
            double prevScaledPosition2 = this.A04[i];
            double d2 = i == 99 ? 256.0d : r5[i + 1];
            double d3 = i;
            String[] strArr = A06;
            if (strArr[1].charAt(15) != strArr[6].charAt(15)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[5] = "OMtgh7AGIO6dejZGwnLWpymQ4IFINQQk";
            strArr2[2] = "IsjlGA9bpSadN6h09kE1zH4HNrdroVjr";
            prevScaledPosition = prevScaledPosition2 + ((d2 - prevScaledPosition2) * (d - d3));
        }
        long jRound = Math.round((prevScaledPosition / 256.0d) * this.A01);
        long positionOffset = this.A00;
        return new C0356Bd(new C0358Bf(jA0E, this.A02 + C0508Hs.A0E(jRound, positionOffset, this.A01 - 1)));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0357Be
    public final boolean A8v() {
        return this.A04 != null;
    }
}
