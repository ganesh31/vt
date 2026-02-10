package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.sumit1334.websocket.repack.ay, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1062ay implements G {
    public C1051an a;
    public Object b;
    public volatile boolean c;
    private final I d;
    private final boolean e;

    public C1062ay(I i, boolean z) {
        this.d = i;
        this.e = z;
    }

    private C1094f a(D d) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        C1101m c1101m;
        if (d.b()) {
            SSLSocketFactory sSLSocketFactory2 = this.d.n;
            hostnameVerifier = this.d.p;
            sSLSocketFactory = sSLSocketFactory2;
            c1101m = this.d.q;
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            c1101m = null;
        }
        return new C1094f(d.b, d.c, this.d.u, this.d.m, sSLSocketFactory, hostnameVerifier, c1101m, this.d.r, this.d.d, this.d.e, this.d.f, this.d.i);
    }

    private static boolean a(S s, D d) {
        D d2 = s.a.a;
        return d2.b.equals(d.b) && d2.c == d.c && d2.a.equals(d.a);
    }

    private static boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private boolean a(IOException iOException, boolean z, O o) throws IOException {
        this.a.a(iOException);
        if (this.d.x) {
            return !(z && (o.d instanceof aA)) && a(iOException, z) && this.a.e();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0130 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013d  */
    @Override // com.sumit1334.websocket.repack.G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.sumit1334.websocket.repack.S a(com.sumit1334.websocket.repack.H r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.C1062ay.a(com.sumit1334.websocket.repack.H):com.sumit1334.websocket.repack.S");
    }
}
