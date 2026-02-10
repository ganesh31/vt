package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;

@Nullsafe(Nullsafe.Mode.LOCAL)
/* renamed from: com.facebook.ads.redexgen.X.ar, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1012ar {
    public final C1023b2 A00;
    public final C1021b0 A01;

    public C1012ar(AbstractC1028b7 abstractC1028b7, C1021b0 c1021b0, C1023b2 c1023b2) {
        this.A00 = c1023b2;
        this.A01 = c1021b0;
        abstractC1028b7.A02(new C0457Fr(c1021b0));
    }

    public static C1012ar A00(AbstractC1028b7 abstractC1028b7, InterfaceC1032bB interfaceC1032bB, InterfaceC0458Fs interfaceC0458Fs) {
        C1023b2 c1023b2 = new C1023b2();
        C1021b0 viewpointScanner = new C1021b0(interfaceC1032bB, new C0464Fy(), interfaceC0458Fs, c1023b2, new Handler(Looper.getMainLooper()));
        return new C1012ar(abstractC1028b7, viewpointScanner, c1023b2);
    }

    public final void A01(View view) {
        this.A00.A01(view);
    }

    public final void A02(View view, C1030b9 c1030b9) {
        this.A00.A02(view, c1030b9);
    }

    public final void A03(@Nullable InterfaceC1027b6 interfaceC1027b6) {
        this.A01.A09(interfaceC1027b6);
    }

    public final void A04(@Nullable InterfaceC1025b4 interfaceC1025b4) {
        this.A01.A0A(interfaceC1025b4);
    }
}
