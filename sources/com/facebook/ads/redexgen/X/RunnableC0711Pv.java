package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Pv, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0711Pv implements Runnable {
    public final /* synthetic */ C0714Py A00;

    public RunnableC0711Pv(C0714Py c0714Py) {
        this.A00 = c0714Py;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A09();
            this.A00.A04.removeCallbacks(this);
            this.A00.A04.postDelayed(this, 250L);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
