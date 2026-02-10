package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* renamed from: com.facebook.ads.redexgen.X.Yy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0941Yy<K, V> extends AbstractC01452j<K, V> {
    public final /* synthetic */ C0940Yx A00;

    public C0941Yy(C0940Yx c0940Yx) {
        this.A00 = c0940Yx;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final int A04() {
        return ((C01482m) this.A00).A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final int A05(Object obj) {
        return this.A00.A08(obj);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final int A06(Object obj) {
        return this.A00.A07(obj);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final Object A07(int i, int i2) {
        return this.A00.A02[(i << 1) + i2];
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final V A08(int i, V value) {
        return this.A00.A0C(i, value);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final Map<K, V> A0A() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final void A0D() {
        this.A00.clear();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final void A0E(int i) {
        this.A00.A0A(i);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC01452j
    public final void A0F(K key, V value) {
        this.A00.put(key, value);
    }
}
