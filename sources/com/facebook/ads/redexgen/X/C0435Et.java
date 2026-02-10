package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.Et, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0435Et extends AbstractC0943Za {

    @Nullable
    public View A00;
    public C0411Dv A01;

    public C0435Et(C0411Dv c0411Dv, C01251p c01251p) {
        super(c0411Dv, c01251p);
        this.A01 = c0411Dv;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0L() {
        if (this.A00 != null) {
            this.A01.A0E().A3o();
            this.A06.A0E(this.A00);
        } else {
            this.A01.A0E().A3p();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0N(InterfaceC00970n interfaceC00970n, C8A c8a, AnonymousClass88 anonymousClass88, C01261q c01261q) {
        this.A01.A0E().A3i();
        C0979aA c0979aA = (C0979aA) interfaceC00970n;
        C0946Zd c0946Zd = new C0946Zd(this, c01261q, c0979aA);
        A0E().postDelayed(c0946Zd, c8a.A05().A05());
        c0979aA.A0I(this.A01, this.A08, this.A07.A07, new C0945Zc(this, c0946Zd), c01261q);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0Q(String str) {
        this.A01.A0E().A3n(str != null);
        super.A0Q(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0943Za
    public final void A0T(boolean z) {
        super.A0T(z);
        this.A00 = null;
    }
}
