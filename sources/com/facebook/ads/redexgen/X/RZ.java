package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class RZ implements C5D {
    public final /* synthetic */ C5F A00;
    public final /* synthetic */ C7G A01;

    public RZ(C7G c7g, C5F c5f) {
        this.A01 = c7g;
        this.A00 = c5f;
    }

    @Override // com.facebook.ads.redexgen.X.C5D
    public final boolean A8b() {
        if (!this.A01.A0X()) {
            if (this.A01.A0Y()) {
                return true;
            }
            return this.A01.A0Z();
        }
        this.A01.A0W(this.A00);
        return true;
    }
}
