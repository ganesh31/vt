package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0650Nl {

    @Nullable
    public View A02;

    @Nullable
    public C0808Tp A03;

    @Nullable
    public AbstractC0595Li A04;

    @Nullable
    public JW A05;

    @Nullable
    public final View A06;
    public final AbstractC0961Zs A07;
    public final C0896Xc A08;
    public final InterfaceC0514Ia A09;
    public final LD A0A;
    public final InterfaceC0596Lj A0B;
    public final QA A0C;
    public int A01 = 0;
    public int A00 = 1;

    public C0650Nl(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, InterfaceC0596Lj interfaceC0596Lj, AbstractC0961Zs abstractC0961Zs, @Nullable View view, QA qa, LD ld) {
        this.A08 = c0896Xc;
        this.A09 = interfaceC0514Ia;
        this.A0B = interfaceC0596Lj;
        this.A07 = abstractC0961Zs;
        this.A06 = view;
        this.A0C = qa;
        this.A0A = ld;
    }

    public final C0650Nl A0D(int i) {
        this.A00 = i;
        return this;
    }

    public final C0650Nl A0E(int i) {
        this.A01 = i;
        return this;
    }

    public final C0650Nl A0F(View view) {
        this.A02 = view;
        return this;
    }

    public final C0650Nl A0G(C0808Tp c0808Tp) {
        this.A03 = c0808Tp;
        return this;
    }

    public final C0650Nl A0H(AbstractC0595Li abstractC0595Li) {
        this.A04 = abstractC0595Li;
        return this;
    }

    public final C0650Nl A0I(JW jw) {
        this.A05 = jw;
        return this;
    }

    public final C0651Nm A0J() {
        return new C0651Nm(this);
    }
}
