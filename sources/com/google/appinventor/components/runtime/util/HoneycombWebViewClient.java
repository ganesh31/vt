package com.google.appinventor.components.runtime.util;

import android.os.Build;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.WebViewer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.HashMap;

/* loaded from: classes.dex */
public class HoneycombWebViewClient extends FroyoWebViewClient<WebViewer> {
    private static final String a = HoneycombWebViewClient.class.getSimpleName();
    private static final String b = "file:///appinventor_asset/";

    public HoneycombWebViewClient(boolean z, boolean z2, Form form, WebViewer webViewer) {
        super(z, z2, form, webViewer);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (str.startsWith("http://localhost/") || str.startsWith(b)) {
            return handleAppRequest(str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Log.d(a, "scheme = " + webResourceRequest.getUrl().getScheme());
        if ("localhost".equals(webResourceRequest.getUrl().getAuthority()) || webResourceRequest.getUrl().toString().startsWith(b)) {
            return handleAppRequest(webResourceRequest.getUrl().toString());
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    protected WebResourceResponse handleAppRequest(String str) {
        String strSubstring;
        if (str.startsWith(b)) {
            strSubstring = str.substring(26);
        } else {
            strSubstring = str.substring(str.indexOf("//localhost/") + 12);
        }
        try {
            Log.i(a, "webviewer requested path = " + strSubstring);
            InputStream inputStreamOpenAsset = getForm().openAsset(strSubstring);
            HashMap map = new HashMap();
            map.put("Access-Control-Allow-Origin", "localhost");
            String contentTypeFor = URLConnection.getFileNameMap().getContentTypeFor(strSubstring);
            Log.i(a, "Mime type = " + contentTypeFor);
            String str2 = (contentTypeFor == null || !(contentTypeFor.startsWith("text/") || contentTypeFor.equals("application/javascript"))) ? null : "utf-8";
            if (Build.VERSION.SDK_INT >= 21) {
                return new WebResourceResponse(contentTypeFor, str2, 200, "OK", map, inputStreamOpenAsset);
            }
            return new WebResourceResponse(contentTypeFor, str2, inputStreamOpenAsset);
        } catch (IOException unused) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(NanoHTTPD.HTTP_NOTFOUND.getBytes());
            if (Build.VERSION.SDK_INT >= 21) {
                return new WebResourceResponse(NanoHTTPD.MIME_PLAINTEXT, "utf-8", 404, "Not Found", null, byteArrayInputStream);
            }
            return new WebResourceResponse(NanoHTTPD.MIME_PLAINTEXT, "utf-8", byteArrayInputStream);
        }
    }
}
