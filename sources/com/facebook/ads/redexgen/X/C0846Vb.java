package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Vb, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0846Vb implements InterfaceC0379Cj {
    public static String[] A02 = {"KDcVXuz53RpoF9UEOZ96l2VZuhVX9ip0", "CKRJ1Pqx0SMvAzHTc14bPVY1Im6KLWKe", "CZRg2SIX1VWZgfyXTOdEl1", "FcRR7mDk42dnDG0ym1pZJ2", "QPo", "3iSkzhZlTwG2jcdx249ci8whKDsXKTKF", "nuc6nRuUqT3GqwIih", "HhkYvD09GQfRAuSaGWngxJEfFHmtitdD"};
    public final C0491Hb A00 = new C0491Hb(new byte[4]);
    public final /* synthetic */ VZ A01;

    public C0846Vb(VZ vz) {
        this.A01 = vz;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0379Cj
    public final void A4B(C0492Hc c0492Hc) {
        int tableId = c0492Hc.A0E();
        if (tableId != 0) {
            return;
        }
        c0492Hc.A0Z(7);
        int iA04 = c0492Hc.A04() / 4;
        for (int programNumber = 0; programNumber < iA04; programNumber++) {
            c0492Hc.A0a(this.A00, 4);
            int iA042 = this.A00.A04(16);
            this.A00.A08(3);
            if (iA042 == 0) {
                this.A00.A08(13);
            } else {
                int i = this.A00.A04(13);
                this.A01.A06.put(i, new C0849Ve(new C0845Va(this.A01, i)));
                VZ.A01(this.A01);
            }
        }
        int i2 = this.A01.A05;
        int programCount = A02[4].length();
        if (programCount == 11) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[3] = "4awIAPS5zJKVkKN48BLjJX";
        strArr[2] = "yyhTqQNSKamLuuIUjTGErW";
        if (i2 != 2) {
            this.A01.A06.remove(0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0379Cj
    public final void A8X(C0504Ho c0504Ho, BX bx, C0384Cp c0384Cp) {
    }
}
