package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* loaded from: assets/audience_network.dex */
public final class NL extends RelativeLayout {
    public static String[] A06 = {"GfXFZtEZk1NZfob7Kzf1xTq0EESlD7si", "ewzI1iE8tF5Z2B86REyPWWZDw7DKLBH9", "kOyZSgqEibXIKTIW7tLvn8rBuxcmsyDd", "XpDxTY", "v6DhXkGtrQWw75h", "XA27k4WXBENWs2k6KViFhCSGxV0pMN8g", "cLUj8uWE8C4NOcjwK2waVMiWyPuWQVsm", ""};
    public final int A00;
    public final LinearLayout A01;
    public final C0959Zq A02;
    public final C0896Xc A03;
    public final InterfaceC0514Ia A04;
    public final InterfaceC0596Lj A05;

    public NL(C0896Xc c0896Xc, C0959Zq c0959Zq, InterfaceC0514Ia interfaceC0514Ia, InterfaceC0596Lj interfaceC0596Lj, int i, int i2) {
        super(c0896Xc);
        this.A03 = c0896Xc;
        this.A02 = c0959Zq;
        this.A04 = interfaceC0514Ia;
        this.A05 = interfaceC0596Lj;
        this.A00 = i;
        C0643Ne.A00(this.A03, this, this.A02.A0e(0).A0h().A0D().A07());
        this.A01 = new LinearLayout(c0896Xc);
        A00();
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        setLayoutOrientation(i2);
    }

    private void A00() {
        int i = 0;
        while (true) {
            C0959Zq c0959Zq = this.A02;
            if (A06[4].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A06;
            strArr[6] = "6kBjYVyQvbEVjVKJKeawSG2VEKMXDcJL";
            strArr[5] = "aQimcOJmMOk7TFcbK4Cqi1kaRliNN4Qj";
            int i2 = c0959Zq.A0c();
            if (i < i2) {
                C0772Se c0772Se = new C0772Se(this.A03, this.A02.A0e(i), this.A04, this.A05);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.weight = 1.0f;
                int i3 = C0772Se.A0B;
                int i4 = C0772Se.A0B;
                int i5 = C0772Se.A0B;
                int i6 = C0772Se.A0B;
                layoutParams.setMargins(i3, i4, i5, i6);
                c0772Se.setLayoutParams(layoutParams);
                this.A01.addView(c0772Se);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setLayoutOrientation(configuration.orientation);
    }

    private void setLayoutOrientation(int i) {
        if (i == 1) {
            this.A01.setOrientation(1);
            LinearLayout linearLayout = this.A01;
            int i2 = this.A00;
            linearLayout.setPadding(0, (int) (i2 * 1.5d), 0, i2);
            return;
        }
        this.A01.setOrientation(0);
        LinearLayout linearLayout2 = this.A01;
        int i3 = this.A00;
        linearLayout2.setPadding(0, i3, 0, (int) (i3 * 0.25d));
    }
}
