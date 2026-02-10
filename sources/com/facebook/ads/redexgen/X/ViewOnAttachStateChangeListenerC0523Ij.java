package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ij, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnAttachStateChangeListenerC0523Ij implements View.OnAttachStateChangeListener {
    public final /* synthetic */ EnumC0521Ih A00;
    public final /* synthetic */ C0522Ii A01;

    public ViewOnAttachStateChangeListenerC0523Ij(C0522Ii c0522Ii, EnumC0521Ih enumC0521Ih) {
        this.A01 = c0522Ii;
        this.A00 = enumC0521Ih;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.A01.A04(this.A00, null);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
