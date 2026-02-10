package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Bs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0367Bs {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public boolean A04;
    public final byte[] A05 = new byte[10];

    public final void A00() {
        this.A04 = false;
    }

    public final void A01(BW bw, int i, int i2) throws InterruptedException, IOException {
        if (!this.A04) {
            bw.ADP(this.A05, 0, 10);
            bw.AES();
            if (A3.A06(this.A05) == -1) {
                return;
            }
            this.A04 = true;
            this.A02 = 0;
        }
        if (this.A02 == 0) {
            this.A00 = i;
            this.A01 = 0;
        }
        this.A01 += i2;
    }

    public final void A02(C0366Br c0366Br) {
        if (this.A04 && this.A02 > 0) {
            c0366Br.A0W.AEY(this.A03, this.A00, this.A01, 0, c0366Br.A0V);
            this.A02 = 0;
        }
    }

    public final void A03(C0366Br c0366Br, long j) {
        if (!this.A04) {
            return;
        }
        int i = this.A02;
        this.A02 = i + 1;
        if (i == 0) {
            this.A03 = j;
        }
        if (this.A02 < 16) {
            return;
        }
        c0366Br.A0W.AEY(this.A03, this.A00, this.A01, 0, c0366Br.A0V);
        this.A02 = 0;
    }
}
