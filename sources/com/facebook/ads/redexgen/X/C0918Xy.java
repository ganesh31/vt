package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.Xy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0918Xy implements C5Y {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ C02115a A01;
    public final /* synthetic */ C0808Tp A02;

    public C0918Xy(C02115a c02115a, ImageView imageView, C0808Tp c0808Tp) {
        this.A01 = c02115a;
        this.A00 = imageView;
        this.A02 = c0808Tp;
    }

    @Override // com.facebook.ads.redexgen.X.C5Y
    public final void ABB(@Nullable Drawable drawable) {
        C0808Tp.A0e(drawable, this.A00);
        this.A02.A1J(drawable);
    }
}
