package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class VZ implements BV {
    public static byte[] A0C;
    public static String[] A0D = {"1uxTk9uu8NGqb4bRD7SiE7", "Ssi3SEW4IwUGp9bqpG4lGM81x4BmU482", "xmiG4gye91jMk16VeYAf2JsNYB9ZLAXn", "P3M63oXZ4RlItM7d6tCP0FhU4UJB0VVm", "pvrI0I2hPgkxZ7mKqcVNCE", "IViSy7bNMMRqTObQqgQHZJ03ioQVAxI3", "AKSfxMAYbymYkKmkIHXjHayRWnu0Srjs", "XaZNcJans0E3GSdApjoK7oUba6xaED3H"};
    public static final BY A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public int A00;
    public int A01;
    public BX A02;
    public InterfaceC0385Cq A03;
    public boolean A04;
    public final int A05;
    public final SparseArray<InterfaceC0385Cq> A06;
    public final SparseBooleanArray A07;
    public final SparseIntArray A08;
    public final InterfaceC0383Co A09;
    public final C0492Hc A0A;
    public final List<C0504Ho> A0B;

    public static String A0D(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0G() {
        A0C = new byte[]{Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -106, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, -57, Ev3Constants.Opcode.JR_NEQF, -71, -68, Ev3Constants.Opcode.ARRAY, -73, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY, -74, Ev3Constants.Opcode.JR_NEQF, -75, Ev3Constants.Opcode.WRITE8, -57, -72, -127, Ev3Constants.Opcode.JR_NEQF, -96, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.JR_NEQF, -65, -68, -66, -72, -65, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, -57, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MEMORY_USAGE, -57, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OUTPUT_START, -57, Ev3Constants.Opcode.MEMORY_USAGE, -72, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.FILE, -127, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.FILENAME};
    }

    static {
        A0G();
        A0E = new C0847Vc();
        A0F = C0508Hs.A08(A0D(0, 4, 102));
        A0G = C0508Hs.A08(A0D(62, 4, 21));
        A0H = C0508Hs.A08(A0D(66, 4, 106));
    }

    public VZ() {
        this(0);
    }

    public VZ(int i) {
        this(1, i);
    }

    public VZ(int i, int i2) {
        this(i, new C0504Ho(0L), new C0859Vq(i2));
    }

    public VZ(int i, C0504Ho c0504Ho, InterfaceC0383Co interfaceC0383Co) {
        this.A09 = (InterfaceC0383Co) HD.A01(interfaceC0383Co);
        this.A05 = i;
        if (i == 1 || i == 2) {
            this.A0B = Collections.singletonList(c0504Ho);
        } else {
            this.A0B = new ArrayList();
            this.A0B.add(c0504Ho);
        }
        this.A0A = new C0492Hc(new byte[9400], 0);
        this.A07 = new SparseBooleanArray();
        this.A06 = new SparseArray<>();
        this.A08 = new SparseIntArray();
        A0F();
    }

    public static /* synthetic */ int A01(VZ vz) {
        int i = vz.A01;
        vz.A01 = i + 1;
        return i;
    }

    private void A0F() {
        this.A07.clear();
        this.A06.clear();
        SparseArray<InterfaceC0385Cq> sparseArrayA4N = this.A09.A4N();
        int size = sparseArrayA4N.size();
        for (int i = 0; i < size; i++) {
            SparseArray<InterfaceC0385Cq> sparseArray = this.A06;
            int initialPayloadReadersSize = sparseArrayA4N.keyAt(i);
            sparseArray.put(initialPayloadReadersSize, sparseArrayA4N.valueAt(i));
        }
        this.A06.put(0, new C0849Ve(new C0846Vb(this)));
        this.A03 = null;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A02 = bx;
        bx.AEd(new WU(-9223372036854775807L));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013e A[PHI: r8
      0x013e: PHI (r8v5 'continuityCounter' int) = (r8v2 'continuityCounter' int), (r8v6 'continuityCounter' int) binds: [B:65:0x0169, B:53:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016c A[PHI: r8
      0x016c: PHI (r8v3 'continuityCounter' int) = (r8v2 'continuityCounter' int), (r8v6 'continuityCounter' int) binds: [B:65:0x0169, B:53:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0057 A[EDGE_INSN: B:84:0x0057->B:12:0x0057 BREAK  A[LOOP:0: B:10:0x0042->B:24:0x00a6], SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.X.BV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int ADp(com.facebook.ads.redexgen.X.BW r14, com.facebook.ads.redexgen.X.C0355Bc r15) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VZ.ADp(com.facebook.ads.redexgen.X.BW, com.facebook.ads.redexgen.X.Bc):int");
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j, long j2) {
        int size = this.A0B.size();
        for (int i = 0; i < size; i++) {
            this.A0B.get(i).A08();
        }
        this.A0A.A0V();
        this.A08.clear();
        A0F();
        this.A00 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        r3 = r3 + 1;
     */
    @Override // com.facebook.ads.redexgen.X.BV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean AFL(com.facebook.ads.redexgen.X.BW r7) throws java.lang.InterruptedException, java.io.IOException {
        /*
            r6 = this;
            com.facebook.ads.redexgen.X.Hc r0 = r6.A0A
            byte[] r5 = r0.A00
            r4 = 0
            r0 = 940(0x3ac, float:1.317E-42)
            r7.ADP(r5, r4, r0)
            r3 = 0
        Lb:
            r0 = 188(0xbc, float:2.63E-43)
            if (r3 >= r0) goto L27
            r2 = 0
        L10:
            r0 = 5
            if (r2 != r0) goto L18
            r7.AFJ(r3)
            r0 = 1
            return r0
        L18:
            int r0 = r2 * 188
            int r0 = r0 + r3
            r1 = r5[r0]
            r0 = 71
            if (r1 == r0) goto L24
            int r3 = r3 + 1
            goto Lb
        L24:
            int r2 = r2 + 1
            goto L10
        L27:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VZ.AFL(com.facebook.ads.redexgen.X.BW):boolean");
    }
}
