package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* renamed from: com.facebook.ads.redexgen.X.Dw, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0412Dw extends Y5 {
    public P9 A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(NativeAdLayout nativeAdLayout, C0896Xc c0896Xc, NativeAd nativeAd, J0 j0) {
        NU nu = new NU(c0896Xc);
        MediaView mediaView = new MediaView(c0896Xc);
        AdOptionsView adOptionsView = new AdOptionsView(c0896Xc, nativeAd, nativeAdLayout);
        j0.A09(adOptionsView, 28);
        this.A00 = new RG(c0896Xc, nativeAd, j0, C0808Tp.A0L(nativeAd.getInternalNativeAd()).A17(), nu, mediaView, adOptionsView);
        LL.A0M(nativeAdLayout, j0.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, nu, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
