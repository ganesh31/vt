package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C02526v extends AbstractC0632Mt {
    public final /* synthetic */ C0560Jx A00;

    public C02526v(C0560Jx c0560Jx) {
        this.A00 = c0560Jx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8V
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(NC nc) {
        if (!this.A00.A03 || !this.A00.A02) {
            return;
        }
        this.A00.A03 = false;
        if (!this.A00.A0D(EnumC0696Pg.A04) && !this.A00.A04) {
            if (!this.A00.A0D(EnumC0696Pg.A03)) {
                return;
            }
            this.A00.A03();
            this.A00.A06(true, true);
            return;
        }
        this.A00.A04 = false;
        this.A00.A05.postDelayed(new KC(this), this.A00.A00);
    }
}
