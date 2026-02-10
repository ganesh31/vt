package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public final class UK implements InterfaceC1033bC<IQ, IV> {
    public UH A00;

    public UK(UH uh) {
        this.A00 = uh;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.b9 != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1033bC
    public final void A5L(C1030b9<IQ, IV> c1030b9, InterfaceC1019ay interfaceC1019ay) {
        int i = IO.A00[interfaceC1019ay.A81(c1030b9).ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        this.A00.A02(c1030b9, interfaceC1019ay);
    }
}
