package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public abstract class CR {
    public static String[] A0D = {"0vhu5jxS", "Yr1jkp10QbCUuCnawnVg6DyED3T", "sHPBJpa0rClOKB4ts4mek83zSMf", "023O0ZSY", "oXq1fAkWHKLdk2C1T6ZzlQ7WbkpG5dco", "r27coonoikndR5VwsgZJDPH1Xbh3nrzE", "wA4WoZs0OtPlvEvglX5psUeQApq37N8U", "1wN1LzZhcL4LE4gXrEEsM7fopE3lhqwu"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public BX A06;
    public InterfaceC0360Bh A07;
    public CO A08;
    public CQ A09;
    public boolean A0A;
    public boolean A0B;
    public final CM A0C = new CM();

    public abstract long A07(C0492Hc c0492Hc);

    public abstract boolean A0A(C0492Hc c0492Hc, long j, CQ cq) throws InterruptedException, IOException;

    private int A00(BW bw) throws InterruptedException, IOException {
        boolean zA0A = true;
        while (zA0A) {
            boolean readingHeaders = this.A0C.A05(bw);
            if (!readingHeaders) {
                this.A01 = 3;
                return -1;
            }
            this.A03 = bw.A7P() - this.A04;
            zA0A = A0A(this.A0C.A02(), this.A04, this.A09);
            if (zA0A) {
                this.A04 = bw.A7P();
            }
        }
        this.A00 = this.A09.A00.A0C;
        boolean readingHeaders2 = this.A0A;
        if (!readingHeaders2) {
            this.A07.A5X(this.A09.A00);
            this.A0A = true;
        }
        if (this.A09.A01 != null) {
            this.A08 = this.A09.A01;
        } else if (bw.A70() == -1) {
            this.A08 = new C0866Vy();
        } else {
            CN firstPayloadPageHeader = this.A0C.A01();
            this.A08 = new W4(this.A04, bw.A70(), this, firstPayloadPageHeader.A01 + firstPayloadPageHeader.A00, firstPayloadPageHeader.A05);
        }
        this.A09 = null;
        this.A01 = 2;
        this.A0C.A04();
        return 0;
    }

    private int A01(BW bw, C0355Bc c0355Bc) throws InterruptedException, IOException {
        long position = this.A08.ADq(bw);
        if (position >= 0) {
            c0355Bc.A00 = position;
            return 1;
        }
        if (position < -1) {
            A08(-(2 + position));
        }
        if (!this.A0B) {
            this.A06.AEd(this.A08.A4V());
            this.A0B = true;
        }
        if (this.A03 <= 0 && !this.A0C.A05(bw)) {
            this.A01 = 3;
            return -1;
        }
        this.A03 = 0L;
        C0492Hc c0492HcA02 = this.A0C.A02();
        long jA07 = A07(c0492HcA02);
        if (jA07 >= 0) {
            long j = this.A02;
            long granulesInPacket = j + jA07;
            if (granulesInPacket >= this.A05) {
                long jA03 = A03(j);
                this.A07.AEX(c0492HcA02, c0492HcA02.A07());
                this.A07.AEY(jA03, 1, c0492HcA02.A07(), 0, null);
                this.A05 = -1L;
            }
        }
        this.A02 += jA07;
        return 0;
    }

    public final int A02(BW bw, C0355Bc c0355Bc) throws InterruptedException, IOException {
        int i = this.A01;
        if (i == 0) {
            return A00(bw);
        }
        if (i != 1) {
            if (i == 2) {
                return A01(bw, c0355Bc);
            }
            throw new IllegalStateException();
        }
        bw.AFJ((int) this.A04);
        this.A01 = 2;
        return 0;
    }

    public final long A03(long j) {
        return (1000000 * j) / this.A00;
    }

    public final long A04(long j) {
        return (this.A00 * j) / 1000000;
    }

    public final void A05(long j, long j2) {
        this.A0C.A03();
        if (j == 0) {
            boolean z = !this.A0B;
            String[] strArr = A0D;
            if (strArr[6].charAt(24) == strArr[7].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[4] = "k4zvnx9t3uHSh6LLctIVLoh0Ftprjk2l";
            strArr2[5] = "HhnKvAaHZTpmoBA85UMRj52n1m1tHG3b";
            A09(z);
            return;
        }
        if (this.A01 == 0) {
            return;
        }
        this.A05 = this.A08.AFR(j2);
        this.A01 = 2;
    }

    public final void A06(BX bx, InterfaceC0360Bh interfaceC0360Bh) {
        this.A06 = bx;
        this.A07 = interfaceC0360Bh;
        A09(true);
    }

    public void A08(long j) {
        this.A02 = j;
    }

    public void A09(boolean z) {
        if (z) {
            this.A09 = new CQ();
            this.A04 = 0L;
            this.A01 = 0;
        } else {
            this.A01 = 1;
        }
        this.A05 = -1L;
        this.A02 = 0L;
    }
}
