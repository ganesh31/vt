package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Do, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0404Do implements Runnable {
    public final /* synthetic */ RunnableC0406Dq A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC0404Do(RunnableC0406Dq runnableC0406Dq, Throwable th) {
        this.A00 = runnableC0406Dq;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0G(1, this.A01 != null ? 4 : 2, this.A01) && !this.A00.A0F(6, 3) && !this.A00.A0F(7, 0)) {
                throw new IllegalStateException();
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
