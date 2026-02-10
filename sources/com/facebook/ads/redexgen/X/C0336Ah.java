package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* renamed from: com.facebook.ads.redexgen.X.Ah, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0336Ah implements InterfaceC0807To {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C0336Ah(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0528Io
    public final void AA4() {
        C0556Js.A00(new C0803Tk(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0528Io
    public final void AA8() {
        C0556Js.A00(new C0804Tl(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0528Io
    public final void AAv(JA ja) {
        C0556Js.A00(new C0806Tn(this, ja));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0528Io
    public final void ABb() {
        C0556Js.A00(new C0802Tj(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0807To
    public final void ABg() {
        C0556Js.A00(new C0805Tm(this));
    }
}
