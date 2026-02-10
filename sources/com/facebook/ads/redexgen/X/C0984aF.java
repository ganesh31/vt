package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;

/* renamed from: com.facebook.ads.redexgen.X.aF, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0984aF implements InterfaceC02225l {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C0979aA A01;
    public final /* synthetic */ C0979aA A02;
    public final /* synthetic */ C8B A03;

    public C0984aF(C0979aA c0979aA, int i, C8B c8b, C0979aA c0979aA2) {
        this.A01 = c0979aA;
        this.A00 = i;
        this.A03 = c8b;
        this.A02 = c0979aA2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAD() {
        this.A01.A0B(this.A00, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02225l
    public final void AAE() {
        this.A01.A00.ABP(this.A02, JA.A00(AdErrorType.NO_FILL));
    }
}
