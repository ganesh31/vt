package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public class RP extends Q9 {
    public final /* synthetic */ InterfaceC0514Ia A00;
    public final /* synthetic */ LD A01;
    public final /* synthetic */ C0677On A02;
    public final /* synthetic */ RM A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public RP(RM rm, String str, C0677On c0677On, InterfaceC0514Ia interfaceC0514Ia, Map map, LD ld) {
        this.A03 = rm;
        this.A04 = str;
        this.A02 = c0677On;
        this.A00 = interfaceC0514Ia;
        this.A05 = map;
        this.A01 = ld;
    }

    @Override // com.facebook.ads.redexgen.X.Q9
    public final void A02() {
        if (!this.A03.A01.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A07.get(this.A02.A02())) {
            this.A00.A9H(this.A04, new NA(this.A05).A03(this.A03.A02).A02(this.A01).A05());
            this.A03.A07.put(this.A02.A02(), true);
        }
    }
}
