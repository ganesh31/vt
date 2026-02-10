package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ad, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0332Ad extends C0924Ye {
    public static String[] A08 = {"bHvO3zM", "7z8VpEP", "iw2Y0c", "LME8njBPiXs011hhslbtp", "9K0lNzbR5X2b0vS5", "Pt0EnZUFnGQLsNks8pQcEgn0FivkNzUh", "t6anbflpJj2CGicCnIMdWTRCydsD", "D9TL9YTSSd0lWzGeUvgWfvwaUF0YdAOx"};
    public float A00;
    public int A01;
    public int A02;
    public C0335Ag A03;
    public int[] A04;
    public final C0896Xc A05;
    public final Og A06;
    public final C0671Oh A07;

    public C0332Ad(C0896Xc c0896Xc, C0671Oh c0671Oh, Og og) {
        super(c0896Xc);
        this.A02 = 0;
        this.A00 = 50.0f;
        this.A05 = c0896Xc;
        this.A07 = c0671Oh;
        this.A06 = og;
        this.A01 = -1;
        this.A03 = new C0335Ag(this, this.A05);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    @Override // com.facebook.ads.redexgen.X.C4Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1J(com.facebook.ads.redexgen.X.C01924h r17, com.facebook.ads.redexgen.X.C01994o r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0332Ad.A1J(com.facebook.ads.redexgen.X.4h, com.facebook.ads.redexgen.X.4o, int, int):void");
    }

    @Override // com.facebook.ads.redexgen.X.C0924Ye, com.facebook.ads.redexgen.X.C4Z
    public final void A1t(int i) {
        A2F(i, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.C0924Ye, com.facebook.ads.redexgen.X.C4Z
    public final void A21(E9 e9, C01994o c01994o, int i) {
        this.A03.A0A(i);
        A1L(this.A03);
    }

    public final void A2K(double d) {
        if (d <= 0.0d) {
            d = 1.0d;
        }
        this.A00 = (float) (50.0d / d);
        this.A03 = new C0335Ag(this, this.A05);
    }

    public final void A2L(int i) {
        this.A01 = i;
    }

    public final void A2M(int i) {
        this.A02 = i;
    }
}
