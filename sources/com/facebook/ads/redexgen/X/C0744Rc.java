package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Rc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0744Rc extends C4N<RW> {
    public int A00;
    public int A01;
    public int A02;
    public AbstractC0595Li A03;

    @Nullable
    public InterfaceC0596Lj A04;
    public String A05;
    public List<C0677On> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC0961Zs A08;
    public final C6M A09;
    public final C0896Xc A0A;
    public final InterfaceC0514Ia A0B;
    public final LD A0C;
    public final C0745Rd A0D;
    public final JW A0E;
    public final QA A0F;

    public C0744Rc(C0896Xc c0896Xc, List<C0677On> list, AbstractC0961Zs abstractC0961Zs, InterfaceC0514Ia interfaceC0514Ia, C6M c6m, QA qa, LD ld, InterfaceC0596Lj interfaceC0596Lj, String str, C0745Rd c0745Rd, JW jw, AbstractC0595Li abstractC0595Li) {
        this.A0A = c0896Xc;
        this.A0B = interfaceC0514Ia;
        this.A09 = c6m;
        this.A0F = qa;
        this.A0C = ld;
        this.A04 = interfaceC0596Lj;
        this.A08 = abstractC0961Zs;
        this.A06 = list;
        this.A05 = str;
        this.A0D = c0745Rd;
        this.A0E = jw;
        this.A03 = abstractC0595Li;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    @Nullable
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final RW A0C(ViewGroup viewGroup, int i) {
        InterfaceC0596Lj interfaceC0596Lj = this.A04;
        if (interfaceC0596Lj == null || this.A00 == 0) {
            return null;
        }
        return new RW(NJ.A01(new C0650Nl(this.A0A, this.A0B, interfaceC0596Lj, this.A08, null, this.A0F, this.A0C).A0I(this.A0E).A0H(this.A03).A0J(), this.A05, this.A0D), this.A07, this.A0F, this.A06.size(), this.A0A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A0E(RW rw, int i) {
        rw.A0l(this.A06.get(i), this.A0B, this.A09, this.A0C, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    public final int A0D() {
        return this.A06.size();
    }

    public final void A0F(int i, int i2, int i3) {
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
    }
}
