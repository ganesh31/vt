package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ug, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0825Ug implements GW {
    public final InterfaceC0483Gt<? super C0826Uh> A00;

    public C0825Ug() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.FileDataSource> */
    public C0825Ug(InterfaceC0483Gt<? super C0826Uh> interfaceC0483Gt) {
        this.A00 = interfaceC0483Gt;
    }

    @Override // com.facebook.ads.redexgen.X.GW
    public final GX A4H() {
        return new C0826Uh(this.A00);
    }
}
