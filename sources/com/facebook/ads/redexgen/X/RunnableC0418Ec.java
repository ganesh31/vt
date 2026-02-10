package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ec, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0418Ec implements Runnable {
    public final /* synthetic */ C0420Ee A00;
    public final /* synthetic */ C0422Eg A01;
    public final /* synthetic */ InterfaceC0423Eh A02;

    public RunnableC0418Ec(C0420Ee c0420Ee, InterfaceC0423Eh interfaceC0423Eh, C0422Eg c0422Eg) {
        this.A00 = c0420Ee;
        this.A02 = interfaceC0423Eh;
        this.A01 = c0422Eg;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A02.AAm(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
