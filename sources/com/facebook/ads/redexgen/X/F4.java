package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class F4 extends AbstractC0962Zt {
    public final C0896Xc A00;

    public F4(AnonymousClass19 anonymousClass19, List<C0808Tp> list, C0896Xc c0896Xc) {
        super(anonymousClass19, list, c0896Xc);
        this.A00 = c0896Xc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final TF A0C(ViewGroup viewGroup, int i) {
        return new TF(new C0603Lq(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0962Zt, com.facebook.ads.redexgen.X.C4N
    /* renamed from: A0H */
    public final void A0E(TF tf, int i) {
        super.A0E(tf, i);
        C0603Lq c0603Lq = (C0603Lq) tf.A0l();
        M2 imageView = (M2) c0603Lq.getImageCardView();
        imageView.setImageDrawable(null);
        A0F(imageView, i);
        C0808Tp childAd = ((AbstractC0962Zt) this).A01.get(i);
        childAd.A11().A0G(this.A00);
        childAd.A1N(c0603Lq, c0603Lq);
    }
}
