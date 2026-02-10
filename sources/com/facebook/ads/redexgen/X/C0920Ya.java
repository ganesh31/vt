package com.facebook.ads.redexgen.X;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.Ya, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0920Ya implements InterfaceC02094y {
    public final /* synthetic */ E9 A00;

    public C0920Ya(E9 e9) {
        this.A00 = e9;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02094y
    public final void ADd(AbstractC02024r abstractC02024r, C4U c4u, C4U c4u2) {
        this.A00.A1o(abstractC02024r, c4u, c4u2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02094y
    public final void ADf(AbstractC02024r abstractC02024r, @NonNull C4U c4u, @Nullable C4U c4u2) {
        this.A00.A0r.A0c(abstractC02024r);
        this.A00.A1p(abstractC02024r, c4u, c4u2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02094y
    public final void ADh(AbstractC02024r abstractC02024r, @NonNull C4U c4u, @NonNull C4U c4u2) {
        abstractC02024r.A0Z(false);
        if (this.A00.A0C) {
            if (this.A00.A05.A0H(abstractC02024r, abstractC02024r, c4u, c4u2)) {
                this.A00.A1N();
            }
        } else {
            if (!this.A00.A05.A0G(abstractC02024r, c4u, c4u2)) {
                return;
            }
            this.A00.A1N();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02094y
    public final void AFi(AbstractC02024r abstractC02024r) {
        this.A00.A06.A1D(abstractC02024r.A0H, this.A00.A0r);
    }
}
