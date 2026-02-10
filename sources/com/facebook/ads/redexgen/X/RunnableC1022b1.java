package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.b1, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC1022b1 implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1021b0 A01;

    public RunnableC1022b1(C1021b0 c1021b0, int i) {
        this.A01 = c1021b0;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (this.A01.A01) {
                this.A01.A04(this.A01.A05.A9v());
                this.A01.A04.postDelayed(this.A01.A09, this.A00);
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
