package com.facebook.ads.redexgen.X;

import android.content.DialogInterface;

/* loaded from: assets/audience_network.dex */
public class TM extends K1 {
    public static String[] A02 = {"r", "tRYI", "7UJuVMqBcP2QEoAe5I9ReZPElv0qEy55", "leQvAr8Bdm", "IrxDcEzjLLQBxw", "x58zC904VQqUCNnuzCjkyAfM", "58DZzAqOGTGaE", "1xO3"};
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ LY A01;

    public TM(LY ly, DialogInterface dialogInterface) {
        this.A01 = ly;
        this.A00 = dialogInterface;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        if (this.A01.A01.A02 != null) {
            this.A01.A01.A02.ADT(C0546Jh.A03(this.A01.A01.A00), new QU().A05(this.A01.A01.A04(this.A01.A00.getText().toString())).A08());
        }
        DialogInterface dialogInterface = this.A00;
        if (A02[6].length() != 13) {
            throw new RuntimeException();
        }
        A02[6] = "1hADnGgCLejuT";
        dialogInterface.cancel();
    }
}
