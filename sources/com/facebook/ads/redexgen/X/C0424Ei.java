package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ei, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0424Ei extends TO<ZU> {
    public static String[] A00 = {"ByMq6MLqhjUJsdWB3RBIp", "zuOr3", "msyHKBX3wHVeYE5obxbctQprcgEzI02t", "I3sOgeRwcNYGF4oixOV5Q17", "dcB", "ibtCqc8qysdz0E5AMIDmPhuL1XZA", "mNtKCg4kzaH6sXUtb2oDuqx2", "ObFvkEusatMYzjWaq72f4FkWXHrQjerH"};

    public C0424Ei(ZU zu) {
        super(zu);
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        ZU zuA07 = A07();
        if (zuA07 == null) {
            return;
        }
        C0896Xc c0896Xc = zuA07.A08;
        String[] strArr = A00;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A00[5] = "SiVLKh";
        if (C0589Lc.A02(c0896Xc)) {
            zuA07.A07();
        } else {
            zuA07.A05.postDelayed(zuA07.A0C, 5000L);
        }
    }
}
