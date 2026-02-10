package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: assets/audience_network.dex */
public final class U1 extends C5K implements DefaultMediaViewVideoRendererApi {
    public static byte[] A0F;
    public static String[] A0G = {"mcYgxpLQMmIwsDd5yEmcOVEUvqtoI", "GHoJM0N9xHnxy27wJlEicj6316JJBG", "sAgmez8xlBVRjdgohc9cPNZKpCHjl", "UXd4O0RMEZeMz8rPKuZc9Jx8", "lkMSGOb1N9f2znZPpxO7v43dGPgWn", "ZJq7h5cFUWj9FCmvTSQNl6xA6rnC8", "yifDfgH7QVrqMR4w0vNHSMY9h4Ewh", "QZpfE8IVFABXRQwraZ"};
    public static final String A0H;
    public MediaViewVideoRenderer A00;
    public C0896Xc A01;

    @Nullable
    public InterfaceC0531Ir A02;

    @Nullable
    public AB A04;
    public C02406g A05;
    public C6Y A06;

    @DoNotStrip
    public Q9 A07;
    public QA A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final PG A0C = new U7(this);
    public final AtomicBoolean A0D = new AtomicBoolean(false);
    public final AtomicBoolean A0E = new AtomicBoolean(false);
    public J3 A03 = J3.A03;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ WorkQueueKt.MASK);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0F = new byte[]{7, 32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MOVEF_8, 43, 32, Ev3Constants.Opcode.XOR32, 43, Ev3Constants.Opcode.MOVEF_8, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.XOR8, 39, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.SYSTEM, 14, Ev3Constants.Opcode.AND32, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, 21, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_8, 21, Ev3Constants.Opcode.XOR32, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, 39, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_EQ16, 16, 43, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.XOR16, 32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT16, 35, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_LT16, 8, 32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND8, 19, Ev3Constants.Opcode.RL8, 32, Ev3Constants.Opcode.MOVE8_32, 19, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_GTF};
    }

    static {
        A0E();
        A0H = U1.class.getSimpleName();
    }

    private InterfaceC0533It A01(MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        return new U6(this, mediaViewVideoRendererApi);
    }

    private InterfaceC0533It A02(MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        InterfaceC0533It mediaViewVideoRendererChild = new U5(this, mediaViewVideoRendererApi);
        return mediaViewVideoRendererChild;
    }

    private Q9 A04() {
        return new U3(this);
    }

    private QA A05() {
        return new QA(this.A00, 50, true, new WeakReference(this.A07), this.A01);
    }

    private void A09() {
        AB ab = this.A04;
        if (ab != null) {
            PH ph = (PH) ab.getVideoView();
            if (A0G[3].length() != 24) {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[2] = "uL1T6UePNJ7Kw1irCYcqiA1GlgiEZ";
            strArr[0] = "2BZHbySyGqLzqR4K5b7TQMpiAd64K";
            ph.setViewImplInflationListener(this.A0C);
        }
    }

    private void A0A() {
        AB ab = this.A04;
        if (ab != null) {
            ab.getVideoView().setOnTouchListener(new ViewOnTouchListenerC0530Iq(this));
        }
    }

    private void A0B() {
        AB ab = this.A04;
        if (ab != null) {
            PH ph = (PH) ab.getVideoView();
            String[] strArr = A0G;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A0G[7] = "MUEPyY1MJMWvhU3XHu";
            ph.setViewImplInflationListener(null);
        }
    }

    private void A0C() {
        if (this.A00.getVisibility() == 0 && this.A09) {
            MediaViewVideoRenderer mediaViewVideoRenderer = this.A00;
            String[] strArr = A0G;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[4] = "vtumVYeB8x7vkBeCNzRl37Vgwgf5m";
            strArr2[1] = "l5c2Nb35iHyego1JNAmcVzJY15xyfp";
            if (mediaViewVideoRenderer.hasWindowFocus()) {
                this.A08.A0U();
                return;
            }
        }
        AB ab = this.A04;
        if (ab != null && ab.getState() == Q7.A05) {
            this.A0B = true;
        }
        this.A08.A0V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D() {
        this.A03 = J3.A03;
        A0B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A0I(com.facebook.ads.redexgen.X.C0808Tp r6, @androidx.annotation.Nullable com.facebook.ads.redexgen.X.InterfaceC0531Ir r7) {
        /*
            r5 = this;
            r0 = 0
            r5.A0A = r0
            r5.A0B = r0
            r5.A02 = r7
            r5.A09()
            com.facebook.ads.redexgen.X.6g r3 = r5.A05
            if (r6 == 0) goto L3c
            com.facebook.ads.redexgen.X.Iy r4 = r6.getAdCoverImage()
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.U1.A0G
            r0 = 2
            r1 = r2[r0]
            r0 = 0
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L2a
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L2a:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.U1.A0G
            java.lang.String r1 = "zpp3cHPhluFOPvL30kkcY8af"
            r0 = 3
            r2[r0] = r1
            if (r4 == 0) goto L3c
            com.facebook.ads.redexgen.X.Iy r0 = r6.getAdCoverImage()
            java.lang.String r1 = r0.getUrl()
            goto L3d
        L3c:
            r1 = 0
        L3d:
            com.facebook.ads.redexgen.X.U4 r0 = new com.facebook.ads.redexgen.X.U4
            r0.<init>(r5)
            r3.setImage(r1, r0)
            com.facebook.ads.redexgen.X.J3 r0 = r6.A18()
            r5.A03 = r0
            com.facebook.ads.redexgen.X.6Y r1 = r5.A06
            java.lang.String r0 = r6.A1E()
            r1.setPlayAccessibilityLabel(r0)
            com.facebook.ads.redexgen.X.6Y r1 = r5.A06
            java.lang.String r0 = r6.A1D()
            r1.setPauseAccessibilityLabel(r0)
            com.facebook.ads.redexgen.X.QA r0 = r5.A08
            r0.A0U()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.U1.A0I(com.facebook.ads.redexgen.X.Tp, com.facebook.ads.redexgen.X.Ir):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0J(PK pk) {
        AB ab = this.A04;
        if (ab != null) {
            ab.A0b(pk, 24);
        } else {
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.e(A0H, A06(30, 42, 60));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0K() {
        AB ab = this.A04;
        if (ab == null || ab.getState() == Q7.A06) {
            return false;
        }
        return this.A03 == J3.A05 || this.A03 == J3.A03;
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void initialize(Context context, MediaViewVideoRenderer mediaViewVideoRenderer, MediaViewVideoRendererApi mediaViewVideoRendererApi, int i) {
        InterfaceC0533It interfaceC0533ItA02;
        ((C5K) mediaViewVideoRendererApi.getAdComponentViewApi()).A00(this);
        if (i == 0) {
            interfaceC0533ItA02 = A02(mediaViewVideoRendererApi);
        } else if (i == 1) {
            interfaceC0533ItA02 = A01(mediaViewVideoRendererApi);
        } else {
            throw new IllegalArgumentException(A06(0, 30, 49));
        }
        ((C5R) mediaViewVideoRendererApi).A06(interfaceC0533ItA02);
        this.A01 = C5M.A02(context);
        this.A00 = mediaViewVideoRenderer;
        this.A05 = new C02406g(this.A01);
        this.A07 = A04();
        this.A08 = A05();
        float density = Kk.A02;
        int bigPadding = (int) (2.0f * density);
        int smallPadding = (int) (25.0f * density);
        this.A06 = new C6Y(this.A01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(12);
        this.A06.setPadding(bigPadding, smallPadding, smallPadding, bigPadding);
        this.A06.setLayoutParams(layoutParams);
        int bigPadding2 = 0;
        while (true) {
            int childCount = this.A00.getChildCount();
            if (A0G[3].length() == 24) {
                String[] strArr = A0G;
                strArr[2] = "oEzbzrDqpY4LpZuK9aeaZZijHYv0V";
                strArr[0] = "65U2aK7TrzSKlLOXQMMYyslcv3rZK";
                if (bigPadding2 >= childCount) {
                    break;
                }
                View childAt = this.A00.getChildAt(0);
                if (childAt instanceof AB) {
                    this.A04 = (AB) childAt;
                    break;
                }
                bigPadding2++;
            } else {
                throw new RuntimeException();
            }
        }
        AB ab = this.A04;
        if (ab == null) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.e(A0H, A06(72, 36, 58));
            }
        } else {
            ab.A0c(this.A05);
            this.A04.A0c(this.A06);
        }
        this.A08.A0W(0);
        this.A08.A0X(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        interfaceC0533ItA02.AEx();
        String[] strArr2 = A0G;
        if (strArr2[4].length() != strArr2[1].length()) {
            String[] strArr3 = A0G;
            strArr3[4] = "NjD77g9sbns6FUonJskLzorZMVzfs";
            strArr3[1] = "sF6jyMJNRDvSJleY8k7g51skJQqlgl";
        } else {
            String[] strArr4 = A0G;
            strArr4[2] = "irNdkufru0tgAA9z3l7YlJhRv0dZK";
            strArr4[0] = "zN5wNlZvELtjdUjcESL7VUEU7ru13";
        }
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09 = true;
        A0C();
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A09 = false;
        A0C();
    }

    @Override // com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi
    public final void onPrepared() {
        this.A00.setOnTouchListener(new ViewOnTouchListenerC0529Ip(this));
        A0A();
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        A0C();
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentView
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        A0C();
    }
}
