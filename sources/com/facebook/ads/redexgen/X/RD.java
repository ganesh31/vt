package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class RD extends K1 {
    public static String[] A04 = {"pUIboC8CwdUMtM1tPR8iEtPz8p", "ladzvmq", "gZiIZXhhpFNWaRiPv", "vQtAVDGFp8M", "7j30UYRlUEXcM4Kd2wK", "XchzO9Mtzl1GyvdPdWlZd1J0iwZmFx3H", "VTwPVxpRcW0", "YPnzN72MuP4y3lnuBhqZ0NoSyY"};
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ RA A02;
    public final /* synthetic */ Q7 A03;

    public RD(RA ra, Q7 q7, int i, int i2) {
        this.A02 = ra;
        this.A03 = q7;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A03 == Q7.A07) {
            this.A02.A0L(EnumC0521Ih.A0q);
            this.A02.A0A.A0E().A2x();
            this.A02.A0B.A02(RA.A0C());
            return;
        }
        if (this.A03 == Q7.A03) {
            this.A02.A0L(EnumC0521Ih.A0l);
            this.A02.A03 = true;
            this.A02.A0B.A02(RA.A0G);
            this.A02.A0K(this.A00);
            return;
        }
        Q7 q7 = this.A03;
        Q7 q72 = Q7.A06;
        String[] strArr = A04;
        if (strArr[0].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A04[5] = "Wlqb3PCyph61UkVVxo7ng7VZa1hYfmo4";
        if (q7 == q72) {
            this.A02.A0L(EnumC0521Ih.A0k);
            this.A02.A0A.A0E().A2p();
            this.A02.A03 = true;
            this.A02.A07.removeCallbacksAndMessages(null);
            C8U c8u = this.A02.A0B;
            int i = this.A01;
            c8u.A02(new AnonymousClass72(i, i));
            this.A02.A0K(this.A01);
            return;
        }
        if (this.A03 == Q7.A0A) {
            if (IK.A1Q(this.A02.A0A)) {
                this.A02.A0A.A0A().ADA();
            }
            this.A02.A0L(EnumC0521Ih.A0o);
            this.A02.A0A.A0E().A34();
            this.A02.A0B.A02(RA.A0H);
            this.A02.A07.removeCallbacksAndMessages(null);
            this.A02.A0H();
            return;
        }
        if (this.A03 == Q7.A05) {
            this.A02.A0L(EnumC0521Ih.A0n);
            this.A02.A0A.A0E().A2t();
            C8U c8u2 = this.A02.A0B;
            final int i2 = this.A00;
            c8u2.A02(new PP(i2) { // from class: com.facebook.ads.redexgen.X.6z
            });
            this.A02.A07.removeCallbacksAndMessages(null);
            this.A02.A0K(this.A00);
            return;
        }
        if (this.A03 == Q7.A04) {
            this.A02.A0L(EnumC0521Ih.A0m);
            this.A02.A0A.A0E().A2q();
            this.A02.A0B.A02(RA.A0K);
            this.A02.A07.removeCallbacksAndMessages(null);
            return;
        }
        if (this.A03 == Q7.A09) {
            this.A02.A0L(EnumC0521Ih.A0k);
            this.A02.A0A.A0E().A2z();
            this.A02.A03 = true;
            this.A02.A07.removeCallbacksAndMessages(null);
            this.A02.A0B.A02(new AnonymousClass72(this.A00, this.A01));
            this.A02.A0K(this.A00);
        }
    }
}
