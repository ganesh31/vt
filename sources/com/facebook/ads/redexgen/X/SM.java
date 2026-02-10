package com.facebook.ads.redexgen.X;

import androidx.annotation.RequiresApi;

/* loaded from: assets/audience_network.dex */
public class SM implements InterfaceC0633Mu {
    public static String[] A01 = {"kBW4xLQ0UagetoFfZBciP8yG8j8W9VjJ", "CuM3P9amPTPJ5VHvR15Uue2Gct3r32Ot", "lbGRsJ8fypW9S7UDq3wjuqDAeCT4ZPX8", "CX6eEzMwkcIPtUXHSQR62noGC5y", "Dd2JYkt6fB7OqeIXSHoD4gCnoZc1iMAP", "m18x0ngOflO", "jU1O956PNCfHvoVw6Wvh6mauWMk", "8DHuyV3l5L6zPCdvs"};
    public final /* synthetic */ SG A00;

    public SM(SG sg) {
        this.A00 = sg;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ABt(String str) {
        this.A00.A0I = false;
        this.A00.A0C.setProgress(100);
        LL.A0N(this.A00.A0C, 8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ABv(String str) throws SecurityException {
        this.A00.A0I = true;
        LL.A0N(this.A00.A0C, 0);
        this.A00.A0B.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ACD(int i) {
        if (this.A00.A0I) {
            C0626Mn c0626Mn = this.A00.A0C;
            String[] strArr = A01;
            if (strArr[3].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[3] = "lMw90bHodMLjKU6qsq03ZDigEQG";
            strArr2[6] = "W3A1xCHgBxfgFje8Ug40eYh6nHu";
            c0626Mn.setProgress(i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    public final void ACI(String str) {
        this.A00.A0B.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0633Mu
    @RequiresApi(api = 26)
    public final void ACK() {
        this.A00.A0E.A09().AAR(14);
    }
}
