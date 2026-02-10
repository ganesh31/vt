package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: assets/audience_network.dex */
public class N5 extends WebViewClient {
    public static byte[] A0B;
    public static String[] A0C = {"dutFbLT0SJ7F8tp2omMpyLiOAYVHs", "eQZAVGISCoayl61p0XGnY6zF77MwgQ", "oGFUl4XXjxY0ysGh9uHTM5Bs0jmGzYfS", "nw1FzUJk4sGWtK2y2h7dLK31U1IoYOTN", "MQohGS04hBsrr", "rz5lEB2hDVgjaI0SM6Y5mQ12Lmz2ba", "Gakm8d7sZsS0Gn2hVSl3GYNL92Z8TRo6", "Ty7sQNcmLenaFb4R0BQbvtPuiVx7Fgst"};
    public Date A00;
    public boolean A01 = false;
    public final C0896Xc A02;
    public final WeakReference<C0775Sh> A03;
    public final WeakReference<N3> A04;
    public final WeakReference<AtomicBoolean> A05;
    public final WeakReference<LD> A06;
    public final WeakReference<QA> A07;
    public final AtomicInteger A08;
    public final AtomicReference<String> A09;
    public final boolean A0A;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0B = new byte[]{Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVE16_F, 4, 19, 30, 7, 19, 6, 27, 28, 21, Ev3Constants.Opcode.CP_NEQ32, 39, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.OR32, 19, 6, 26, Ev3Constants.Opcode.CP_NEQ32, 20, 29, 0, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVE16_8, 27, 30, 23, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.MOVE8_F, 17, 17, 23, 1, 1, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.MOVE32_8, 15, 15, 18, 15, Ev3Constants.Opcode.MOVE16_16, 14, 19, 1, 6, 5, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE8_32, 5, 17, 21, 5, 19, 20, Ev3Constants.Opcode.JR, 6, 15, 18, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.AND32, 9, 12, 5, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.OR16, 3, 3, 5, 19, 19, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE8_16, 10, 23, 5, 2, 1, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE16_32, 1, 21, 17, 1, 23, 16, Ev3Constants.Opcode.CP_LT8, 2, 11, 22, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.OR32, 13, 8, 1, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.AND16, 7, 7, 1, 23, 23, Ev3Constants.Opcode.CP_LT8, 0, 1, 10, 13, 1, 0, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE16_32, 27, 39, 43, 32, Ev3Constants.Opcode.OR16, 16, 7, 7, 26, 7, Ev3Constants.Opcode.XOR32, 17, 16, 6, 22, 7, 28, 5, 1, 28, 26, 27, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_8, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.SYSTEM, 39, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT16, 127, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTEQ16, 18, 25, 8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, 35, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_16, 2, 3, Ev3Constants.Opcode.JR_FALSE, 31, 24, 3, 30, 9, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_8, 23, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL8, 29, 12, 17, 29, Ev3Constants.Opcode.CP_LT32, 25, 5, 8, 0, 7, 6, 17, 28, 25, 20, Ev3Constants.Opcode.INIT_BYTES, 0, 17, 4, 24, 29, 15, 8, Ev3Constants.Opcode.MOVE16_16, 28, 3, 15, 29};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0A(String str, List<String> list) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (lowerCase.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    static {
        A02();
    }

    public N5(C0896Xc c0896Xc, WeakReference<N3> weakReference, WeakReference<QA> weakReference2, WeakReference<LD> weakReference3, WeakReference<AtomicBoolean> checkAssetsByJavascriptBridge, WeakReference<C0775Sh> weakReference4, AtomicInteger atomicInteger, AtomicReference<String> requestId, boolean z) {
        this.A02 = c0896Xc;
        this.A04 = weakReference;
        this.A07 = weakReference2;
        this.A06 = weakReference3;
        this.A05 = checkAssetsByJavascriptBridge;
        this.A03 = weakReference4;
        this.A08 = atomicInteger;
        this.A09 = requestId;
        this.A0A = z;
    }

    @RequiresApi(api = 21)
    private WebResourceResponse A00() {
        return new WebResourceResponse(A01(286, 10, 35), StandardCharsets.UTF_8.name(), 403, A01(13, 6, 93), Collections.singletonMap(A01(0, 13, 85), A01(268, 8, 38)), new ByteArrayInputStream(A01(13, 6, 93).getBytes()));
    }

    private void A03(int i, CharSequence charSequence, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        boolean z = charSequence != null;
        try {
            jSONObject.put(A01(ComponentConstants.TEXTBOX_PREFERRED_WIDTH, 10, 14), i);
            jSONObject.put(A01(170, 17, 63), charSequence);
            jSONObject.put(A01(ErrorMessages.ERROR_NO_CAMERA_PERMISSION, 21, 64), z);
            jSONObject.put(A01(223, 22, 64), j);
            jSONObject.put(A01(276, 10, 2), this.A09.get());
        } catch (JSONException unused) {
        }
        this.A02.A07().A9C(A01(306, 8, 32), C02717s.A2c, new C02727t(AdErrorType.WEB_VIEW_FAILED_TO_LOAD.getDefaultErrorMessage(), A01(55, 12, 72) + jSONObject.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04(int i, @Nullable String str) throws JSONException {
        if (A01(245, 23, 54).equals(str)) {
            this.A02.A0E().AFz();
            return;
        }
        this.A02.A0E().AG0(i, str);
        Date finishTime = new Date();
        long time = finishTime.getTime();
        Date finishTime2 = this.A00;
        A03(i, str, time - finishTime2.getTime());
        if (this.A04.get() != null) {
            this.A04.get().AB0(i, str);
        }
    }

    @RequiresApi(api = 21)
    private final void A05(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
        if (webResourceRequest.getUrl().toString().toLowerCase(Locale.US).contains(A01(187, 11, 4))) {
            return;
        }
        this.A02.A0E().AG4(webResourceResponse.getStatusCode(), C0575Ko.A01(webResourceResponse.getStatusCode(), A01(67, 10, 55), A01(0, 0, 49) + webResourceRequest.getUrl()));
    }

    private void A07(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A01(145, 15, 76), str);
            jSONObject.put(A01(296, 10, 58), str2);
            jSONObject.put(A01(276, 10, 2), this.A09.get());
        } catch (JSONException unused) {
        }
        C0896Xc c0896Xc = this.A02;
        if (c0896Xc != null) {
            c0896Xc.A07().A9C(A01(306, 8, 32), C02717s.A2Z, new C02727t(AdErrorType.WEB_VIEW_CACHE_FILE_WAS_DENIED.getDefaultErrorMessage(), A01(55, 12, 72) + jSONObject.toString()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A08(android.net.Uri r8) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r6 = r8.getPath()
            java.lang.String r4 = r8.getScheme()
            if (r6 == 0) goto L90
            if (r4 == 0) goto L90
            r2 = 198(0xc6, float:2.77E-43)
            r1 = 4
            r0 = 82
            java.lang.String r3 = A01(r2, r1, r0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.N5.A0C
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 8
            if (r1 == r0) goto La8
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.N5.A0C
            java.lang.String r1 = "e0NZ0IpncKNbspdHVbaE77hYKi1pXgCT"
            r0 = 6
            r2[r0] = r1
            boolean r0 = r4.equals(r3)
            if (r0 == 0) goto L90
            boolean r0 = com.facebook.ads.internal.api.BuildConfigApi.isDebug()
            if (r0 == 0) goto L4d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r2 = 19
            r1 = 36
            r0 = 56
            java.lang.String r0 = A01(r2, r1, r0)
            r3.append(r0)
            r3.append(r6)
            r3.toString()
        L4d:
            com.facebook.ads.redexgen.X.Xc r0 = r7.A02
            java.util.List r5 = com.facebook.ads.redexgen.X.C6M.A09(r0)
            boolean r4 = A0A(r6, r5)
            if (r4 != 0) goto L8f
            boolean r0 = com.facebook.ads.internal.api.BuildConfigApi.isDebug()
            if (r0 == 0) goto L77
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r2 = 77
            r1 = 31
            r0 = 42
            java.lang.String r0 = A01(r2, r1, r0)
            r3.append(r0)
            r3.append(r6)
            r3.toString()
        L77:
            java.lang.String r3 = com.facebook.ads.redexgen.X.C0775Sh.A03()
            r2 = 108(0x6c, float:1.51E-43)
            r1 = 37
            r0 = 46
            java.lang.String r0 = A01(r2, r1, r0)
            android.util.Log.w(r3, r0)
            java.lang.String r0 = r5.toString()
            r7.A07(r6, r0)
        L8f:
            return r4
        L90:
            r3 = 1
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.N5.A0C
            r0 = 7
            r1 = r1[r0]
            r0 = 29
            char r1 = r1.charAt(r0)
            r0 = 83
            if (r1 == r0) goto La8
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.N5.A0C
            java.lang.String r1 = "yXDUwGubOAV6buqiBYARa4GXiUTiAdtJ"
            r0 = 2
            r2[r0] = r1
            return r3
        La8:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.N5.A08(android.net.Uri):boolean");
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.A02.A0E().AG1(this.A03.get() != null);
        if (this.A03.get() != null && this.A05.get() != null && !this.A05.get().get()) {
            this.A03.get().A0F();
        }
        this.A01 = true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.A02.A0E().AG2();
        this.A00 = new Date();
        new Handler().postDelayed(new C0776Si(this), this.A08.get());
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException {
        this.A01 = true;
        A04(i, str);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) throws JSONException {
        boolean zA0u = IK.A0u(this.A02);
        String strA01 = A01(0, 0, 49);
        if (zA0u || webResourceRequest.isForMainFrame()) {
            this.A01 = true;
            A04(webResourceError.getErrorCode(), strA01 + ((Object) webResourceError.getDescription()));
            return;
        }
        this.A02.A0E().AG3(C0575Ko.A01(webResourceError.getErrorCode(), strA01 + ((Object) webResourceError.getDescription()), strA01 + webResourceRequest.getUrl()));
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        A05(webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.A02.A0E().AG5();
        sslErrorHandler.cancel();
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        N0.A02(C02717s.A2Y);
        N3 adWebViewListener = this.A04.get();
        if (adWebViewListener != null) {
            adWebViewListener.ADD();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    @RequiresApi(api = 21)
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) throws JSONException {
        Uri url = webResourceRequest.getUrl();
        if (this.A0A && !A08(url)) {
            WebResourceResponse webResourceResponseA00 = A00();
            A05(webResourceRequest, webResourceResponseA00);
            return webResourceResponseA00;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (this.A04.get() != null) {
            this.A04.get().AAV(str, new NA().A03(this.A07.get()).A02(this.A06.get()).A05());
            return true;
        }
        return true;
    }
}
