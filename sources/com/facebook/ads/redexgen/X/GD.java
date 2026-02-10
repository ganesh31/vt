package com.facebook.ads.redexgen.X;

import java.util.Map;

/* loaded from: assets/audience_network.dex */
public abstract class GD implements InterfaceC0739Qx {
    public final EnumC0731Qp A00;
    public final C4R A01;

    public GD(C4R c4r, EnumC0731Qp enumC0731Qp) {
        this.A01 = c4r;
        this.A00 = enumC0731Qp;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0739Qx
    public void A3P(Map<InterfaceC0721Qf, R2> map, Map<InterfaceC0468Gd, EnumC0731Qp> map2) {
        map2.put(this.A01, this.A00);
    }
}
