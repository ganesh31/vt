package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* renamed from: com.sumit1334.websocket.repack.ak, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1048ak extends AbstractC1065ba implements G {
    public final W a;
    public Socket b;
    public Socket c;
    public A d;
    public volatile aR e;
    public int f;
    public cr g;
    public cq h;
    public int i;
    public boolean k;
    private L n;
    public final List j = new ArrayList();
    public long l = Long.MAX_VALUE;

    public C1048ak(W w) {
        this.a = w;
    }

    private void a(int i, int i2) throws IOException {
        Proxy proxy = this.a.b;
        Socket socketCreateSocket = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? this.a.a.c.createSocket() : new Socket(proxy);
        this.b = socketCreateSocket;
        socketCreateSocket.setSoTimeout(i2);
        try {
            bB.b().a(this.b, this.a.c, i);
            this.g = ch.a(ch.b(this.b));
            this.h = ch.a(ch.a(this.b));
        } catch (ConnectException e) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.a.c);
            connectException.initCause(e);
            throw connectException;
        }
    }

    private void a(C1061ax c1061ax) throws Throwable {
        if (this.a.a.h != null) {
            b(c1061ax);
        } else {
            this.n = L.b;
            this.c = this.b;
        }
        if (this.n != L.d) {
            this.i = 1;
            return;
        }
        this.c.setSoTimeout(0);
        aZ aZVarA = new aZ().a(this.c, this.a.a.a.b, this.g, this.h);
        aZVarA.e = this;
        aR aRVarA = aZVarA.a();
        aRVarA.b();
        this.i = aRVarA.a();
        this.e = aRVarA;
    }

    private void b(C1061ax c1061ax) throws Throwable {
        SSLSocket sSLSocket;
        C1094f c1094f = this.a.a;
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) c1094f.h.createSocket(this.b, c1094f.a.b, c1094f.a.c, true);
            } catch (AssertionError e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            C1107s c1107sA = c1061ax.a(sSLSocket);
            if (c1107sA.e) {
                bB.b().a(sSLSocket, c1094f.a.b, c1094f.d);
            }
            sSLSocket.startHandshake();
            A a = A.a(sSLSocket.getSession());
            if (!c1094f.i.verify(c1094f.a.b, sSLSocket.getSession())) {
                X509Certificate x509Certificate = (X509Certificate) a.b.get(0);
                throw new SSLPeerUnverifiedException("Hostname " + c1094f.a.b + " not verified:\n    certificate: " + C1101m.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + bF.a(x509Certificate));
            }
            c1094f.j.a(c1094f.a.b, a.b);
            String strA = c1107sA.e ? bB.b().a(sSLSocket) : null;
            this.c = sSLSocket;
            this.g = ch.a(ch.b(sSLSocket));
            this.h = ch.a(ch.a(this.c));
            this.d = a;
            this.n = strA != null ? L.a(strA) : L.b;
            if (sSLSocket != null) {
                bB.b().b(sSLSocket);
            }
        } catch (AssertionError e2) {
            e = e2;
            if (!C1039ab.a(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                bB.b().b(sSLSocket2);
            }
            C1039ab.a((Socket) sSLSocket2);
            throw th;
        }
    }

    @Override // com.sumit1334.websocket.repack.G
    public final W a() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r17, int r18, int r19, java.util.List r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.C1048ak.a(int, int, int, java.util.List, boolean):void");
    }

    @Override // com.sumit1334.websocket.repack.AbstractC1065ba
    public final void a(aR aRVar) {
        this.i = aRVar.a();
    }

    @Override // com.sumit1334.websocket.repack.AbstractC1065ba
    public final void a(C1074bj c1074bj) {
        c1074bj.a(aJ.REFUSED_STREAM);
    }

    public final boolean a(boolean z) throws SocketException {
        if (this.c.isClosed() || this.c.isInputShutdown() || this.c.isOutputShutdown()) {
            return false;
        }
        if (this.e != null) {
            return !this.e.c();
        }
        if (z) {
            try {
                int soTimeout = this.c.getSoTimeout();
                try {
                    this.c.setSoTimeout(1);
                    return !this.g.d();
                } finally {
                    this.c.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.a.a.a.b);
        sb.append(":");
        sb.append(this.a.a.a.c);
        sb.append(", proxy=");
        sb.append(this.a.b);
        sb.append(" hostAddress=");
        sb.append(this.a.c);
        sb.append(" cipherSuite=");
        A a = this.d;
        sb.append(a != null ? a.a : "none");
        sb.append(" protocol=");
        sb.append(this.n);
        sb.append('}');
        return sb.toString();
    }
}
