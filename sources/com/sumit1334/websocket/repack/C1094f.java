package com.sumit1334.websocket.repack;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.sumit1334.websocket.repack.f, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1094f {
    public final D a;
    public final InterfaceC1113y b;
    public final SocketFactory c;
    public final List d;
    public final List e;
    public final ProxySelector f;
    public final Proxy g;
    public final SSLSocketFactory h;
    public final HostnameVerifier i;
    public final C1101m j;
    private InterfaceC1095g k;

    public C1094f(String str, int i, InterfaceC1113y interfaceC1113y, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C1101m c1101m, InterfaceC1095g interfaceC1095g, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        E e = new E();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            e.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            e.a = "https";
        }
        if (str == null) {
            throw new NullPointerException("host == null");
        }
        String strA = E.a(str, 0, str.length());
        if (strA == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(String.valueOf(str)));
        }
        e.d = strA;
        if (i <= 0 || i > 65535) {
            throw new IllegalArgumentException("unexpected port: ".concat(String.valueOf(i)));
        }
        e.e = i;
        this.a = e.b();
        if (interfaceC1113y == null) {
            throw new NullPointerException("dns == null");
        }
        this.b = interfaceC1113y;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.c = socketFactory;
        if (interfaceC1095g == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.k = interfaceC1095g;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.d = C1039ab.a(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.e = C1039ab.a(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f = proxySelector;
        this.g = proxy;
        this.h = sSLSocketFactory;
        this.i = hostnameVerifier;
        this.j = c1101m;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1094f) {
            C1094f c1094f = (C1094f) obj;
            if (this.a.equals(c1094f.a) && this.b.equals(c1094f.b) && this.k.equals(c1094f.k) && this.d.equals(c1094f.d) && this.e.equals(c1094f.e) && this.f.equals(c1094f.f) && C1039ab.a(this.g, c1094f.g) && C1039ab.a(this.h, c1094f.h) && C1039ab.a(this.i, c1094f.i) && C1039ab.a(this.j, c1094f.j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((this.a.hashCode() + 527) * 31) + this.b.hashCode()) * 31) + this.k.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        Proxy proxy = this.g;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.h;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.i;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        C1101m c1101m = this.j;
        return iHashCode4 + (c1101m != null ? c1101m.hashCode() : 0);
    }
}
