package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public class EZ implements Runnable {
    public final /* synthetic */ C0420Ee A00;
    public final /* synthetic */ C0421Ef A01;
    public final /* synthetic */ C0422Eg A02;
    public final /* synthetic */ InterfaceC0423Eh A03;
    public final /* synthetic */ IOException A04;
    public final /* synthetic */ boolean A05;

    public EZ(C0420Ee c0420Ee, InterfaceC0423Eh interfaceC0423Eh, C0421Ef c0421Ef, C0422Eg c0422Eg, IOException iOException, boolean z) {
        this.A00 = c0420Ee;
        this.A03 = interfaceC0423Eh;
        this.A01 = c0421Ef;
        this.A02 = c0422Eg;
        this.A04 = iOException;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A03.ABW(this.A00.A00, this.A00.A01, this.A01, this.A02, this.A04, this.A05);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
