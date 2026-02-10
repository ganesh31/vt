package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Zy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0967Zy extends AbstractC00990p {
    public static String[] A05 = {"RwkPFHsv9wotgH8PCqYhpIij5lIi", "drIC7gYxypHASOm9CvVJaHIQeep0", "f0dvIXyq27iv5zRXvkJTu2cqkG", "fzusVvXWPget8SSdASQ7tAMFHi8p37he", "Ar6p", "jDkSEm6Ik6fEWWn08WKTicIvFe3Dtksc", "J7vaKr0jTjoObEFZmlhET1S0K8S4ujA7", "2rimL2d5m8eNJCurq2ysJBza56R6EvG7"};
    public static final String A06 = C0967Zy.class.getSimpleName();
    public C0969a0 A00;
    public boolean A01;
    public final C0896Xc A02;
    public final InterfaceC0514Ia A03;
    public final N0 A04;

    public C0967Zy(C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, N0 n0, QA qa, AbstractC01000q abstractC01000q) {
        super(c0896Xc, abstractC01000q, qa);
        this.A03 = interfaceC0514Ia;
        this.A04 = n0;
        this.A02 = c0896Xc;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC00990p
    public final void A06(Map<String, String> map) {
        C0969a0 c0969a0 = this.A00;
        if (c0969a0 != null && !TextUtils.isEmpty(c0969a0.A6B())) {
            this.A02.A0E().A2Z();
            AnonymousClass29.A00(this.A00.A05());
            InterfaceC0514Ia interfaceC0514Ia = this.A03;
            String strA6B = this.A00.A6B();
            String[] strArr = A05;
            if (strArr[7].charAt(31) != strArr[6].charAt(31)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[0] = "Tkg0tGhzpCvpbpNuTPjRHtf4b45H";
            strArr2[1] = "dBPpzaB1YNfwJk5banXGE19c57tB";
            interfaceC0514Ia.A9H(strA6B, map);
        }
    }

    public final synchronized void A07() {
        if (!this.A01 && this.A00 != null) {
            this.A01 = true;
            if (!TextUtils.isEmpty(this.A00.A03())) {
                LF.A00(new C0968Zz(this));
            }
        }
    }

    public final void A08(C0969a0 c0969a0) {
        this.A00 = c0969a0;
    }
}
