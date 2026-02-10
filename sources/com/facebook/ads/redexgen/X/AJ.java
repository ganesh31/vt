package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class AJ implements Runnable {
    public final /* synthetic */ AL A00;
    public final /* synthetic */ C0344Ap A01;

    public AJ(AL al, C0344Ap c0344Ap) {
        this.A00 = al;
        this.A01 = c0344Ap;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A00();
            this.A00.A01.AAH(this.A01);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
