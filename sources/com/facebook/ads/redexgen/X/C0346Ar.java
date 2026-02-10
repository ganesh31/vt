package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ar, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0346Ar extends Thread {
    public final /* synthetic */ AbstractC0872We A00;

    public C0346Ar(AbstractC0872We abstractC0872We) {
        this.A00 = abstractC0872We;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0M();
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
