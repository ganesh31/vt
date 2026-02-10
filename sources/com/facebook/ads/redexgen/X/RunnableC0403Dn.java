package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Dn, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0403Dn implements Runnable {
    public final /* synthetic */ RunnableC0406Dq A00;

    public RunnableC0403Dn(RunnableC0406Dq runnableC0406Dq) {
        this.A00 = runnableC0406Dq;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0F(5, 3);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
