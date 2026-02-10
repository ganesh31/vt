package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAd;
import java.util.Iterator;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public class Y0 implements C6E {
    public final List<C0976a7> A00;
    public final /* synthetic */ C0919Xz A01;

    public Y0(C0919Xz c0919Xz, List<C0976a7> list) {
        this.A01 = c0919Xz;
        this.A00 = list;
    }

    private void A00() {
        this.A01.A00.A05(true);
        this.A01.A00.A02();
        this.A01.A00.A03(0);
        Iterator<C0976a7> it = this.A00.iterator();
        while (it.hasNext()) {
            C0808Tp c0808Tp = new C0808Tp(this.A01.A01, it.next(), null, C0808Tp.A0K(), this.A01.A00.A01());
            if (c0808Tp.A0y() != null && c0808Tp.A0y().A0F() != null) {
                ((ZV) c0808Tp.A0y().A0F()).A00(c0808Tp);
            }
            this.A01.A00.A04(new NativeAd(this.A01.A01, c0808Tp));
        }
        C0556Js.A00(new Y1(this));
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAT() {
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAb() {
        A00();
    }
}
