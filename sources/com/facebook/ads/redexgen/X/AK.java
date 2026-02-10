package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class AK implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AL A01;

    public AK(AL al, int i) {
        this.A01 = al;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A01.AAK(this.A00);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
