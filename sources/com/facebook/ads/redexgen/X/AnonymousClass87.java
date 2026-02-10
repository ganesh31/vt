package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.87, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass87 extends AbstractC0762Ru {

    @Nullable
    public AbstractC0647Ni A00;
    public final ImageView A01;
    public final C5D A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final AtomicBoolean A05;

    public AnonymousClass87(C0896Xc c0896Xc, MC mc, InterfaceC0514Ia interfaceC0514Ia, AbstractC0961Zs abstractC0961Zs, C6M c6m, InterfaceC0596Lj interfaceC0596Lj) {
        super(c0896Xc, mc, interfaceC0514Ia, abstractC0961Zs, c6m, interfaceC0596Lj);
        this.A02 = new C0757Rp(this);
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
        this.A05 = new AtomicBoolean(false);
        this.A01 = new ImageView(getContext());
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setAdjustViewBounds(true);
        new AsyncTaskC0773Sf(this.A01, super.A03).A05(super.A01.A0h().A0D().A00(), super.A01.A0h().A0D().A01()).A06(new C0756Ro(this)).A07(super.A01.A0h().A0D().A07());
    }

    private AbstractC0647Ni A01(int i) {
        if (this.A01.getParent() != null) {
            LL.A0J(this.A01);
        }
        return C0648Nj.A00(new C0650Nl(super.A03, super.A04, this.A08, super.A01, this.A01, this.A0A, this.A06).A0E(this.A07.getToolbarHeight()).A0H(this.A07).A0D(i).A0J(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A04.get() && this.A03.get()) {
            A0P();
        }
    }

    private void A06(int i) {
        LL.A0J(this.A00);
        this.A00 = A01(i);
        C1L colors = this.A00.getColors();
        AbstractC0647Ni abstractC0647Ni = this.A00;
        LL.A0M(this, colors.A07(abstractC0647Ni != null && (abstractC0647Ni.A0d() || (this.A00 instanceof SR))));
        this.A07.setFullscreen(this.A00.A0d());
        this.A07.A04(colors, ViewOnClickListenerC0768Sa.A08(super.A01));
        addView(this.A00, 0, AbstractC0762Ru.A0D);
        AbstractC0647Ni abstractC0647Ni2 = this.A00;
        setUpFullscreenMode(abstractC0647Ni2 != null && abstractC0647Ni2.A0d());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0762Ru
    public final void A0Q() {
        LL.A0L(this.A00);
        LL.A0L(this.A07);
        this.A03.set(true);
        A05();
        int iA03 = super.A01.A0h().A0D().A03();
        if (iA03 > 0) {
            AbstractC0647Ni abstractC0647Ni = this.A00;
            if (abstractC0647Ni != null) {
                abstractC0647Ni.A0b();
            }
            A0R(iA03, new C0755Rn(this));
            return;
        }
        this.A05.set(true);
        AbstractC0595Li abstractC0595Li = this.A07;
        int unskippableSeconds = getCloseButtonStyle();
        abstractC0595Li.setToolbarActionMode(unskippableSeconds);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0762Ru
    public final void A0S(C5F c5f) {
        c5f.A0K(this.A02);
        int orientation = c5f.A0H().getResources().getConfiguration().orientation;
        A06(orientation);
        addView(this.A07, new FrameLayout.LayoutParams(-1, this.A07.getToolbarHeight()));
        LL.A0H(this.A00);
        LL.A0H(this.A07);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0762Ru
    public final boolean A0T() {
        AbstractC0647Ni abstractC0647Ni = this.A00;
        return abstractC0647Ni != null && abstractC0647Ni.A0e(false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ABw(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ACM(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCloseButtonStyle() {
        AbstractC0647Ni abstractC0647Ni = this.A00;
        if (abstractC0647Ni != null) {
            return abstractC0647Ni.getCloseButtonStyle();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0762Ru, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A01.A0h().A0N()) {
            A06(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0762Ru, com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void onDestroy() {
        if (IK.A1Q(super.A03)) {
            super.A03.A0A().AFe(this.A01);
        }
        AbstractC0647Ni abstractC0647Ni = this.A00;
        if (abstractC0647Ni != null) {
            abstractC0647Ni.A0X();
        }
        super.onDestroy();
    }
}
