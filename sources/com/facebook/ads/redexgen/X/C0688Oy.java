package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"ViewConstructor"})
/* renamed from: com.facebook.ads.redexgen.X.Oy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0688Oy extends FrameLayout {
    public static byte[] A0C;
    public static String[] A0D = {"2LrpfYyae0azpeRldXrTpIs5j5WolZYJ", "aTWFoH17M5HvBaS06GyoTMgY8LK09kB1", "ZT9jJV1ne", "vwbwskwEgIVHj6V8wHV", "a8UIfMhCahgZVDol7QIaAFMNjSR7v8Rm", "pauq9xVSe1TSbn6Nh8iDWIypG", "tig0s2h3zWgeN1kA13N6tuAlrnUP1dby", "gu60Pcp0oAdbO9RcUpkXMIBgrMh0CW0V"};
    public static final float A0E;
    public static final RelativeLayout.LayoutParams A0F;
    public int A00;
    public long A01;
    public Map<String, String> A02;
    public final AbstractC0961Zs A03;
    public final C1X A04;
    public final C0896Xc A05;
    public final InterfaceC0514Ia A06;
    public final N3 A07;
    public final C0775Sh A08;
    public final InterfaceC0686Ow A09;
    public final AtomicBoolean A0A;
    public final AtomicBoolean A0B;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = bArrCopyOfRange[i4] ^ i3;
            if (A0D[5].length() != 25) {
                throw new RuntimeException();
            }
            A0D[4] = "2xsSJQdmJTzWNKbVkLPVv70adF3crTtp";
            bArrCopyOfRange[i4] = (byte) (i5 ^ 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0C = new byte[]{11, Ev3Constants.Opcode.INIT_BYTES, 29, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR8, 12, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, 5, 22, 23, 13, 10, 3, Ev3Constants.Opcode.CP_LT8, 1, 22, 22, 11, 22, Ev3Constants.Opcode.MOVE16_8, 8, 5, 29, 5, 6, 8, 1, Ev3Constants.Opcode.CP_LT8, 0, 11, 39, 16, 5, 39, 8, 13, 7, 15, Ev3Constants.Opcode.CP_LT8, 16, 22, 13, 3, 3, 1, 22, 1, 0, Ev3Constants.Opcode.CP_LT8, 19, 13, 16, 12, Ev3Constants.Opcode.CP_LT8, 20, 22, 1, Ev3Constants.Opcode.CP_GT16, 1, 18, 1, 10, 16, Ev3Constants.Opcode.CP_LT8, 7, 8, 13, 7, 15, 23, Ev3Constants.Opcode.CP_LT8, 7, 11, 17, 10, 16, Ev3Constants.Opcode.CP_LT8, 5, 10, 0, Ev3Constants.Opcode.CP_LT8, 32, 1, 8, 5, 29, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.MOVE16_F, 43, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND16, 43, Ev3Constants.Opcode.OR32, 24, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR32, 21, 2, 10, 8, 19, 2, Ev3Constants.Opcode.MOVE32_8, 20, 2, 20, 20, 14, 8, 9, Ev3Constants.Opcode.MOVE32_8, 14, 3, 20, 15, 11, 5, 14, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTF};
    }

    static {
        A09();
        A0E = (int) (Kk.A02 * 4.0f);
        A0F = new RelativeLayout.LayoutParams(-1, -1);
    }

    public C0688Oy(C0896Xc c0896Xc, AbstractC0961Zs abstractC0961Zs, C1X c1x, InterfaceC0514Ia interfaceC0514Ia, InterfaceC0686Ow interfaceC0686Ow, Map<String, String> playableMetricsData) {
        super(c0896Xc);
        this.A0A = new AtomicBoolean(false);
        this.A0B = new AtomicBoolean(false);
        this.A01 = -1L;
        this.A00 = 0;
        this.A07 = new AbstractC0778Sk() { // from class: com.facebook.ads.redexgen.X.7D
            @Override // com.facebook.ads.redexgen.X.N3
            public final void AAF() {
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC0778Sk, com.facebook.ads.redexgen.X.N3
            public final void AB0(int i, @Nullable String str) {
                this.A00.A0B.set(true);
                this.A00.A09.ABX();
            }

            @Override // com.facebook.ads.redexgen.X.AbstractC0778Sk, com.facebook.ads.redexgen.X.N3
            public final void ABC() {
                if (this.A00.A0B.get() || !this.A00.A0A.compareAndSet(false, true)) {
                    return;
                }
                this.A00.A09.ABC();
            }

            @Override // com.facebook.ads.redexgen.X.N3
            public final void ADD() {
                this.A00.A09.ADD();
            }
        };
        this.A05 = c0896Xc;
        this.A03 = abstractC0961Zs;
        this.A04 = c1x;
        this.A06 = interfaceC0514Ia;
        this.A09 = interfaceC0686Ow;
        this.A02 = playableMetricsData;
        this.A08 = A04();
        if (IK.A1Q(this.A05)) {
            this.A05.A0A().AFp(this.A08, this.A03.A0m(), false);
        }
        addView(this.A08, A0F);
    }

    public static /* synthetic */ int A00(C0688Oy c0688Oy) {
        int i = c0688Oy.A00;
        c0688Oy.A00 = i + 1;
        return i;
    }

    @SuppressLint({"AddJavascriptInterface", "ClickableViewAccessibility"})
    private C0775Sh A04() {
        C0775Sh c0775Sh = new C0775Sh(this.A05, (WeakReference<N3>) new WeakReference(this.A07), 10, IK.A1X(this.A05));
        c0775Sh.setCornerRadius(A0E);
        c0775Sh.setLogMultipleImpressions(false);
        c0775Sh.setCheckAssetsByJavascriptBridge(false);
        c0775Sh.setWebViewTimeoutInMillis(this.A04.A08());
        c0775Sh.setRequestId(this.A03.A0L());
        c0775Sh.setOnTouchListener(new ViewOnTouchListenerC0687Ox(this));
        WebSettings settings = c0775Sh.getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT > 16) {
            c0775Sh.addJavascriptInterface(new C0689Oz(this.A05, this, this.A06, this.A02, this.A03.A0m()), A06(0, 12, 104));
        }
        return c0775Sh;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b8, code lost:
    
        if (r3 <= com.facebook.ads.redexgen.X.IK.A0G(r8)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ba, code lost:
    
        r3 = r9.A09;
        r2 = com.facebook.ads.redexgen.X.C0688Oy.A0D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ce, code lost:
    
        if (r2[0].charAt(14) == r2[7].charAt(14)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00d0, code lost:
    
        r3.AAd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d3, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00d4, code lost:
    
        r2 = com.facebook.ads.redexgen.X.C0688Oy.A0D;
        r2[0] = "1qrV4xG42mjJ5wR1PYF4mguO0xYm8sMw";
        r2[7] = "To2gWJFbGkwQ4PRGYAw3BZd3UXo54AHv";
        r3.AAd();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00f2, code lost:
    
        if (r3 <= com.facebook.ads.redexgen.X.IK.A0G(r8)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00f5, code lost:
    
        r6.A03(0);
        r9.A05.A07().A9C(r5, com.facebook.ads.redexgen.X.C02717s.A2D, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0A() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0688Oy.A0A():void");
    }

    public final void A0B() throws JSONException {
        String strA0E;
        if (this.A04.A0J()) {
            C02727t c02727t = new C02727t(A06(107, 29, 33));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(A06(170, 17, 66), this.A04.A0F());
                jSONObject.put(A06(187, 5, 69), this.A03.A0m());
            } catch (JSONException e) {
                Log.e(A06(92, 15, 31), A06(12, 13, 65), e);
            }
            c02727t.A05(jSONObject);
            c02727t.A03(1);
            InterfaceC02707r interfaceC02707rA07 = this.A05.A07();
            if (A0D[4].charAt(0) == 'P') {
                throw new RuntimeException();
            }
            A0D[1] = "TEDpWyR4sKSlO4xRZxixfnQAFgDgpHMF";
            int i = C02717s.A2F;
            String strA06 = A06(155, 15, 98);
            interfaceC02707rA07.A9D(strA06, i, c02727t);
            if (IK.A0n(this.A05) && LA.A00(this.A05) == L9.A07) {
                this.A05.A07().A9D(strA06, C02717s.A2E, c02727t);
                this.A07.AB0(0, null);
                return;
            }
        }
        try {
            C0775Sh c0775Sh = this.A08;
            if (!TextUtils.isEmpty(this.A04.A0B())) {
                strA0E = this.A04.A0B();
            } else {
                strA0E = this.A04.A0E();
            }
            c0775Sh.loadUrl(strA0E);
        } catch (Exception e2) {
            this.A05.A07().A9C(A06(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 8, 57), C02717s.A2c, new C02727t(e2));
        }
    }

    public final void A0C() {
        if (IK.A1Q(this.A05)) {
            C0896Xc c0896Xc = this.A05;
            if (A0D[2].length() == 31) {
                throw new RuntimeException();
            }
            A0D[1] = "2a9geg5CZy9bcTekyOeVTlcxLNQduX9G";
            c0896Xc.A0A().AFe(this.A08);
        }
        this.A08.removeJavascriptInterface(A06(0, 12, 104));
        if (A0D[3].length() != 23) {
            A0D[6] = "33aduEcFLWt6pdjLdZ5sJJvVvr5WDkst";
            this.A08.destroy();
        } else {
            this.A08.destroy();
        }
    }

    public LD getTouchDataRecorder() {
        return this.A08.getTouchDataRecorder();
    }

    @Nullable
    public QA getViewabilityChecker() {
        return this.A08.getViewabilityChecker();
    }
}
