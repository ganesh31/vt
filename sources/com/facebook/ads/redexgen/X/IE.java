package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class IE implements Runnable {
    public final /* synthetic */ C0344Ap A00;
    public final /* synthetic */ IF A01;

    public IE(IF r1, C0344Ap c0344Ap) {
        this.A01 = r1;
        this.A00 = c0344Ap;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A00();
            this.A01.A01.ACx(this.A00);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
