package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.util.Arrays;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.Mx, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0636Mx extends WebViewClient {
    public static byte[] A04;
    public WeakReference<InterfaceC0634Mv> A00 = new WeakReference<>(null);
    public final WeakReference<C0896Xc> A01;
    public final WeakReference<InterfaceC0633Mu> A02;
    public final WeakReference<C0630Mr> A03;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT16, 15, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, 39, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, 0, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, 0, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR, 0, Ev3Constants.Opcode.XOR8, 27, 23, Ev3Constants.Opcode.XOR16, 9, 22, 12, 26, 23, 17, 12, Ev3Constants.Opcode.COM_REMOVE, 17, 22, 28, 13, 22, 28, Ev3Constants.Opcode.COM_REMOVE, 11, 9, 28, 13, 15, 23, 26, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.COM_REMOVE, -22, -6, -9, -1, -5, -23, -22, -12, -19, 7, 23, 20, 28, 24, 10, 23, 4, 11, 6, 17, 17, 7, 6, 8, 16, 4, 26, 23, 17, Ev3Constants.Opcode.READ32, -57, Ev3Constants.Opcode.MAILBOX_READ, -57, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.TIMER_READ, -30, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ32, -31, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READY, -30};
    }

    public C0636Mx(WeakReference<C0896Xc> weakReference, WeakReference<InterfaceC0633Mu> weakReference2, WeakReference<C0630Mr> weakReference3) {
        this.A01 = weakReference;
        this.A02 = weakReference2;
        this.A03 = weakReference3;
    }

    private void A02(String str, C0896Xc c0896Xc) {
        c0896Xc.A07().A9C(A00(11, 11, 101), C02717s.A09, new C02727t(A00(111, 5, 6) + str));
    }

    @SuppressLint({"CatchGeneralException"})
    private boolean A03(WebView webView, String str) throws URISyntaxException {
        boolean zA0w;
        String strA00;
        String strA002;
        String strA003;
        Intent intent;
        String strA004 = A00(116, 8, 10);
        C0896Xc c0896Xc = this.A01.get();
        if (c0896Xc == null) {
            return false;
        }
        if (C0784Sq.A0A && (TextUtils.isEmpty(str) || A00(0, 11, 116).equals(str))) {
            return true;
        }
        try {
            Uri uri = KT.A00(str);
            String scheme = uri.getScheme();
            try {
                zA0w = IK.A0w(c0896Xc);
                strA00 = A00(48, 33, 71);
                strA002 = A00(22, 26, 113);
                strA003 = A00(105, 6, 103);
            } catch (Exception e) {
                c0896Xc.A07().A9D(strA004, C02717s.A2a, new C02727t(e));
                c0896Xc.A0E().A8R(e.toString());
            }
            if (zA0w) {
                if (!C0784Sq.A0D.contains(scheme) && !A00(101, 4, 5).equals(scheme)) {
                    if (strA003.equalsIgnoreCase(scheme)) {
                        intent = Intent.parseUri(str, 1);
                        intent.setComponent(null);
                        intent.setSelector(null);
                    } else {
                        intent = new Intent(strA002, uri);
                    }
                    intent.addCategory(strA00);
                    if (Build.VERSION.SDK_INT >= 30) {
                        intent.setFlags(268436480);
                    } else {
                        intent.setFlags(Declaration.IS_DYNAMIC);
                    }
                    try {
                        if (!KG.A0B(c0896Xc, intent)) {
                            A02(str, c0896Xc);
                        }
                        return true;
                    } catch (KE unused) {
                        if (strA003.equals(scheme)) {
                            String stringExtra = intent.getStringExtra(A00(81, 20, 68));
                            if (!TextUtils.isEmpty(stringExtra)) {
                                if (!KG.A0B(c0896Xc, new Intent(strA002, KT.A00(stringExtra)))) {
                                    A02(str, c0896Xc);
                                }
                                return true;
                            }
                        }
                        C02727t c02727t = new C02727t(A00(111, 5, 6) + str);
                        c02727t.A03(1);
                        c0896Xc.A07().A9D(A00(11, 11, 101), C02717s.A06, c02727t);
                        return true;
                    }
                }
                return false;
            }
            if (C0784Sq.A0A && strA003.equalsIgnoreCase(scheme)) {
                Intent uri2 = Intent.parseUri(str, 1);
                uri2.addCategory(strA00);
                uri2.setComponent(null);
                uri2.setSelector(null);
                if (c0896Xc.getPackageManager().resolveActivity(uri2, 65536) != null && KG.A0B(c0896Xc, uri2)) {
                    webView.goBack();
                    return true;
                }
            } else if ((C0784Sq.A0A && C0575Ko.A04(str)) || !C0784Sq.A0D.contains(scheme)) {
                return KG.A0B(c0896Xc, new Intent(strA002, uri));
            }
            return false;
        } catch (SecurityException e2) {
            c0896Xc.A07().A9D(strA004, C02717s.A2a, new C02727t(e2));
            return true;
        }
    }

    public final void A04(WeakReference<InterfaceC0634Mv> weakReference) {
        this.A00 = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        C0630Mr timingLogger = this.A03.get();
        if (timingLogger != null) {
            timingLogger.A03();
        }
        InterfaceC0633Mu interfaceC0633Mu = this.A02.get();
        if (interfaceC0633Mu != null) {
            interfaceC0633Mu.ABt(str);
        }
        InterfaceC0634Mv interfaceC0634Mv = this.A00.get();
        if (interfaceC0634Mv != null) {
            interfaceC0634Mv.AAM(webView.canGoBack());
            interfaceC0634Mv.AB2(webView.canGoForward());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC0633Mu listener = this.A02.get();
        if (listener != null) {
            listener.ABv(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException {
        super.onReceivedError(webView, i, str, str2);
        C0896Xc c0896Xc = this.A01.get();
        if (c0896Xc != null) {
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            sb.append(strA00);
            sb.append(str);
            String errorMessage = C0575Ko.A01(i, sb.toString(), strA00 + str2);
            c0896Xc.A0E().A8O(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) throws JSONException {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        C0896Xc c0896Xc = this.A01.get();
        if (c0896Xc != null) {
            int errorCode = webResourceError.getErrorCode();
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            sb.append(strA00);
            sb.append((Object) webResourceError.getDescription());
            String errorMessage = C0575Ko.A01(errorCode, sb.toString(), strA00 + webResourceRequest.getUrl());
            c0896Xc.A0E().A8O(errorMessage);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C0896Xc context = this.A01.get();
        if (context != null) {
            context.A0E().A8P();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        C0896Xc context = this.A01.get();
        if (context != null) {
            context.A0E().A8Q();
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        N0.A02(C02717s.A2b);
        InterfaceC0633Mu listener = this.A02.get();
        if (listener != null) {
            listener.ACK();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return A03(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return A03(webView, str);
    }
}
