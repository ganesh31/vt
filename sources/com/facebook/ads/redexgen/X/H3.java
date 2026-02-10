package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: assets/audience_network.dex */
public final class H3 {
    public static String[] A00 = {"QVkvGuTrNYCOXAoNAePTggpZ9p9y8rjH", "Ru98bprrD7b3UUfLrlKs", "", "dJgVNsDePsDRNqW", "8CeCwhAARX5BeZctdCHITAez339E1kKv", "TdcchyCe9I3Btqth6iKX4VQ7acLjRTHE", "dxVA2OdEqxN0v6bZFx4Cf7LzvY6ZoBAr", "aJerxmZYtdmBHI5cIDnwKt2ezc6XXR2j"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 24
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x009e: INVOKE (r3 I:com.facebook.ads.redexgen.X.GX) STATIC call: com.facebook.ads.redexgen.X.Hs.A0W(com.facebook.ads.redexgen.X.GX):void A[MD:(com.facebook.ads.redexgen.X.GX):void (m)], block:B:37:0x009e */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00ae: INVOKE (r3 I:com.facebook.ads.redexgen.X.GX) STATIC call: com.facebook.ads.redexgen.X.Hs.A0W(com.facebook.ads.redexgen.X.GX):void A[MD:(com.facebook.ads.redexgen.X.GX):void (m)], block:B:43:0x00ae */
    public static long A00(C0467Gb c0467Gb, long j, long j2, GX gx, byte[] bArr, @Nullable C0496Hg c0496Hg, int i, H2 h2) throws InterruptedException, IOException {
        GX gx2;
        while (true) {
            if (c0496Hg != null) {
                c0496Hg.A01(i);
            }
            try {
                break;
            } catch (C0495Hf unused) {
            } finally {
                C0508Hs.A0W(gx2);
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        C0467Gb c0467Gb2 = new C0467Gb(c0467Gb.A04, c0467Gb.A06, j, (c0467Gb.A03 + j) - c0467Gb.A01, -1L, c0467Gb.A05, c0467Gb.A00 | 2);
        long jADF = gx2.ADF(c0467Gb2);
        if (h2.A01 == -1 && jADF != -1) {
            h2.A01 = c0467Gb2.A01 + jADF;
        }
        long j3 = 0;
        while (true) {
            if (j3 == j2) {
                break;
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            int i2 = gx2.read(bArr, 0, j2 != -1 ? (int) Math.min(bArr.length, j2 - j3) : bArr.length);
            if (A00[3].length() != 15) {
                throw new RuntimeException();
            }
            A00[1] = "Mr4dmhY4u";
            if (i2 != -1) {
                j3 += i2;
                h2.A02 += i2;
            } else if (h2.A01 == -1) {
                h2.A01 = c0467Gb2.A01 + j3;
            }
        }
        return j3;
    }

    public static String A01(Uri uri) {
        return uri.toString();
    }

    public static String A02(C0467Gb c0467Gb) {
        if (c0467Gb.A05 != null) {
            return c0467Gb.A05;
        }
        Uri uri = c0467Gb.A04;
        if (A00[0].charAt(11) != 'O') {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[5] = "cu8QQJDviMrw4mI2sOy5Vu7yKrvbPHoQ";
        strArr[7] = "0ihZqD29ZbZOvC3sCo5KdBScvHoXIGQ7";
        return A01(uri);
    }

    public static void A03(C0467Gb c0467Gb, InterfaceC0487Gx interfaceC0487Gx, UU uu, byte[] bArr, @Nullable C0496Hg c0496Hg, int i, @Nullable H2 h2, @Nullable AtomicBoolean atomicBoolean, boolean z) throws InterruptedException, IOException {
        long start;
        H2 h22 = h2;
        HD.A01(uu);
        HD.A01(bArr);
        if (h22 != null) {
            A04(c0467Gb, interfaceC0487Gx, h22);
        } else {
            h22 = new H2();
        }
        String strA02 = A02(c0467Gb);
        long j = c0467Gb.A01;
        long start2 = c0467Gb.A02;
        if (start2 != -1) {
            start = c0467Gb.A02;
        } else {
            start = interfaceC0487Gx.A6E(strA02);
        }
        while (true) {
            long j2 = 0;
            if (start != 0) {
                if (atomicBoolean == null || !atomicBoolean.get()) {
                    long jA5z = interfaceC0487Gx.A5z(strA02, j, start != -1 ? start : Long.MAX_VALUE);
                    if (jA5z <= 0) {
                        long j3 = -jA5z;
                        jA5z = j3;
                        if (A00(c0467Gb, j, j3, uu, bArr, c0496Hg, i, h22) < jA5z) {
                            if (!z || start == -1) {
                                return;
                            } else {
                                throw new EOFException();
                            }
                        }
                    }
                    j += jA5z;
                    if (start != -1) {
                        j2 = jA5z;
                    }
                    start -= j2;
                } else {
                    throw new InterruptedException();
                }
            } else {
                return;
            }
        }
    }

    public static void A04(C0467Gb c0467Gb, InterfaceC0487Gx interfaceC0487Gx, H2 h2) {
        long left;
        String strA02 = A02(c0467Gb);
        long j = c0467Gb.A01;
        if (c0467Gb.A02 != -1) {
            left = c0467Gb.A02;
        } else {
            left = interfaceC0487Gx.A6E(strA02);
        }
        h2.A01 = left;
        h2.A00 = 0L;
        h2.A02 = 0L;
        while (left != 0) {
            long jA5z = interfaceC0487Gx.A5z(strA02, j, left != -1 ? left : Long.MAX_VALUE);
            if (jA5z > 0) {
                h2.A00 += jA5z;
            } else {
                jA5z = -jA5z;
                if (jA5z == Long.MAX_VALUE) {
                    return;
                }
            }
            j += jA5z;
            if (left == -1) {
                jA5z = 0;
            }
            left -= jA5z;
        }
    }

    public static void A05(InterfaceC0487Gx interfaceC0487Gx, String str) {
        Iterator<H1> it = interfaceC0487Gx.A60(str).iterator();
        while (it.hasNext()) {
            try {
                interfaceC0487Gx.AEF(it.next());
            } catch (C0485Gv unused) {
            }
        }
    }
}
