package com.sumit1334.websocket.repack;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes2.dex */
public class I implements Cloneable {
    static final List a = C1039ab.a(L.d, L.b);
    static final List b = C1039ab.a(C1107s.a, C1107s.b, C1107s.c);
    public final int A;
    public final int B;
    final C1112x c;
    public final Proxy d;
    public final List e;
    public final List f;
    final List g;
    final List h;
    public final ProxySelector i;
    public final InterfaceC1110v j;
    final C1097i k;
    final G l;
    public final SocketFactory m;
    public final SSLSocketFactory n;
    final bD o;
    public final HostnameVerifier p;
    public final C1101m q;
    public final InterfaceC1095g r;
    public final InterfaceC1095g s;
    public final C1105q t;
    public final InterfaceC1113y u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final int y;
    public final int z;

    static {
        Z.a = new J();
    }

    public I() {
        this(new K());
    }

    public I(K k) throws NoSuchAlgorithmException, KeyStoreException {
        boolean z;
        bD bDVarA;
        this.c = k.a;
        this.d = k.b;
        this.e = k.c;
        this.f = k.d;
        this.g = C1039ab.a(k.e);
        this.h = C1039ab.a(k.f);
        this.i = k.g;
        this.j = k.h;
        this.k = k.i;
        this.l = k.j;
        this.m = k.k;
        Iterator it = this.f.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || ((C1107s) it.next()).d;
            }
        }
        if (k.l == null && z) {
            X509TrustManager x509TrustManagerA = a();
            this.n = a(x509TrustManagerA);
            bDVarA = bB.b().a(x509TrustManagerA);
        } else {
            this.n = k.l;
            bDVarA = k.m;
        }
        this.o = bDVarA;
        this.p = k.n;
        C1101m c1101m = k.o;
        bD bDVar = this.o;
        this.q = C1039ab.a(c1101m.c, bDVar) ? c1101m : new C1101m(c1101m.b, bDVar);
        this.r = k.p;
        this.s = k.q;
        this.t = k.r;
        this.u = k.s;
        this.v = k.t;
        this.w = k.u;
        this.x = k.v;
        this.y = k.w;
        this.z = k.x;
        this.A = k.y;
        this.B = k.z;
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }

    private static X509TrustManager a() throws NoSuchAlgorithmException, KeyStoreException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
                return (X509TrustManager) trustManagers[0];
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }
}
