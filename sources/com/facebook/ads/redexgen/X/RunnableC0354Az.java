package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Az, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0354Az implements Runnable {
    public final /* synthetic */ B2 A00;
    public final /* synthetic */ B3 A01;

    public RunnableC0354Az(B2 b2, B3 b3) {
        this.A00 = b2;
        this.A01 = b3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A01.AAp();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
