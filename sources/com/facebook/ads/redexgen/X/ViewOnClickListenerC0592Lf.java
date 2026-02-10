package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Lf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0592Lf implements View.OnClickListener {
    public final /* synthetic */ C1V A00;
    public final /* synthetic */ C0522Ii A01;
    public final /* synthetic */ C0593Lg A02;
    public final /* synthetic */ InterfaceC0596Lj A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC0592Lf(C0593Lg c0593Lg, C0522Ii c0522Ii, InterfaceC0596Lj interfaceC0596Lj, String str, C1V c1v) {
        this.A02 = c0593Lg;
        this.A01 = c0522Ii;
        this.A03 = interfaceC0596Lj;
        this.A04 = str;
        this.A00 = c1v;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A04(EnumC0521Ih.A0A, null);
            if (this.A02.A02.A0O(this.A02.A03.A01(), true)) {
                this.A03.A8y(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                KS.A0E(new KS(), this.A02.A03, KT.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
