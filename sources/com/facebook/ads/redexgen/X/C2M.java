package com.facebook.ads.redexgen.X;

import android.os.Build;
import androidx.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.2M, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C2M extends E9 {
    public C2M(C0896Xc c0896Xc) {
        super(c0896Xc);
        setCarouselLayoutManager(c0896Xc);
    }

    @Nullable
    public C0744Rc getFullscreenCarouselRecyclerViewAdapter() {
        if (getAdapter() instanceof C0744Rc) {
            return (C0744Rc) getAdapter();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.E9
    public C0924Ye getLayoutManager() {
        return (C0924Ye) super.getLayoutManager();
    }

    public AbstractC01904e getOnScrollListener() {
        return new TG(this);
    }

    private void setCarouselLayoutManager(C0896Xc c0896Xc) {
        C0924Ye c0924Ye = new C0924Ye(c0896Xc, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            c0924Ye.A1V(true);
        }
        super.setLayoutManager(c0924Ye);
    }

    @Override // com.facebook.ads.redexgen.X.E9
    public void setLayoutManager(C4Z c4z) {
    }
}
