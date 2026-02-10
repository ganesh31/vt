package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.So, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0782So extends C4N<RW> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC0596Lj A03;
    public QA A04;
    public String A05;
    public List<C0677On> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC0961Zs A08;
    public final C6M A09;
    public final C0896Xc A0A;
    public final InterfaceC0514Ia A0B;
    public final C0808Tp A0C;
    public final LD A0D;
    public final C03109g A0E;
    public final JW A0F;

    public C0782So(C0896Xc c0896Xc, List<C0677On> list, AbstractC0961Zs abstractC0961Zs, InterfaceC0514Ia interfaceC0514Ia, C0808Tp c0808Tp, InterfaceC0596Lj interfaceC0596Lj, String str, C03109g c03109g, @Nullable JW jw) {
        this.A0A = c0896Xc;
        this.A0B = interfaceC0514Ia;
        this.A0C = c0808Tp;
        this.A09 = c0808Tp.A10();
        this.A04 = c0808Tp.A1A();
        this.A0D = c0808Tp.A19();
        this.A03 = interfaceC0596Lj;
        this.A08 = abstractC0961Zs;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c03109g;
        this.A0F = jw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final RW A0C(ViewGroup viewGroup, int i) {
        return new RW(NJ.A00(new C0650Nl(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0I(this.A0F).A0G(this.A0C).A0J(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(RW rw, int i) {
        C0677On c0677On = this.A06.get(i);
        rw.A0m(this.A04);
        rw.A0l(c0677On, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int i, int i2, int i3) {
        boolean needsUpdate = i != this.A00;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        if (needsUpdate) {
            A06();
        }
    }

    public final void A0G(QA qa) {
        this.A04 = qa;
    }
}
