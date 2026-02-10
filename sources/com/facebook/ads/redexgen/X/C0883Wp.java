package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Wp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0883Wp implements InterfaceC0329Aa {
    public final C0877Wj A00 = new C0877Wj();
    public final C0876Wi A01 = new C0876Wi();
    public final AE[] A02;

    public C0883Wp(AE... aeArr) {
        this.A02 = (AE[]) Arrays.copyOf(aeArr, aeArr.length + 2);
        AE[] aeArr2 = this.A02;
        aeArr2[aeArr.length] = this.A00;
        aeArr2[aeArr.length + 1] = this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0329Aa
    public final C03049a A3R(C03049a c03049a) {
        this.A00.A0B(c03049a.A02);
        return new C03049a(this.A01.A01(c03049a.A01), this.A01.A00(c03049a.A00), c03049a.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0329Aa
    public final AE[] A5n() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0329Aa
    public final long A76(long j) {
        return this.A01.A02(j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0329Aa
    public final long A7h() {
        return this.A00.A0A();
    }
}
