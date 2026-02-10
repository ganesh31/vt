package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import com.facebook.infer.annotation.Nullsafe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Nullsafe(Nullsafe.Mode.LOCAL)
/* renamed from: com.facebook.ads.redexgen.X.au, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1015au {
    public final InterfaceC1019ay A00;
    public final String A01;
    public final Collection<C1030b9> A02;
    public final Collection<C1030b9> A03;
    public final List<Rect> A04;

    public C1015au(String str, InterfaceC1019ay interfaceC1019ay, List<Rect> rects, Collection<C1030b9> collection, Collection<C1030b9> collection2) {
        this.A01 = str;
        this.A00 = interfaceC1019ay;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
