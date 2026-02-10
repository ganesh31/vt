package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class T4 implements InterfaceC0594Lh {
    public final /* synthetic */ T0 A00;

    public T4(T0 t0) {
        this.A00 = t0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0594Lh
    public final void AAW() {
        if (this.A00.A0Z() && !this.A00.A0T.get()) {
            this.A00.A0R.A07(this.A00);
            return;
        }
        if (!this.A00.A0V || this.A00.A0T.get() || !this.A00.A0Y()) {
            this.A00.A0L.A04(EnumC0521Ih.A07, null);
            this.A00.A0O.A3t(this.A00.A0P.A6b());
        } else {
            this.A00.A0Y.setToolbarActionMode(0);
            this.A00.A0M();
        }
    }
}
