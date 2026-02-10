package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class F5 extends AbstractC0962Zt {
    public final C0896Xc A00;
    public final J0 A01;

    public F5(C0896Xc c0896Xc, AnonymousClass19 anonymousClass19, List<C0808Tp> list, @Nullable J0 j0) {
        super(anonymousClass19, list, c0896Xc);
        this.A00 = c0896Xc;
        this.A01 = j0 == null ? new J0() : j0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final TF A0C(ViewGroup viewGroup, int i) {
        return new TF(new C0598Ll(this.A00, this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0962Zt, com.facebook.ads.redexgen.X.C4N
    /* renamed from: A0H */
    public final void A0E(TF tf, int i) {
        super.A0E(tf, i);
        C0598Ll c0598Ll = (C0598Ll) tf.A0l();
        A0F(c0598Ll.getImageCardView(), i);
        if (((AbstractC0962Zt) this).A01.get(i) != null) {
            c0598Ll.setTitle(((AbstractC0962Zt) this).A01.get(i).getAdHeadline());
            c0598Ll.setSubtitle(((AbstractC0962Zt) this).A01.get(i).getAdLinkDescription());
            c0598Ll.setButtonText(((AbstractC0962Zt) this).A01.get(i).getAdCallToAction());
        }
        C0808Tp c0808Tp = ((AbstractC0962Zt) this).A01.get(i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0598Ll);
        c0808Tp.A1O(c0598Ll, c0598Ll, arrayList);
    }
}
