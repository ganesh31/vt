package com.facebook.ads.redexgen.X;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WP implements BV {
    public static byte[] A0F;
    public static String[] A0G = {"QnLOeuXESrCaGCWmeMmr3ccgSJivirlh", "YhzsmTzzzxhtyY2gbPt9z7nrByNpJ8AG", "zwujZ5tU8kb2uxp5tp3MFQMZqwl6Xl8T", "kc6RUJmY0MGel4Ws9MlGHroinjQjp2AB", "ZiGWNZua4Zts1sNsjYBSU4OXsNo5k01z", "vZczIWNBPrLvTkXGahgR3lrPVHA61MAE", "WEnNwLMqAaXyN6vSaeVfRhJYgSEHaora", "u0NJWOpvT5UyzhfOPQB88kiisy6mVL7a"};
    public static final BY A0H;
    public static final int A0I;
    public int A00;
    public int A02;
    public int A03;
    public long A05;
    public BX A06;
    public WR A07;
    public WM A08;
    public boolean A09;
    public final C0492Hc A0C = new C0492Hc(4);
    public final C0492Hc A0B = new C0492Hc(9);
    public final C0492Hc A0E = new C0492Hc(11);
    public final C0492Hc A0D = new C0492Hc();
    public final WO A0A = new WO();
    public int A01 = 1;
    public long A04 = -9223372036854775807L;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0F = new byte[]{Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, -25};
    }

    static {
        A03();
        A0H = new WQ();
        A0I = C0508Hs.A08(A01(0, 3, 61));
    }

    private C0492Hc A00(BW bw) throws InterruptedException, IOException {
        if (this.A02 > this.A0D.A05()) {
            C0492Hc c0492Hc = this.A0D;
            c0492Hc.A0b(new byte[Math.max(c0492Hc.A05() * 2, this.A02)], 0);
        } else {
            this.A0D.A0Y(0);
        }
        this.A0D.A0X(this.A02);
        bw.readFully(this.A0D.A00, 0, this.A02);
        return this.A0D;
    }

    private void A02() {
        long j;
        if (!this.A09) {
            this.A06.AEd(new WU(-9223372036854775807L));
            this.A09 = true;
        }
        if (this.A04 == -9223372036854775807L) {
            if (this.A0A.A0D() == -9223372036854775807L) {
                long j2 = this.A05;
                String[] strArr = A0G;
                if (strArr[5].charAt(20) != strArr[0].charAt(20)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0G;
                strArr2[7] = "L5UStG7DYoKpX710PXz3zQwSbfDogpGa";
                strArr2[6] = "NY6hXsIFzv8ItyXdU8z07IBZswL3MGXa";
                j = -j2;
            } else {
                j = 0;
            }
            this.A04 = j;
        }
    }

    private void A04(BW bw) throws InterruptedException, IOException {
        bw.AFJ(this.A00);
        this.A00 = 0;
        this.A01 = 3;
    }

    private boolean A05(BW bw) throws InterruptedException, IOException {
        if (!bw.ADu(this.A0B.A00, 0, 9, true)) {
            return false;
        }
        this.A0B.A0Y(0);
        this.A0B.A0Z(4);
        int iA0E = this.A0B.A0E();
        int flags = iA0E & 4;
        boolean z = flags != 0;
        int flags2 = iA0E & 1;
        boolean z2 = flags2 != 0;
        if (z && this.A07 == null) {
            this.A07 = new WR(this.A06.AFc(8, 1));
        }
        if (z2 && this.A08 == null) {
            this.A08 = new WM(this.A06.AFc(9, 2));
        }
        this.A06.A5G();
        int flags3 = this.A0B.A08();
        this.A00 = (flags3 - 9) + 4;
        this.A01 = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A06(com.facebook.ads.redexgen.X.BW r9) throws java.lang.InterruptedException, java.io.IOException {
        /*
            r8 = this;
            r7 = 1
            int r1 = r8.A03
            r0 = 8
            if (r1 != r0) goto L3e
            com.facebook.ads.redexgen.X.WR r0 = r8.A07
            if (r0 == 0) goto L3e
            r8.A02()
            com.facebook.ads.redexgen.X.WR r5 = r8.A07
            com.facebook.ads.redexgen.X.Hc r6 = r8.A00(r9)
            long r2 = r8.A04
            java.lang.String[] r4 = com.facebook.ads.redexgen.X.WP.A0G
            r0 = 2
            r1 = r4[r0]
            r0 = 1
            r4 = r4[r0]
            r0 = 9
            char r1 = r1.charAt(r0)
            char r0 = r4.charAt(r0)
            if (r1 == r0) goto L93
            java.lang.String[] r4 = com.facebook.ads.redexgen.X.WP.A0G
            java.lang.String r1 = "14LyfFoDFqyov0bzU05kIxDiosYU9C09"
            r0 = 4
            r4[r0] = r1
            long r0 = r8.A05
            long r2 = r2 + r0
            r5.A00(r6, r2)
        L37:
            r0 = 4
            r8.A00 = r0
            r0 = 2
            r8.A01 = r0
            return r7
        L3e:
            int r1 = r8.A03
            r0 = 9
            if (r1 != r0) goto L5a
            com.facebook.ads.redexgen.X.WM r0 = r8.A08
            if (r0 == 0) goto L5a
            r8.A02()
            com.facebook.ads.redexgen.X.WM r5 = r8.A08
            com.facebook.ads.redexgen.X.Hc r4 = r8.A00(r9)
            long r2 = r8.A04
            long r0 = r8.A05
            long r2 = r2 + r0
            r5.A00(r4, r2)
            goto L37
        L5a:
            int r1 = r8.A03
            r0 = 18
            if (r1 != r0) goto L8c
            boolean r0 = r8.A09
            if (r0 != 0) goto L8c
            com.facebook.ads.redexgen.X.WO r3 = r8.A0A
            com.facebook.ads.redexgen.X.Hc r2 = r8.A00(r9)
            long r0 = r8.A05
            r3.A00(r2, r0)
            com.facebook.ads.redexgen.X.WO r0 = r8.A0A
            long r2 = r0.A0D()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L37
            com.facebook.ads.redexgen.X.BX r1 = r8.A06
            com.facebook.ads.redexgen.X.WU r0 = new com.facebook.ads.redexgen.X.WU
            r0.<init>(r2)
            r1.AEd(r0)
            r0 = 1
            r8.A09 = r0
            goto L37
        L8c:
            int r0 = r8.A02
            r9.AFJ(r0)
            r7 = 0
            goto L37
        L93:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WP.A06(com.facebook.ads.redexgen.X.BW):boolean");
    }

    private boolean A07(BW bw) throws InterruptedException, IOException {
        if (!bw.ADu(this.A0E.A00, 0, 11, true)) {
            return false;
        }
        this.A0E.A0Y(0);
        this.A03 = this.A0E.A0E();
        this.A02 = this.A0E.A0G();
        this.A05 = this.A0E.A0G();
        this.A05 = ((this.A0E.A0E() << 24) | this.A05) * 1000;
        this.A0E.A0Z(3);
        this.A01 = 4;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A06 = bx;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0355Bc c0355Bc) throws InterruptedException, IOException {
        while (true) {
            int i = this.A01;
            if (i != 1) {
                if (i == 2) {
                    A04(bw);
                } else if (i != 3) {
                    if (i == 4) {
                        if (A06(bw)) {
                            return 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (!A07(bw)) {
                    return -1;
                }
            } else if (!A05(bw)) {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j, long j2) {
        this.A01 = 1;
        this.A04 = -9223372036854775807L;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        bw.ADP(this.A0C.A00, 0, 3);
        this.A0C.A0Y(0);
        if (this.A0C.A0G() != A0I) {
            return false;
        }
        bw.ADP(this.A0C.A00, 0, 2);
        this.A0C.A0Y(0);
        if ((this.A0C.A0I() & ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        bw.ADP(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int dataOffset = this.A0C.A08();
        bw.AES();
        bw.A3L(dataOffset);
        bw.ADP(this.A0C.A00, 0, 4);
        this.A0C.A0Y(0);
        int dataOffset2 = this.A0C.A08();
        return dataOffset2 == 0;
    }
}
