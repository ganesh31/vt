package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.View;

/* loaded from: assets/audience_network.dex */
public class XM implements InterfaceC0555Jr {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0555Jr
    public final void AEI(Throwable th, Object obj) {
        if (obj instanceof C7L) {
            C0896Xc adContext = ((C7L) obj).A5d();
            if (adContext != null) {
                adContext.A0I(th);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof C0896Xc)) {
            return;
        }
        ((C0896Xc) context).A0I(th);
    }
}
