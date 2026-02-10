package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01060w extends C2M implements InterfaceC0536Iw {
    public C03109g A00;

    @Nullable
    public List<C0677On> A01;

    public C01060w(C0896Xc c0896Xc) {
        super(c0896Xc);
        this.A00 = new C03109g(this, 1, null, null, null);
    }

    public final void A23(QA qa) {
        C03109g c03109g = this.A00;
        if (c03109g != null) {
            c03109g.A0d(qa);
        }
    }

    public C03109g getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0e(this.A01);
    }
}
