package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.view.ToolbarActionView$ToolbarActionMode;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.93, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass93 extends SR implements M1 {
    public static byte[] A0F;
    public static String[] A0G = {"QUFYIN7o4MSHfMbcaqgxGqdg8oING", "Qixa92rp7KQSHPhBId3L5m9SXc6gxNRP", "TUKhftCqFUFv9xNbjbPA3CLhBIkdW", "aNiMBj1VMT3xct4Co4hWzqTsg", "QYSCqyZ4CS", "VjIbmM2G6pRRrYhuKIf6SOzC6eQUF7eo", "KFJXOgKoK7JNlCBWMf", "dachHr6cLZKwbIDqTeRsc0FgbmZCJ"};

    @Nullable
    public View A00;
    public View A01;
    public C0896Xc A02;

    @Nullable
    public C0567Ke A03;

    @Nullable
    public AbstractC0595Li A04;
    public P3 A05;

    @Nullable
    public JP A06;
    public boolean A07;
    public boolean A08;
    public final InterfaceC0596Lj A09;
    public final NR A0A;
    public final NS A0B;
    public final RA A0C;
    public final JW A0D;
    public final AtomicBoolean A0E;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A0F = new byte[]{Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ8, -30, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ32, -30, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_REMOVE, -30, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READ8, -57, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.FILENAME, -32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MEMORY_USAGE, -32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITEF, -32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READF, -75, -57, Ev3Constants.Opcode.COM_GET, -71, Ev3Constants.Opcode.ARRAY_WRITE, -72, Ev3Constants.Opcode.COM_GET, -73, -75, Ev3Constants.Opcode.FILENAME, -72, Ev3Constants.Opcode.COM_GET, -57, -68, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_WRITE};
    }

    static {
        A08();
    }

    public AnonymousClass93(C0651Nm c0651Nm) {
        super(c0651Nm, false);
        this.A0E = new AtomicBoolean(false);
        this.A08 = false;
        this.A07 = false;
        this.A02 = c0651Nm.A05();
        this.A04 = c0651Nm.A08();
        this.A01 = new View(this.A02);
        LL.A0K(this.A01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        addView(this.A01, layoutParams);
        A05();
        this.A09 = c0651Nm.A09();
        C0643Ne.A00(c0651Nm.A05(), this, getAdInfo().A0D().A07());
        this.A0C = A01(c0651Nm);
        getAdDetailsView().bringToFront();
        this.A0D = A02(c0651Nm);
        A0g();
        this.A05 = new P3(this.A02, c0651Nm.A06(), getAdDataBundle());
        this.A0A = new SP(this);
        this.A0B = new NS(c0651Nm, getAdDataBundle(), this.A0C, this.A0D, getAdDetailsView(), this.A09, this.A0A);
        if (IK.A14(getAdContextWrapper())) {
            this.A0C.getVideoImplView().setOnClickListener(new ViewOnClickListenerC0653No(this));
        }
    }

    private RA A01(C0651Nm c0651Nm) {
        RA ra = (RA) c0651Nm.A02();
        int iA0f = A0f(c0651Nm.A08());
        ImageView imageView = (ImageView) c0651Nm.A03();
        int i = SR.A0D;
        int i2 = SR.A0D;
        int toolbarHeight = SR.A0D;
        imageView.setPadding(i, i2, toolbarHeight, SR.A0D);
        int toolbarHeight2 = SR.A0E;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(toolbarHeight2, SR.A0E);
        int toolbarHeight3 = SR.A0C;
        layoutParams.setMargins(0, iA0f, toolbarHeight3, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        addView(ra, layoutParams2);
        ra.addView(imageView, layoutParams);
        return ra;
    }

    private JW A02(C0651Nm c0651Nm) {
        JW jwA0A = c0651Nm.A0A();
        jwA0A.A06(-1, SR.A09);
        jwA0A.setPadding(SR.A0H, SR.A0H, SR.A0H, SR.A0H);
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, SR.A0G);
        progressBarLayoutParams.addRule(12);
        addView(jwA0A, progressBarLayoutParams);
        return jwA0A;
    }

    private void A04() {
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A0E();
            this.A0C.A0d(getAnimationPlugin());
        }
    }

    private void A05() {
        AbstractC0595Li abstractC0595Li = this.A04;
        if (abstractC0595Li == null) {
            return;
        }
        this.A06 = new JP(abstractC0595Li, 400, -abstractC0595Li.getToolbarHeight(), 0);
    }

    private void A06() {
        new C0522Ii(getAdDataBundle().A0m(), getAdEventManager()).A04(EnumC0521Ih.A0r, null);
        if (!getAdInfo().A0O()) {
            return;
        }
        this.A0E.set(true);
        LL.A0T(this);
        LL.A0H(this.A0C);
        LL.A0Z(this.A0C, this.A0D, this.A0B, this.A00);
        LL.A0L(this.A04);
        P3 p3 = this.A05;
        ViewOnClickListenerC0768Sa ctaButton = getCtaButton();
        String[] strArr = A0G;
        if (strArr[2].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        A0G[3] = "FxfG3zWETYKhpCEsP1aqGpvXk";
        Pair<P2, View> pairA03 = p3.A03(ctaButton);
        this.A00 = (View) pairA03.second;
        int i = C0654Np.A00[((P2) pairA03.first).ordinal()];
        if (i == 1) {
            getAdDetailsView().setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(0, A0f(this.A04), 0, 0);
            layoutParams.addRule(2, getAdDetailsView().getId());
            addView(this.A00, layoutParams);
        } else if (i == 2) {
            LL.A0Z(getAdDetailsView());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.setMargins(SR.A0F, SR.A0F, SR.A0F, SR.A0F);
            addView(this.A00, layoutParams2);
        }
        if (getAdInfo().A0G().A00() >= 0) {
            this.A07 = true;
            AbstractC0595Li abstractC0595Li = this.A04;
            if (abstractC0595Li != null) {
                abstractC0595Li.setToolbarActionMode(2);
                this.A04.setProgressImmediate(0.0f);
            }
            this.A03 = new C0567Ke((int) getAdInfo().A0G().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new SO(this));
            this.A03.A08();
        }
    }

    private void A07() {
        JP jp = this.A06;
        if (jp != null) {
            jp.A3N(true, false);
        }
        if (getAdDetailsAnimation() != null) {
            getAdDetailsAnimation().A3N(true, false);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
    public final void A0B(AnonymousClass72 anonymousClass72) {
        super.A0B(anonymousClass72);
        A06();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
    public final void A0C(C02546y c02546y) {
        super.A0C(c02546y);
        int videoLengthMs = c02546y.A00();
        int duration = this.A0C.getDuration() - videoLengthMs;
        if (getAnimationPlugin() != null) {
            int videoLengthMs2 = A0G[1].charAt(18);
            if (videoLengthMs2 != 51) {
                throw new RuntimeException();
            }
            A0G[5] = "xiBnzSw2W6K3rvYkwdUGMYXv5m3ZqRWR";
            if (duration < 3000 && getAnimationPlugin().A0J()) {
                getAnimationPlugin().A0F();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
    public final void A0X() {
        super.A0X();
        A04();
        this.A04 = null;
    }

    @Override // com.facebook.ads.redexgen.X.SR, com.facebook.ads.redexgen.X.AbstractC0647Ni
    public final void A0c(C1C c1c, String str, double d, @Nullable Bundle bundle) {
        super.A0c(c1c, str, d, bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.getBoolean(A03(0, 31, 118), false)) {
            A07();
        }
        if (bundle.getBoolean(A03(55, 18, 103), false)) {
            A06();
        }
        if (bundle.getBoolean(A03(31, 24, 116), false)) {
            NS ns = this.A0B;
            if (A0G[1].charAt(18) != '3') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[2] = "jjtMTZWEM7Dg1szUnnnmuTjwvMhej";
            strArr[0] = "cexdZia4vusGbXInA5fVVHDcQrSB4";
            ns.A07(this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
    public final boolean A0d() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A0e(boolean r6) {
        /*
            r5 = this;
            r4 = 1
            if (r6 == 0) goto L33
            boolean r0 = r5.A08
            if (r0 != 0) goto L33
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.A0E
            boolean r3 = r0.get()
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.AnonymousClass93.A0G
            r0 = 7
            r1 = r2[r0]
            r0 = 4
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L65
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.AnonymousClass93.A0G
            java.lang.String r1 = "IfEmWBIDBUNw5tL7YhS4lNzldGhzw"
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "8CoNQoXVMdzgwU1krh95bRLsSKKH4"
            r0 = 0
            r2[r0] = r1
            if (r3 != 0) goto L33
            com.facebook.ads.redexgen.X.NS r0 = r5.A0B
            r0.A07(r5)
            return r4
        L33:
            com.facebook.ads.redexgen.X.1C r0 = r5.getAdInfo()
            boolean r3 = r0.A0O()
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.AnonymousClass93.A0G
            r0 = 5
            r1 = r1[r0]
            r0 = 17
            char r1 = r1.charAt(r0)
            r0 = 107(0x6b, float:1.5E-43)
            if (r1 == r0) goto L65
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.AnonymousClass93.A0G
            java.lang.String r1 = "YRUjLZqfjvY5EOxU383ujQcW8j7gUgor"
            r0 = 1
            r2[r0] = r1
            if (r3 == 0) goto L63
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.A0E
            boolean r0 = r0.get()
            if (r0 != 0) goto L63
            com.facebook.ads.redexgen.X.RA r1 = r5.A0C
            com.facebook.ads.redexgen.X.PF r0 = com.facebook.ads.redexgen.X.PF.A08
            r1.A0a(r0)
            return r4
        L63:
            r0 = 0
            return r0
        L65:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.AnonymousClass93.A0e(boolean):boolean");
    }

    @Override // com.facebook.ads.redexgen.X.SR
    public final void A0g() {
        super.A0g();
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A93(this.A0C);
        }
    }

    public final boolean A0h() {
        return getAdInfo().A0O();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0647Ni
    @ToolbarActionView$ToolbarActionMode
    public int getCloseButtonStyle() {
        if (this.A07) {
            return 2;
        }
        if (A0h() && !this.A0E.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.X.SR, com.facebook.ads.redexgen.X.AbstractC0647Ni, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
