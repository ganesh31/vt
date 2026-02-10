package com.sumit1334.websocket.repack;

import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* loaded from: classes2.dex */
public final class A {
    public final C1104p a;
    public final List b;
    private final X c;
    private final List d;

    private A(X x, C1104p c1104p, List list, List list2) {
        this.c = x;
        this.a = c1104p;
        this.b = list;
        this.d = list2;
    }

    public static A a(SSLSession sSLSession) throws SSLPeerUnverifiedException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        C1104p c1104pA = C1104p.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        X xA = X.a(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listA = peerCertificates != null ? C1039ab.a(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new A(xA, c1104pA, listA, localCertificates != null ? C1039ab.a(localCertificates) : Collections.emptyList());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A)) {
            return false;
        }
        A a = (A) obj;
        return C1039ab.a(this.a, a.a) && this.a.equals(a.a) && this.b.equals(a.b) && this.d.equals(a.d);
    }

    public final int hashCode() {
        X x = this.c;
        return (((((((x != null ? x.hashCode() : 0) + 527) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.d.hashCode();
    }
}
