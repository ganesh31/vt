package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Yj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0929Yj implements InterfaceC01703k {
    public final /* synthetic */ ED A00;
    public final /* synthetic */ C01663f A01;

    public C0929Yj(ED ed, C01663f c01663f) {
        this.A00 = ed;
        this.A01 = c01663f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01703k
    public final Object A4G(int i) {
        C01643d compatInfo = this.A01.A00(i);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01703k
    public final List<Object> A5Q(String str, int i) {
        List<C01643d> listA03 = this.A01.A03(str, i);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int i2 = 0; i2 < infoCount; i2++) {
            arrayList.add(listA03.get(i2).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01703k
    public final Object A5R(int i) {
        C01643d compatInfo = this.A01.A01(i);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01703k
    public final boolean ADR(int i, int i2, Bundle bundle) {
        return this.A01.A04(i, i2, bundle);
    }
}
