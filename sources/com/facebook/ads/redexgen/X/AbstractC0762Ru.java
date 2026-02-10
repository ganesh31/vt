package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Ru, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0762Ru extends FrameLayout implements InterfaceC0597Lk {
    public static final RelativeLayout.LayoutParams A0D = new RelativeLayout.LayoutParams(-1, -1);
    public boolean A00;
    public final AbstractC0961Zs A01;
    public final C6M A02;
    public final C0896Xc A03;
    public final InterfaceC0514Ia A04;
    public final C0522Ii A05;
    public final LD A06;
    public final AbstractC0595Li A07;
    public final InterfaceC0596Lj A08;
    public final MC A09;
    public final QA A0A;
    public final L8 A0B;

    @DoNotStrip
    public final Q9 A0C;

    public abstract void A0Q();

    public abstract void A0S(C5F c5f);

    public abstract boolean A0T();

    public AbstractC0762Ru(C0896Xc c0896Xc, MC mc, InterfaceC0514Ia interfaceC0514Ia, AbstractC0961Zs abstractC0961Zs, C6M c6m, InterfaceC0596Lj interfaceC0596Lj) {
        super(c0896Xc);
        this.A0C = new C0766Ry(this);
        this.A06 = new LD();
        this.A00 = false;
        this.A03 = c0896Xc;
        this.A09 = mc;
        this.A04 = interfaceC0514Ia;
        this.A01 = abstractC0961Zs;
        this.A02 = c6m;
        this.A08 = interfaceC0596Lj;
        this.A05 = new C0522Ii(this.A01.A0m(), this.A04);
        this.A0A = new QA(this, 1, new WeakReference(this.A0C), this.A03);
        this.A0A.A0W(this.A01.A0A());
        this.A0A.A0X(this.A01.A0B());
        this.A07 = A0N();
        this.A0B = new L8(this);
        this.A0B.A05(L7.A03);
    }

    private AbstractC0595Li A0N() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A03, this.A08, this.A05, 1, this.A01.A0b());
        fullScreenAdToolbar.setFullscreen(true);
        int iA03 = this.A01.A0h().A0D().A03();
        fullScreenAdToolbar.setPageDetails(this.A01.A0k(), this.A01.A0m(), iA03, this.A01.A0l());
        fullScreenAdToolbar.A04(this.A01.A0g().A01(), ViewOnClickListenerC0768Sa.A08(this.A01));
        if (iA03 < 0 && this.A01.A0h().A0M()) {
            fullScreenAdToolbar.setToolbarActionMode(4);
        }
        fullScreenAdToolbar.setToolbarListener(new C0763Rv(this));
        return fullScreenAdToolbar;
    }

    private void A0O() {
        if (this.A01.A0h().A0P()) {
            C0669Oe c0669OeA0B = new C0667Oc(this.A03, this.A01.A0h().A0E(), this.A01.A0k()).A08(this.A01.A0g().A01()).A0B();
            C0524Ik.A04(c0669OeA0B, this.A05, EnumC0521Ih.A0U);
            addView(c0669OeA0B, A0D);
            c0669OeA0B.A04(new C0764Rw(this));
            return;
        }
        A0Q();
    }

    public final void A0P() {
        if (!this.A00) {
            this.A0A.A0U();
            this.A00 = true;
        }
    }

    public final void A0R(int i, K1 k1) {
        new C0567Ke(i, new C0765Rx(this, i, k1)).A08();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void A92(Intent intent, @Nullable Bundle bundle, C5F c5f) {
        this.A08.A3J(this, A0D);
        A0S(c5f);
        A0O();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void AEZ(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public String getCurrentClientToken() {
        return this.A01.A0m();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onDestroy() {
        this.A0B.A03();
        if (!TextUtils.isEmpty(this.A01.A0m())) {
            this.A04.A99(this.A01.A0m(), new NA().A03(this.A0A).A02(this.A06).A05());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A06.A06(this.A03, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC0596Lj interfaceC0596Lj) {
    }

    public void setUpFullscreenMode(boolean z) {
        L7 l7;
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (z) {
            l7 = L7.A04;
        } else {
            l7 = L7.A03;
        }
        this.A0B.A05(l7);
    }
}
