package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Sr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0785Sr implements InterfaceC0634Mv {
    public final /* synthetic */ C0625Mm A00;

    public C0785Sr(C0625Mm c0625Mm) {
        this.A00 = c0625Mm;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0634Mv
    public final void AAM(boolean z) {
        if (this.A00.A07 && this.A00.A00 != null) {
            this.A00.A00.setEnabled(z);
            this.A00.A00.setAlpha(z ? 1.0f : 0.3f);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0634Mv
    public final void AB2(boolean z) {
        if (this.A00.A07 && this.A00.A02 != null) {
            this.A00.A02.setEnabled(z);
            this.A00.A02.setAlpha(z ? 1.0f : 0.3f);
        }
    }
}
