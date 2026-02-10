package com.facebook.ads.redexgen.X;

import android.webkit.WebView;
import com.facebook.ads.AdError;

/* renamed from: com.facebook.ads.redexgen.X.Zg, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0949Zg implements C6E {
    public final C1X A00;
    public final InterfaceC01211l A01;
    public final C6M A02;
    public final C0896Xc A03;
    public final boolean A04;

    public C0949Zg(C0896Xc c0896Xc, InterfaceC01211l interfaceC01211l, C6M c6m, C1X c1x, boolean z) {
        this.A03 = c0896Xc;
        this.A01 = interfaceC01211l;
        this.A02 = c6m;
        this.A00 = c1x;
        this.A04 = z;
    }

    private final void A00() {
        WebView webView = new WebView(this.A03);
        webView.getSettings().setCacheMode(1);
        webView.setWebViewClient(new C01221m(this.A00, this.A01, this.A04));
        webView.loadUrl(this.A00.A0E());
    }

    private void A01(boolean z) {
        if (this.A00.A09() == C1Y.A05) {
            A00();
            return;
        }
        String strA0E = this.A00.A0E();
        if (z) {
            C6M c6m = this.A02;
            String markupUrlResult = this.A00.A0E();
            strA0E = c6m.A0R(markupUrlResult);
        }
        this.A00.A0H(strA0E);
        this.A01.AC0();
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAT() {
        if (this.A04) {
            this.A01.ABz(AdError.CACHE_ERROR);
        } else {
            A01(false);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAb() {
        A01(true);
    }
}
