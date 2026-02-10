package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public abstract class N0 extends WebView {
    public static byte[] A01;
    public static String[] A02 = {"wCfyxoFTZ1jJ20JoleL2PfrggSS6BF65", "Rc2rUHoB5tN3gwl7phNiRTFEm74RUGaD", "k3E8g92vqjz0P264LqfNkGJlcmiFj3XN", "5IFC", "4VKGug1amLvDa4cy8fz1MnlZuIkeI9i2", "ilhy", "oZlIL0UAu4uBBRacqgrbUbhUTaUcQiCc", "IlF4AsfZVSat8w0D1JV7TLHsmvDiF9Hf"};
    public static final String A03;
    public boolean A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQ8, 127, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, 43, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF, 27, 16, 7, 16, 2, 18, 3, 24, 1, 5, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ32};
    }

    static {
        A01();
        A03 = N0.class.getSimpleName();
    }

    public N0(Activity activity, C0896Xc c0896Xc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super(activity);
        A03(c0896Xc);
    }

    public N0(C0896Xc c0896Xc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super(c0896Xc);
        A03(c0896Xc);
    }

    public static void A02(int i) {
        C0895Xb context = C7M.A00();
        if (context != null) {
            context.A07().A9C(A00(56, 8, 76), i, new C02727t(A00(35, 10, 98)));
        }
    }

    private void A03(C7N c7n) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        setWebChromeClient(A0D());
        setWebViewClient(A0E());
        N6.A04(this);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        if (Build.VERSION.SDK_INT >= 17) {
            WebSettings settings = getSettings();
            String[] strArr = A02;
            if (strArr[5].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[5] = "3VK0";
            strArr2[3] = "3PNm";
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        if (c7n.A04().A8f() && Build.VERSION.SDK_INT >= 19) {
            setWebContentsDebuggingEnabled(true);
        }
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
            } catch (Exception unused) {
                Log.w(A03, A00(0, 35, 120));
            }
        }
    }

    private void A04(String str) {
        loadUrl(A00(45, 11, 24) + str);
    }

    public final void A05(String str) {
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                evaluateJavascript(str, null);
            } else {
                A04(str);
            }
        } catch (IllegalStateException unused) {
            A04(str);
        }
    }

    public final boolean A06() {
        return this.A00;
    }

    public WebChromeClient A0D() {
        return new WebChromeClient();
    }

    public WebViewClient A0E() {
        return new C0638Mz(this);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.A00 = true;
        super.destroy();
    }
}
