package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.Xh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0901Xh extends K1 {
    public final /* synthetic */ C6E A00;
    public final /* synthetic */ C6F A01;
    public final /* synthetic */ C6M A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ ArrayList A04;

    public C0901Xh(C6M c6m, ArrayList arrayList, C6E c6e, C6F c6f, ArrayList arrayList2) {
        this.A02 = c6m;
        this.A03 = arrayList;
        this.A00 = c6e;
        this.A01 = c6f;
        this.A04 = arrayList2;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        AtomicBoolean atomicBooleanA0D = C6M.A0D(this.A03);
        if (this.A02.A04 instanceof C0896Xc) {
            C0896Xc adContext = (C0896Xc) this.A02.A04;
            if (atomicBooleanA0D.get()) {
                adContext.A0E().A3x(LC.A01(this.A02.A00));
            } else {
                adContext.A0E().A3w(LC.A01(this.A02.A00));
            }
        }
        this.A02.A02.post(new C0902Xi(this, atomicBooleanA0D));
        C6M.A0D(this.A04);
    }
}
