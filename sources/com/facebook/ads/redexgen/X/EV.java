package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class EV implements Runnable {
    public final /* synthetic */ C0420Ee A00;
    public final /* synthetic */ InterfaceC0423Eh A01;

    public EV(C0420Ee c0420Ee, InterfaceC0423Eh interfaceC0423Eh) {
        this.A00 = c0420Ee;
        this.A01 = interfaceC0423Eh;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A01.ABi(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
