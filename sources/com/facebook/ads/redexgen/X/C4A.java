package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* renamed from: com.facebook.ads.redexgen.X.4A, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C4A implements Runnable {
    public static Comparator<AnonymousClass49> A04;
    public static byte[] A05;
    public static String[] A06 = {"C", "g", "thIgEQWd9nx", "UJ", "nKFIv9xSQBz", "WKzZJ6F0j2u08DpGCnjDR9E", "2Nt4JwZoKXCf4OpJNcF1oxTto7W5gJbD", "RW"};
    public static final ThreadLocal<C4A> A07;
    public long A00;
    public long A01;
    public ArrayList<E9> A02 = new ArrayList<>();
    public ArrayList<AnonymousClass49> A03 = new ArrayList<>();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.SELECTF, -127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ32};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new Comparator<AnonymousClass49>() { // from class: com.facebook.ads.redexgen.X.48
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(AnonymousClass49 anonymousClass49, AnonymousClass49 anonymousClass492) {
                if ((anonymousClass49.A03 == null) != (anonymousClass492.A03 == null)) {
                    return anonymousClass49.A03 == null ? 1 : -1;
                }
                if (anonymousClass49.A04 != anonymousClass492.A04) {
                    return anonymousClass49.A04 ? -1 : 1;
                }
                int i = anonymousClass492.A02 - anonymousClass49.A02;
                if (i != 0) {
                    return i;
                }
                int i2 = anonymousClass49.A00;
                int deltaViewVelocity = anonymousClass492.A00;
                int i3 = i2 - deltaViewVelocity;
                if (i3 != 0) {
                    return i3;
                }
                return 0;
            }
        };
    }

    private AbstractC02024r A00(E9 e9, int i, long j) {
        if (A08(e9, i)) {
            return null;
        }
        C01924h c01924h = e9.A0r;
        try {
            e9.A1L();
            AbstractC02024r abstractC02024rA0I = c01924h.A0I(i, false, j);
            if (abstractC02024rA0I != null) {
                if (abstractC02024rA0I.A0a() && !abstractC02024rA0I.A0b()) {
                    c01924h.A0X(abstractC02024rA0I.A0H);
                } else {
                    c01924h.A0d(abstractC02024rA0I, false);
                }
            }
            return abstractC02024rA0I;
        } finally {
            e9.A1r(false);
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:20:0x0078 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A02() {
        /*
            r10 = this;
            java.util.ArrayList<com.facebook.ads.redexgen.X.E9> r0 = r10.A02
            int r9 = r0.size()
            r4 = 0
            r3 = 0
        L8:
            r2 = 0
            if (r3 >= r9) goto L26
            java.util.ArrayList<com.facebook.ads.redexgen.X.E9> r0 = r10.A02
            java.lang.Object r1 = r0.get(r3)
            com.facebook.ads.redexgen.X.E9 r1 = (com.facebook.ads.redexgen.X.E9) r1
            int r0 = r1.getWindowVisibility()
            if (r0 != 0) goto L23
            com.facebook.ads.redexgen.X.Yf r0 = r1.A02
            r0.A04(r1, r2)
            com.facebook.ads.redexgen.X.Yf r0 = r1.A02
            int r0 = r0.A00
            int r4 = r4 + r0
        L23:
            int r3 = r3 + 1
            goto L8
        L26:
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r0 = r10.A03
            r0.ensureCapacity(r4)
            r8 = 0
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C4A.A06
            r0 = 3
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L44
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L44:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C4A.A06
            java.lang.String r1 = "OH"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "7S"
            r0 = 7
            r2[r0] = r1
            r7 = 0
        L51:
            if (r7 >= r9) goto Lb3
            java.util.ArrayList<com.facebook.ads.redexgen.X.E9> r0 = r10.A02
            java.lang.Object r6 = r0.get(r7)
            com.facebook.ads.redexgen.X.E9 r6 = (com.facebook.ads.redexgen.X.E9) r6
            int r0 = r6.getWindowVisibility()
            if (r0 == 0) goto L64
        L61:
            int r7 = r7 + 1
            goto L51
        L64:
            com.facebook.ads.redexgen.X.Yf r5 = r6.A02
            int r0 = r5.A01
            int r4 = java.lang.Math.abs(r0)
            int r0 = r5.A02
            int r0 = java.lang.Math.abs(r0)
            int r4 = r4 + r0
            r3 = 0
        L74:
            int r0 = r5.A00
            int r0 = r0 * 2
            if (r3 >= r0) goto L61
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r0 = r10.A03
            int r0 = r0.size()
            if (r8 < r0) goto Laa
            com.facebook.ads.redexgen.X.49 r0 = new com.facebook.ads.redexgen.X.49
            r0.<init>()
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r1 = r10.A03
            r1.add(r0)
        L8c:
            int[] r2 = r5.A03
            int r1 = r3 + 1
            r2 = r2[r1]
            if (r2 > r4) goto La8
            r1 = 1
        L95:
            r0.A04 = r1
            r0.A02 = r4
            r0.A00 = r2
            r0.A03 = r6
            int[] r1 = r5.A03
            r1 = r1[r3]
            r0.A01 = r1
            int r8 = r8 + 1
            int r3 = r3 + 2
            goto L74
        La8:
            r1 = 0
            goto L95
        Laa:
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r0 = r10.A03
            java.lang.Object r0 = r0.get(r8)
            com.facebook.ads.redexgen.X.49 r0 = (com.facebook.ads.redexgen.X.AnonymousClass49) r0
            goto L8c
        Lb3:
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r1 = r10.A03
            java.util.Comparator<com.facebook.ads.redexgen.X.49> r0 = com.facebook.ads.redexgen.X.C4A.A04
            java.util.Collections.sort(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C4A.A02():void");
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0007 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A04(long r4) {
        /*
            r3 = this;
            r2 = 0
        L1:
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r0 = r3.A03
            int r0 = r0.size()
            if (r2 >= r0) goto L15
            java.util.ArrayList<com.facebook.ads.redexgen.X.49> r0 = r3.A03
            java.lang.Object r1 = r0.get(r2)
            com.facebook.ads.redexgen.X.49 r1 = (com.facebook.ads.redexgen.X.AnonymousClass49) r1
            com.facebook.ads.redexgen.X.E9 r0 = r1.A03
            if (r0 != 0) goto L16
        L15:
            return
        L16:
            r3.A06(r1, r4)
            r1.A00()
            int r2 = r2 + 1
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C4A.A04(long):void");
    }

    private final void A05(long j) {
        A02();
        A04(j);
    }

    private void A06(AnonymousClass49 anonymousClass49, long j) {
        AbstractC02024r abstractC02024rA00 = A00(anonymousClass49.A03, anonymousClass49.A01, anonymousClass49.A04 ? Long.MAX_VALUE : j);
        if (abstractC02024rA00 != null && abstractC02024rA00.A09 != null && abstractC02024rA00.A0a() && !abstractC02024rA00.A0b()) {
            A07(abstractC02024rA00.A09.get(), j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A07(@androidx.annotation.Nullable com.facebook.ads.redexgen.X.E9 r7, long r8) {
        /*
            r6 = this;
            if (r7 != 0) goto L3
            return
        L3:
            boolean r0 = r7.A0C
            if (r0 == 0) goto L26
            com.facebook.ads.redexgen.X.3x r3 = r7.A01
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C4A.A06
            r0 = 5
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 17
            if (r1 == r0) goto L77
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C4A.A06
            java.lang.String r1 = "t2x0aSlbBonOFe0N5m1ttILNz4IaYpUW"
            r0 = 6
            r2[r0] = r1
            int r0 = r3.A06()
            if (r0 == 0) goto L26
            r7.A1O()
        L26:
            com.facebook.ads.redexgen.X.Yf r4 = r7.A02
            r0 = 1
            r4.A04(r7, r0)
            int r0 = r4.A00
            if (r0 == 0) goto L76
            r2 = 0
            r1 = 18
            r0 = 7
            java.lang.String r0 = A01(r2, r1, r0)     // Catch: java.lang.Throwable -> L6e
            com.facebook.ads.redexgen.X.C01372b.A01(r0)     // Catch: java.lang.Throwable -> L6e
            com.facebook.ads.redexgen.X.4o r1 = r7.A0s     // Catch: java.lang.Throwable -> L6e
            com.facebook.ads.redexgen.X.4N r0 = r7.A04     // Catch: java.lang.Throwable -> L6e
            r1.A05(r0)     // Catch: java.lang.Throwable -> L6e
            r3 = 0
        L43:
            int r0 = r4.A00     // Catch: java.lang.Throwable -> L6e
            int r5 = r0 * 2
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C4A.A06
            r0 = 6
            r1 = r1[r0]
            r0 = 8
            char r1 = r1.charAt(r0)
            r0 = 73
            if (r1 == r0) goto L77
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C4A.A06
            java.lang.String r1 = "nG"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "TD"
            r0 = 7
            r2[r0] = r1
            if (r3 >= r5) goto L73
            int[] r0 = r4.A03     // Catch: java.lang.Throwable -> L6e
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L6e
            r6.A00(r7, r0, r8)     // Catch: java.lang.Throwable -> L6e
            int r3 = r3 + 2
            goto L43
        L6e:
            r0 = move-exception
            com.facebook.ads.redexgen.X.C01372b.A00()
            throw r0
        L73:
            com.facebook.ads.redexgen.X.C01372b.A00()
        L76:
            return
        L77:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C4A.A07(com.facebook.ads.redexgen.X.E9, long):void");
    }

    public static boolean A08(E9 e9, int i) {
        int iA06 = e9.A01.A06();
        for (int i2 = 0; i2 < iA06; i2++) {
            AbstractC02024r abstractC02024rA0F = E9.A0F(e9.A01.A0A(i2));
            int childCount = abstractC02024rA0F.A03;
            if (childCount == i && !abstractC02024rA0F.A0b()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(E9 e9) {
        this.A02.add(e9);
    }

    public final void A0A(E9 e9) {
        this.A02.remove(e9);
    }

    public final void A0B(E9 e9, int i, int i2) {
        if (e9.isAttachedToWindow() && this.A01 == 0) {
            this.A01 = e9.getNanoTime();
            e9.post(this);
        }
        e9.A02.A03(i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C01372b.A01(A01(18, 11, 2));
            if (this.A02.isEmpty()) {
                return;
            }
            int size = this.A02.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                E9 e9 = this.A02.get(i);
                if (e9.getWindowVisibility() == 0) {
                    jMax = Math.max(e9.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.A01 = 0L;
                if (A06[5].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "H4nD1dOrFb1";
                C01372b.A00();
                return;
            }
            A05(TimeUnit.MILLISECONDS.toNanos(jMax) + this.A00);
        } finally {
            this.A01 = 0L;
            C01372b.A00();
        }
    }
}
