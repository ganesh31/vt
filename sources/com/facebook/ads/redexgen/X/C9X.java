package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.9X, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C9X {
    public static String[] A0C = {"Lb1", "HAO", "yCHPPE9w0w81YCKuxFE6L9DmrxkJ2tU0", "DWgdxvM8Y7BV8jWWEqdgbbwmU3UKZQmt", "Bgm", "OOw1FrSehBTCipzYy8xUBx5", "Tcr4i3yvYCwS9F", "vvoyvovICPFY35FJOKkJE7b"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C9V A04;
    public C9V A05;
    public C9V A06;
    public AbstractC03239u A07;
    public Object A08;
    public boolean A09;
    public final C03219s A0A = new C03219s();
    public final C03229t A0B = new C03229t();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C9W A02(int i, long j, long j2) {
        ER er = new ER(i, j2);
        this.A07.A09(er.A02, this.A0A);
        int iA04 = this.A0A.A04(j);
        long jA09 = iA04 == -1 ? Long.MIN_VALUE : this.A0A.A09(iA04);
        boolean zA0A = A0A(er, jA09);
        return new C9W(er, j, jA09, -9223372036854775807L, jA09 == Long.MIN_VALUE ? this.A0A.A07() : jA09, zA0A, A0B(er, zA0A));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0173  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.facebook.ads.redexgen.X.C9W A03(com.facebook.ads.redexgen.X.C9V r15, long r16) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C9X.A03(com.facebook.ads.redexgen.X.9V, long):com.facebook.ads.redexgen.X.9W");
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C9W A04(C9W c9w, ER er) {
        long j = c9w.A03;
        long j2 = c9w.A02;
        boolean zA0A = A0A(er, j2);
        boolean zA0B = A0B(er, zA0A);
        this.A07.A09(er.A02, this.A0A);
        return new C9W(er, j, j2, c9w.A00, er.A01() ? this.A0A.A0A(er.A00, er.A01) : j2 == Long.MIN_VALUE ? this.A0A.A07() : j2, zA0A, zA0B);
    }

    private long A00(int i) {
        int oldFrontPeriodIndex;
        Object obj = this.A07.A0A(i, this.A0A, true).A03;
        int holderWindowIndex = this.A0A.A00;
        Object obj2 = this.A08;
        if (obj2 != null && (oldFrontPeriodIndex = this.A07.A04(obj2)) != -1 && this.A07.A09(oldFrontPeriodIndex, this.A0A).A00 == holderWindowIndex) {
            return this.A03;
        }
        for (C9V c9vA0E = A0E(); c9vA0E != null; c9vA0E = c9vA0E.A01) {
            Object periodUid = c9vA0E.A09;
            if (periodUid.equals(obj)) {
                return c9vA0E.A02.A04.A03;
            }
        }
        for (C9V c9vA0E2 = A0E(); c9vA0E2 != null; c9vA0E2 = c9vA0E2.A01) {
            AbstractC03239u abstractC03239u = this.A07;
            Object periodUid2 = c9vA0E2.A09;
            int iA04 = abstractC03239u.A04(periodUid2);
            if (iA04 != -1 && this.A07.A09(iA04, this.A0A).A00 == holderWindowIndex) {
                return c9vA0E2.A02.A04.A03;
            }
        }
        long j = this.A02;
        this.A02 = 1 + j;
        return j;
    }

    private C9W A01(int i, int i2, int i3, long j, long j2) {
        long jA06;
        ER er = new ER(i, i2, i3, j2);
        boolean zA0A = A0A(er, Long.MIN_VALUE);
        boolean zA0B = A0B(er, zA0A);
        long jA0A = this.A07.A09(er.A02, this.A0A).A0A(er.A00, er.A01);
        if (i3 == this.A0A.A02(i2)) {
            jA06 = this.A0A.A06();
        } else {
            jA06 = 0;
        }
        return new C9W(er, jA06, Long.MIN_VALUE, j, jA0A, zA0A, zA0B);
    }

    private C9W A05(C9Z c9z) {
        return A06(c9z.A04, c9z.A01, c9z.A02);
    }

    private C9W A06(ER er, long j, long j2) {
        this.A07.A09(er.A02, this.A0A);
        if (er.A01()) {
            if (!this.A0A.A0E(er.A00, er.A01)) {
                return null;
            }
            return A01(er.A02, er.A00, er.A01, j, er.A03);
        }
        return A02(er.A02, j2, er.A03);
    }

    private ER A07(int i, long j, long j2) {
        this.A07.A09(i, this.A0A);
        int iA05 = this.A0A.A05(j);
        if (iA05 == -1) {
            return new ER(i, j2);
        }
        return new ER(i, iA05, this.A0A.A02(iA05), j2);
    }

    /* JADX WARN: Incorrect condition in loop: B:7:0x001e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A08() {
        /*
            r13 = this;
            com.facebook.ads.redexgen.X.9V r3 = r13.A0E()
            r6 = 1
            if (r3 != 0) goto L8
            return r6
        L8:
            com.facebook.ads.redexgen.X.9u r7 = r13.A07
            com.facebook.ads.redexgen.X.9W r0 = r3.A02
            com.facebook.ads.redexgen.X.ER r0 = r0.A04
            int r8 = r0.A02
            com.facebook.ads.redexgen.X.9s r9 = r13.A0A
            com.facebook.ads.redexgen.X.9t r10 = r13.A0B
            int r11 = r13.A01
            boolean r12 = r13.A09
            int r5 = r7.A03(r8, r9, r10, r11, r12)
        L1c:
            com.facebook.ads.redexgen.X.9V r0 = r3.A01
            if (r0 == 0) goto L29
            com.facebook.ads.redexgen.X.9W r0 = r3.A02
            boolean r0 = r0.A06
            if (r0 != 0) goto L29
            com.facebook.ads.redexgen.X.9V r3 = r3.A01
            goto L1c
        L29:
            r0 = -1
            if (r5 == r0) goto L5b
            com.facebook.ads.redexgen.X.9V r0 = r3.A01
            if (r0 == 0) goto L5b
            com.facebook.ads.redexgen.X.9V r0 = r3.A01
            com.facebook.ads.redexgen.X.9W r0 = r0.A02
            com.facebook.ads.redexgen.X.ER r0 = r0.A04
            int r4 = r0.A02
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C9X.A0C
            r0 = 3
            r1 = r1[r0]
            r0 = 17
            char r1 = r1.charAt(r0)
            r0 = 113(0x71, float:1.58E-43)
            if (r1 == r0) goto L4d
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L4d:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C9X.A0C
            java.lang.String r1 = "04e"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "fTm"
            r0 = 1
            r2[r0] = r1
            if (r4 == r5) goto L76
        L5b:
            boolean r2 = r13.A0S(r3)
            com.facebook.ads.redexgen.X.9W r1 = r3.A02
            com.facebook.ads.redexgen.X.9W r0 = r3.A02
            com.facebook.ads.redexgen.X.ER r0 = r0.A04
            com.facebook.ads.redexgen.X.9W r0 = r13.A04(r1, r0)
            r3.A02 = r0
            if (r2 == 0) goto L73
            boolean r0 = r13.A0P()
            if (r0 != 0) goto L74
        L73:
            return r6
        L74:
            r6 = 0
            goto L73
        L76:
            com.facebook.ads.redexgen.X.9V r3 = r3.A01
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C9X.A08():boolean");
    }

    private boolean A09(C9V c9v, C9W c9w) {
        C9W c9w2 = c9v.A02;
        return c9w2.A03 == c9w.A03 && c9w2.A02 == c9w.A02 && c9w2.A04.equals(c9w.A04);
    }

    private boolean A0A(ER er, long j) {
        int adGroupCount = this.A07.A09(er.A02, this.A0A).A00();
        if (adGroupCount == 0) {
            return true;
        }
        int i = adGroupCount - 1;
        boolean zA01 = er.A01();
        if (this.A0A.A09(i) != Long.MIN_VALUE) {
            return !zA01 && j == Long.MIN_VALUE;
        }
        int postrollAdCount = this.A0A.A01(i);
        if (A0C[3].charAt(17) != 'q') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "dZB";
        strArr[1] = "bbK";
        if (postrollAdCount == -1) {
            return false;
        }
        if (((zA01 && er.A00 == i && er.A01 == postrollAdCount + (-1)) ? 1 : 0) == 0) {
            return !zA01 && this.A0A.A02(i) == postrollAdCount;
        }
        return true;
    }

    private boolean A0B(ER er, boolean z) {
        return !this.A07.A0B(this.A07.A09(er.A02, this.A0A).A00, this.A0B).A08 && this.A07.A0F(er.A02, this.A0A, this.A0B, this.A01, this.A09) && z;
    }

    public final C9V A0C() {
        C9V c9v = this.A05;
        if (c9v != null) {
            if (c9v == this.A06) {
                this.A06 = c9v.A01;
            }
            this.A05.A0D();
            this.A00--;
            if (this.A00 == 0) {
                this.A04 = null;
                this.A08 = this.A05.A09;
                this.A03 = this.A05.A02.A04.A03;
            }
            C9V c9v2 = this.A05.A01;
            if (A0C[3].charAt(17) != 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[5] = "umGBE5C5CuHWhY73AVgogVf";
            strArr[7] = "vM8t2ZsrAby17UFg4572Zd2";
            this.A05 = c9v2;
        } else {
            C9V c9v3 = this.A04;
            this.A05 = c9v3;
            this.A06 = c9v3;
        }
        return this.A05;
    }

    public final C9V A0D() {
        C9V c9v = this.A06;
        HD.A04((c9v == null || c9v.A01 == null) ? false : true);
        this.A06 = this.A06.A01;
        return this.A06;
    }

    public final C9V A0E() {
        return A0P() ? this.A05 : this.A04;
    }

    public final C9V A0F() {
        return this.A04;
    }

    public final C9V A0G() {
        return this.A05;
    }

    public final C9V A0H() {
        return this.A06;
    }

    @Nullable
    public final C9W A0I(long j, C9Z c9z) {
        C9V c9v = this.A04;
        if (c9v == null) {
            return A05(c9z);
        }
        return A03(c9v, j);
    }

    public final C9W A0J(C9W c9w, int i) {
        return A04(c9w, c9w.A04.A00(i));
    }

    public final VA A0K(InterfaceC03179n[] interfaceC03179nArr, GM gm, GP gp, ET et, Object obj, C9W c9w) {
        long jA07;
        C9V c9v = this.A04;
        if (c9v != null) {
            jA07 = c9v.A07() + this.A04.A02.A01;
            String[] strArr = A0C;
            if (strArr[6].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[5] = "XFCrwzIN7SxWEMf0fznSlHt";
            strArr2[7] = "zDOSpelqL3O1zvPqWZMR4dG";
        } else {
            jA07 = c9w.A03;
        }
        C9V c9v2 = new C9V(interfaceC03179nArr, jA07, gm, gp, et, obj, c9w);
        if (this.A04 != null) {
            HD.A04(A0P());
            this.A04.A01 = c9v2;
        }
        this.A08 = null;
        this.A04 = c9v2;
        this.A00++;
        return c9v2.A08;
    }

    public final ER A0L(int i, long j) {
        return A07(i, j, A00(i));
    }

    public final void A0M(long j) {
        C9V c9v = this.A04;
        if (c9v != null) {
            c9v.A0G(j);
        }
    }

    public final void A0N(AbstractC03239u abstractC03239u) {
        this.A07 = abstractC03239u;
    }

    public final void A0O(boolean z) {
        C9V c9vA0E = A0E();
        if (c9vA0E != null) {
            this.A08 = z ? c9vA0E.A09 : null;
            this.A03 = c9vA0E.A02.A04.A03;
            c9vA0E.A0D();
            A0S(c9vA0E);
        } else if (!z) {
            this.A08 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public final boolean A0P() {
        return this.A05 != null;
    }

    public final boolean A0Q() {
        C9V c9v = this.A04;
        return c9v == null || (!c9v.A02.A05 && this.A04.A0H() && this.A04.A02.A01 != -9223372036854775807L && this.A00 < 100);
    }

    public final boolean A0R(int i) {
        this.A01 = i;
        return A08();
    }

    public final boolean A0S(C9V c9v) {
        HD.A04(c9v != null);
        boolean z = false;
        String[] strArr = A0C;
        if (strArr[4].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[4] = "VEc";
        strArr2[1] = "0t0";
        this.A04 = c9v;
        while (c9v.A01 != null) {
            c9v = c9v.A01;
            if (c9v == this.A06) {
                this.A06 = this.A05;
                z = true;
            }
            c9v.A0D();
            this.A00--;
        }
        this.A04.A01 = null;
        return z;
    }

    public final boolean A0T(VA va) {
        C9V c9v = this.A04;
        return c9v != null && c9v.A08 == va;
    }

    public final boolean A0U(ER er, long j) {
        int iA03 = er.A02;
        C9V c9v = null;
        for (C9V previousPeriodHolder = A0E(); previousPeriodHolder != null; previousPeriodHolder = previousPeriodHolder.A01) {
            if (c9v == null) {
                C9W periodInfo = previousPeriodHolder.A02;
                if (A0C[3].charAt(17) != 'q') {
                    throw new RuntimeException();
                }
                String[] strArr = A0C;
                strArr[6] = "pn8srZEQfSJzxw";
                strArr[0] = "zNd";
                previousPeriodHolder.A02 = A0J(periodInfo, iA03);
            } else {
                if (iA03 == -1 || !previousPeriodHolder.A09.equals(this.A07.A0A(iA03, this.A0A, true).A03)) {
                    return true ^ A0S(c9v);
                }
                C9W c9wA03 = A03(c9v, j);
                if (c9wA03 == null) {
                    return true ^ A0S(c9v);
                }
                previousPeriodHolder.A02 = A0J(previousPeriodHolder.A02, iA03);
                if (!A09(previousPeriodHolder, c9wA03)) {
                    boolean zA0S = A0S(c9v);
                    String[] strArr2 = A0C;
                    String str = strArr2[4];
                    String str2 = strArr2[1];
                    int length = str.length();
                    int periodIndex = str2.length();
                    if (length != periodIndex) {
                        return true ^ zA0S;
                    }
                    String[] strArr3 = A0C;
                    strArr3[5] = "009NTdXku0rfOoGLKxDbxOM";
                    strArr3[7] = "1WlPwvG5U3NzzyaZC20RJwC";
                    return true ^ zA0S;
                }
            }
            if (previousPeriodHolder.A02.A06) {
                iA03 = this.A07.A03(iA03, this.A0A, this.A0B, this.A01, this.A09);
            }
            c9v = previousPeriodHolder;
        }
        return true;
    }

    public final boolean A0V(boolean z) {
        this.A09 = z;
        return A08();
    }
}
