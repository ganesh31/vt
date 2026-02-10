package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.RewardData;

/* loaded from: assets/audience_network.dex */
public final class NS extends FrameLayout {
    public static String[] A07 = {"Lu0oG19N", "JNY", "Ev6F9eDhg42RHlCeRuJfEtiFO07AluFn", "qSbaO4FE34QcNqD1YWxCxyT8wr5s9kWw", "hZddA1hSD7Y", "v9TnLSaOxYneacolptRVdRHaZQ0ab06L", "iyW9tyIIQvF7WQz3LOxNHXxa074IcWbN", "vzh"};

    @Nullable
    public AbstractC0595Li A00;
    public final AbstractC0961Zs A01;
    public final C0896Xc A02;
    public final InterfaceC0596Lj A03;
    public final NR A04;

    @Nullable
    public final RA A05;
    public final View[] A06;

    public NS(C0651Nm c0651Nm, AbstractC0961Zs abstractC0961Zs, @Nullable RA ra, JW jw, ND nd, InterfaceC0596Lj interfaceC0596Lj, NR nr) {
        this(c0651Nm, abstractC0961Zs, ra, interfaceC0596Lj, nr, jw, nd);
    }

    public NS(C0651Nm c0651Nm, AbstractC0961Zs abstractC0961Zs, @Nullable RA ra, InterfaceC0596Lj interfaceC0596Lj, NR nr, View... viewArr) {
        this(c0651Nm.A05(), c0651Nm.A08(), abstractC0961Zs, ra, interfaceC0596Lj, nr, viewArr);
    }

    public NS(C0896Xc c0896Xc, @Nullable AbstractC0595Li abstractC0595Li, AbstractC0961Zs abstractC0961Zs, @Nullable RA ra, InterfaceC0596Lj interfaceC0596Lj, NR nr, View... viewArr) {
        super(c0896Xc);
        this.A02 = c0896Xc;
        this.A00 = abstractC0595Li;
        this.A01 = abstractC0961Zs;
        this.A06 = viewArr;
        this.A03 = interfaceC0596Lj;
        this.A05 = ra;
        this.A04 = nr;
        A03();
    }

    private void A03() {
        String title;
        RewardData rewardDataA0F = this.A01.A0F();
        if (rewardDataA0F == null) {
            title = this.A01.A0j().A05();
        } else {
            title = this.A01.A0j().A06(rewardDataA0F.getCurrency(), rewardDataA0F.getQuantity());
        }
        C0606Lt c0606Lt = new C0606Lt(this.A02, -1, -16777216, title, null, this.A01.A0j().A04(), this.A01.A0j().A03(), LU.A01(LT.REWARD_ICON));
        c0606Lt.A02.setOnClickListener(new NP(this));
        c0606Lt.A01.setOnClickListener(new NQ(this));
        addView(c0606Lt, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        RA ra = this.A05;
        if (ra != null) {
            ra.A0a(PF.A07);
        }
        this.A04.AA9();
        if (!this.A01.A0h().A0O()) {
            this.A01.A0p(this.A03);
        }
    }

    public final void A07(ViewGroup viewGroup) {
        RA ra = this.A05;
        if (ra != null && !ra.A0j()) {
            this.A05.A0f(false, false, 11);
            LL.A0N(this.A05, 4);
        }
        AbstractC0595Li abstractC0595Li = this.A00;
        String[] strArr = A07;
        if (strArr[7].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A07[0] = "vGH3jzSu";
        if (abstractC0595Li != null) {
            LL.A0H(abstractC0595Li);
        }
        for (View view : this.A06) {
            view.clearAnimation();
            LL.A0N(view, 4);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        viewGroup.addView(this, layoutParams);
        this.A04.ABd();
    }
}
