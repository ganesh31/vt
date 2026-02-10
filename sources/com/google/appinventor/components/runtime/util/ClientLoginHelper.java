package com.google.appinventor.components.runtime.util;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;

/* loaded from: classes.dex */
public class ClientLoginHelper implements IClientLoginHelper {
    private static final String a = "ClientLoginHelper";
    private static final String b = "com.google";
    private static final String c = "GoogleLogin auth=";

    /* renamed from: a, reason: collision with other field name */
    private AccountManager f1837a;

    /* renamed from: a, reason: collision with other field name */
    private Activity f1838a;

    /* renamed from: a, reason: collision with other field name */
    private AccountChooser f1839a;

    /* renamed from: a, reason: collision with other field name */
    private HttpClient f1840a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f1841a = false;
    private String d;
    private String e;

    public ClientLoginHelper(Activity activity, String str, String str2, HttpClient httpClient) {
        this.d = str;
        this.f1840a = httpClient == null ? new DefaultHttpClient() : httpClient;
        this.f1838a = activity;
        this.f1837a = AccountManager.get(activity);
        this.f1839a = new AccountChooser(activity, str, str2, str);
    }

    private void a() throws ClientProtocolException {
        if (this.f1841a) {
            return;
        }
        Log.i(a, "initializing");
        if (m244a()) {
            throw new IllegalArgumentException("Can't initialize login helper from UI thread");
        }
        this.e = getAuthToken();
        this.f1841a = true;
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m244a() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    @Override // com.google.appinventor.components.runtime.util.IClientLoginHelper
    public HttpResponse execute(HttpUriRequest httpUriRequest) throws IOException {
        a();
        a(httpUriRequest, this.e);
        HttpResponse httpResponseExecute = this.f1840a.execute(httpUriRequest);
        if (httpResponseExecute.getStatusLine().getStatusCode() != 401) {
            return httpResponseExecute;
        }
        Log.i(a, "Invalid token: " + this.e);
        this.f1837a.invalidateAuthToken("com.google", this.e);
        this.e = getAuthToken();
        a(httpUriRequest);
        a(httpUriRequest, this.e);
        Log.i(a, "new token: " + this.e);
        return this.f1840a.execute(httpUriRequest);
    }

    @Override // com.google.appinventor.components.runtime.util.IClientLoginHelper
    public void forgetAccountName() {
        this.f1839a.forgetAccountName();
    }

    private static void a(HttpUriRequest httpUriRequest, String str) {
        if (str != null) {
            Log.i(a, "adding auth token token: " + str);
            httpUriRequest.addHeader("Authorization", c + str);
        }
    }

    private static void a(HttpUriRequest httpUriRequest) {
        for (Header header : httpUriRequest.getAllHeaders()) {
            if (header.getName().equalsIgnoreCase("Authorization") && header.getValue().startsWith(c)) {
                Log.i(a, "Removing header:" + header);
                httpUriRequest.removeHeader(header);
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.util.IClientLoginHelper
    public String getAuthToken() throws ClientProtocolException {
        Account accountFindAccount = this.f1839a.findAccount();
        if (accountFindAccount != null) {
            AccountManagerFuture<Bundle> authToken = this.f1837a.getAuthToken(accountFindAccount, this.d, (Bundle) null, this.f1838a, (AccountManagerCallback<Bundle>) null, (Handler) null);
            Log.i(a, "Have account, auth token: " + authToken);
            try {
                return authToken.getResult().getString("authtoken");
            } catch (AuthenticatorException e) {
                e.printStackTrace();
            } catch (OperationCanceledException e2) {
                e2.printStackTrace();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        throw new ClientProtocolException("Can't get valid authentication token");
    }
}
