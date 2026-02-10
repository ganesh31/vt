package com.facebook.ads.redexgen.X;

import android.os.Handler;
import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.Um, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0831Um implements GS, InterfaceC0483Gt<Object> {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;

    @Nullable
    public final Handler A06;

    @Nullable
    public final GR A07;
    public final HG A08;
    public final C0503Hn A09;

    public C0831Um() {
        this(null, null, 1000000L, 2000, HG.A00);
    }

    public C0831Um(@Nullable Handler handler, @Nullable GR gr, long j, int i, HG hg) {
        this.A06 = handler;
        this.A07 = gr;
        this.A09 = new C0503Hn(i);
        this.A08 = hg;
        this.A01 = j;
    }

    private void A01(int i, long j, long j2) {
        Handler handler = this.A06;
        if (handler != null && this.A07 != null) {
            handler.post(new Gc(this, i, j, j2));
        }
    }

    @Override // com.facebook.ads.redexgen.X.GS
    public final synchronized long A5q() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0483Gt
    public final synchronized void AAS(Object obj, int i) {
        this.A02 += i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0483Gt
    public final synchronized void ACp(Object obj) {
        HD.A04(this.A00 > 0);
        long nowMs = this.A08.A5B();
        int i = (int) (nowMs - this.A03);
        this.A05 += i;
        this.A04 += this.A02;
        if (i > 0) {
            this.A09.A03((int) Math.sqrt(this.A02), (this.A02 * 8000) / i);
            if (this.A05 >= 2000 || this.A04 >= 524288) {
                this.A01 = (long) this.A09.A02(0.5f);
            }
        }
        A01(i, this.A02, this.A01);
        int sampleElapsedTimeMs = this.A00 - 1;
        this.A00 = sampleElapsedTimeMs;
        if (sampleElapsedTimeMs > 0) {
            this.A03 = nowMs;
        }
        this.A02 = 0L;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0483Gt
    public final synchronized void ACq(Object obj, C0467Gb c0467Gb) {
        if (this.A00 == 0) {
            this.A03 = this.A08.A5B();
        }
        this.A00++;
    }
}
