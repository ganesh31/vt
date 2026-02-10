package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.2N, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C2N extends AbstractC0345Aq {
    public final int A00;
    public final int A01;
    public final InterfaceC0483Gt<? super GX> A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C2N(String str, InterfaceC0483Gt<? super GX> interfaceC0483Gt) {
        this(str, interfaceC0483Gt, 8000, 8000, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C2N(String str, InterfaceC0483Gt<? super GX> interfaceC0483Gt, int i, int i2, boolean z) {
        this.A03 = str;
        this.A02 = interfaceC0483Gt;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0345Aq
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C0347As A01(C0472Gi c0472Gi) {
        return new C0347As(this.A03, null, this.A02, this.A00, this.A01, this.A04, c0472Gi);
    }
}
