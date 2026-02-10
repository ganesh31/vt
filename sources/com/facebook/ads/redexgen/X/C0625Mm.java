package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

@TargetApi(19)
/* renamed from: com.facebook.ads.redexgen.X.Mm, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0625Mm extends LinearLayout {
    public static byte[] A0A;
    public static String[] A0B = {"knq4crm7fvqQP", "POuWJNR6FFtqsTvB6KeDXgsqVDDrfXB5", "10LYd3PkBnL3JTlwXO74lkb8laVhyfxM", "yGvyB2PsIdOlgSHN7xWAdIyeKrkcUuSJ", "30OsfDGqNeLBXhmKwxFpv8WuoKRgKdOB", "v4mwmIuaROl", "LuFvPWZsJ2RrZ", "py7QobRXpH9AZVstdVJJOkEIejHuBaN9"};
    public static final int A0C;
    public static final int A0D;
    public static final Uri A0E;
    public static final View.OnTouchListener A0F;

    @Nullable
    public ImageView A00;
    public ImageView A01;

    @Nullable
    public ImageView A02;
    public ImageView A03;
    public InterfaceC0624Ml A04;
    public C0631Ms A05;
    public String A06;
    public boolean A07;
    public final WebView A08;
    public final InterfaceC0634Mv A09;

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 39);
            String[] strArr = A0B;
            if (strArr[3].charAt(13) == strArr[1].charAt(13)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "2vQcPj1ELj1bu";
            strArr2[0] = "7aOELiI6quiDs";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0A = new byte[]{Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTEQ16, 27, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, 43, Ev3Constants.Opcode.MOVEF_16, 39, 14, 19, 22, 0, 19, 5, 14, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 35, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, 5, 6, 11, 17, 16, Ev3Constants.Opcode.SELECT32, 6, 8, 5, 10, 15, 18, 29, 23, 1, 28, 26, 23, Ev3Constants.Opcode.SELECT16, 26, 29, 7, 22, 29, 7, Ev3Constants.Opcode.SELECT16, 18, 16, 7, 26, 28, 29, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.AND8, 27, 23, 21, Ev3Constants.Opcode.CP_LTEQ32, 25, 22, 28, 10, 23, 17, 28, Ev3Constants.Opcode.CP_LTEQ32, 27, 16, 10, 23, 21, 29, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT8, 2, 23, 23, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQF, 22, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQF, 22, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ16};
    }

    static {
        A07();
        A0C = Color.rgb(224, 224, 224);
        A0E = KT.A00(A05(90, 23, 31));
        A0F = new ViewOnTouchListenerC0619Mg();
        A0D = Color.argb(34, 0, 0, 0);
    }

    public C0625Mm(C0896Xc c0896Xc, WebView webView) {
        super(c0896Xc);
        this.A09 = new C0785Sr(this);
        this.A08 = webView;
        this.A07 = IL.A06(c0896Xc);
        A08(c0896Xc);
    }

    private void A08(C0896Xc c0896Xc) {
        float density = 50.0f * getResources().getDisplayMetrics().density;
        int i = (int) density;
        LL.A0M(this, -1);
        setGravity(16);
        this.A01 = new ImageView(c0896Xc);
        this.A01.setContentDescription(A05(4, 5, WorkQueueKt.MASK));
        ViewGroup.LayoutParams closeButtonParams = new LinearLayout.LayoutParams(i, i);
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setImageBitmap(LU.A01(LT.BROWSER_CLOSE));
        this.A01.setOnTouchListener(A0F);
        this.A01.setOnClickListener(new ViewOnClickListenerC0620Mh(this));
        addView(this.A01, closeButtonParams);
        if (this.A07) {
            this.A00 = new ImageView(c0896Xc);
            this.A00.setEnabled(false);
            this.A00.setAlpha(0.3f);
            this.A00.setContentDescription(A05(0, 4, 53));
            ViewGroup.LayoutParams closeButtonParams2 = new LinearLayout.LayoutParams(i, i);
            this.A00.setScaleType(ImageView.ScaleType.CENTER);
            this.A00.setImageBitmap(LU.A01(LT.BACK_ARROW));
            this.A00.setOnTouchListener(A0F);
            this.A00.setOnClickListener(new ViewOnClickListenerC0621Mi(this));
            addView(this.A00, closeButtonParams2);
        }
        this.A05 = new C0631Ms(c0896Xc);
        LinearLayout.LayoutParams closeButtonParams3 = new LinearLayout.LayoutParams(0, -2);
        float density2 = this.A07 ? 0.5f : 1.0f;
        closeButtonParams3.weight = density2;
        this.A05.setGravity(17);
        addView(this.A05, closeButtonParams3);
        if (this.A07) {
            this.A02 = new ImageView(c0896Xc);
            this.A02.setEnabled(false);
            this.A02.setAlpha(0.3f);
            this.A02.setContentDescription(A05(9, 7, 70));
            ViewGroup.LayoutParams closeButtonParams4 = new LinearLayout.LayoutParams(i, i);
            this.A02.setScaleType(ImageView.ScaleType.CENTER);
            this.A02.setImageBitmap(LU.A02(LT.BACK_ARROW));
            this.A02.setOnTouchListener(A0F);
            this.A02.setOnClickListener(new ViewOnClickListenerC0622Mj(this));
            addView(this.A02, closeButtonParams4);
        }
        this.A03 = new ImageView(c0896Xc);
        ViewGroup.LayoutParams nativeButtonParams = new LinearLayout.LayoutParams(i, i);
        this.A03.setContentDescription(A05(16, 19, 102));
        this.A03.setScaleType(ImageView.ScaleType.CENTER);
        this.A03.setOnTouchListener(A0F);
        this.A03.setOnClickListener(new ViewOnClickListenerC0623Mk(this, c0896Xc));
        addView(this.A03, nativeButtonParams);
        setupDefaultNativeBrowser(c0896Xc);
    }

    public InterfaceC0634Mv getBrowserNavigationListener() {
        return this.A09;
    }

    public void setListener(InterfaceC0624Ml interfaceC0624Ml) {
        this.A04 = interfaceC0624Ml;
    }

    public void setTitle(String str) {
        this.A05.setTitle(str);
    }

    public void setUrl(String str) throws SecurityException {
        this.A06 = str;
        if (TextUtils.isEmpty(str) || A05(35, 11, 67).equals(str)) {
            this.A05.setSubtitle(null);
            this.A03.setEnabled(false);
            this.A03.setColorFilter(new PorterDuffColorFilter(A0C, PorterDuff.Mode.SRC_IN));
        } else {
            this.A05.setSubtitle(str);
            this.A03.setEnabled(true);
            this.A03.setColorFilter((ColorFilter) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setupDefaultNativeBrowser(com.facebook.ads.redexgen.X.C0896Xc r6) {
        /*
            r5 = this;
            android.content.pm.PackageManager r4 = r6.getPackageManager()
            android.net.Uri r3 = com.facebook.ads.redexgen.X.C0625Mm.A0E
            r2 = 46
            r1 = 26
            r0 = 84
            java.lang.String r0 = A05(r2, r1, r0)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r0, r3)
            r0 = 65536(0x10000, float:9.1835E-41)
            java.util.List r2 = r4.queryIntentActivities(r1, r0)
            int r0 = r2.size()
            if (r0 != 0) goto L2f
            android.widget.ImageView r1 = r5.A03
            r0 = 8
            r1.setVisibility(r0)
            r1 = 0
        L29:
            android.widget.ImageView r0 = r5.A03
            r0.setImageBitmap(r1)
            return
        L2f:
            int r1 = r2.size()
            r0 = 1
            if (r1 != r0) goto L71
            r0 = 0
            java.lang.Object r0 = r2.get(r0)
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            java.lang.String r3 = r0.packageName
            r2 = 72
            r1 = 18
            r0 = 95
            java.lang.String r0 = A05(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L71
            com.facebook.ads.redexgen.X.LT r3 = com.facebook.ads.redexgen.X.LT.BROWSER_LAUNCH_CHROME
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.C0625Mm.A0B
            r0 = 5
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 31
            if (r1 == r0) goto L78
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0625Mm.A0B
            java.lang.String r1 = "ER9o4D5KfsgKq"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "PVCMoHz4n3Ffn"
            r0 = 0
            r2[r0] = r1
            android.graphics.Bitmap r1 = com.facebook.ads.redexgen.X.LU.A01(r3)
            goto L29
        L71:
            com.facebook.ads.redexgen.X.LT r0 = com.facebook.ads.redexgen.X.LT.BROWSER_LAUNCH_NATIVE
            android.graphics.Bitmap r1 = com.facebook.ads.redexgen.X.LU.A01(r0)
            goto L29
        L78:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0625Mm.setupDefaultNativeBrowser(com.facebook.ads.redexgen.X.Xc):void");
    }
}
