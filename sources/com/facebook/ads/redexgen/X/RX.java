package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class RX implements O2 {
    public static String[] A02 = {"z07VqEjGvJ", "HVUavbLQzawZdZVBJZvs2mdfMmVurwko", "OXCJr9QWCT6iNhGP7b2SKXpA8jzUGtxO", "XfWPaMhvYm", "d0mI5Otk4DkPTVLBqA06pYB2qhxVYO4x", "4lS6eLthtLYEvbxsvILcFz16jeQVP", "9TNy9PrFUeRgfy9Rk5pKZK4U", "r8zM3TRfMT7OJmVxj71ND5jlCBdKG"};
    public final /* synthetic */ C0677On A00;
    public final /* synthetic */ RW A01;

    public RX(RW rw, C0677On c0677On) {
        this.A01 = rw;
        this.A00 = c0677On;
    }

    @Override // com.facebook.ads.redexgen.X.O2
    public final void AAF() {
        if (this.A00.A02() == 0) {
            QA qa = this.A01.A01;
            String[] strArr = A02;
            if (strArr[3].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "rJocaZsUv9";
            strArr2[6] = "3nzpDtzjz9tePwbisyAfJiul";
            qa.A0U();
        }
        if (this.A01.A02 != null) {
            this.A01.A02.A0U();
        }
    }
}
