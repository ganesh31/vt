package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class EM implements Runnable {
    public final /* synthetic */ BR A00;

    public EM(BR br) {
        this.A00 = br;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0G) {
                this.A00.A08.AAc(this.A00);
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
