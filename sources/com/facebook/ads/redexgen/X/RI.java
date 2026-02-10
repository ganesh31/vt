package com.facebook.ads.redexgen.X;

/* loaded from: assets/audience_network.dex */
public class RI implements QZ {
    public static String[] A01 = {"uB1RC", "E7rLPB8klTW5J9FjuULp7NzB4AWE19Zm", "BGfRoGqubHgomR1aknLAm7BQoVqY9Rjo", "2aqRDajB7mkFiu8JUeuEjEkcXKsGj4gd", "YPIu8FWl8tmTV", "O2dNNTCX3dr0fdBVB7HhwqWACslxe6aK", "WKmspm9NaQlidgYEldSczPSkp8W1cJlS", "CDbKVWoo3Luj5aOlcVCk0HC1kDrFWNgV"};
    public final /* synthetic */ P5 A00;

    public RI(P5 p5) {
        this.A00 = p5;
    }

    @Override // com.facebook.ads.redexgen.X.QZ
    public final void ADe() {
        if (this.A00.A02 != null) {
            P5 p5 = this.A00;
            if (A01[3].charAt(8) == 'm') {
                throw new RuntimeException();
            }
            A01[3] = "G62o5XZ8JRlbj2NUyH9KkdSeUCUXeXTA";
            p5.A02.A3t(this.A00.A03.A7d());
        }
    }

    @Override // com.facebook.ads.redexgen.X.QZ
    public final void ADg(C0717Qb c0717Qb) {
        if (this.A00.A02 == null) {
            return;
        }
        if (c0717Qb != null && c0717Qb.A00()) {
            InterfaceC0596Lj interfaceC0596Lj = this.A00.A02;
            P5 p5 = this.A00;
            if (A01[5].length() == 14) {
                throw new RuntimeException();
            }
            A01[1] = "MYgqySdSEunU6EGhIZ8lv2VKjJmAUpiH";
            interfaceC0596Lj.A3t(p5.A03.A7e());
            return;
        }
        this.A00.A02.A3t(this.A00.A03.A7d());
    }
}
