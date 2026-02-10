package com.sumit1334.websocket.repack;

import com.google.appinventor.components.runtime.repackaged.org.json.HTTP;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;

/* loaded from: classes2.dex */
public final class aB implements InterfaceC1055ar {
    final I a;
    final C1051an b;
    final cr c;
    final cq d;
    int e = 0;

    public aB(I i, C1051an c1051an, cr crVar, cq cqVar) {
        this.a = i;
        this.b = c1051an;
        this.c = crVar;
        this.d = cqVar;
    }

    static void a(ce ceVar) {
        cs csVar = ceVar.a;
        ceVar.a = cs.b;
        csVar.e_();
        csVar.d_();
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final U a(S s) throws IOException {
        cr aHVar;
        if (!C1058au.b(s)) {
            aHVar = a(0L);
        } else if ("chunked".equalsIgnoreCase(s.a("Transfer-Encoding"))) {
            D d = s.a.a;
            if (this.e != 4) {
                throw new IllegalStateException("state: " + this.e);
            }
            this.e = 5;
            aHVar = new aE(this, d);
        } else {
            long jA = C1058au.a(s);
            if (jA != -1) {
                aHVar = a(jA);
            } else {
                if (this.e != 4) {
                    throw new IllegalStateException("state: " + this.e);
                }
                C1051an c1051an = this.b;
                if (c1051an == null) {
                    throw new IllegalStateException("streamAllocation == null");
                }
                this.e = 5;
                c1051an.d();
                aHVar = new aH(this);
            }
        }
        return new C1060aw(s.f, ch.a(aHVar));
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final cq a(O o, long j) {
        if ("chunked".equalsIgnoreCase(o.a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new aD(this);
            }
            throw new IllegalStateException("state: " + this.e);
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.e == 1) {
            this.e = 2;
            return new aF(this, j);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public final cr a(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new aG(this, j);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final void a() {
        this.d.flush();
    }

    public final void a(B b, String str) {
        if (this.e != 0) {
            throw new IllegalStateException("state: " + this.e);
        }
        this.d.b(str).b(HTTP.CRLF);
        int length = b.a.length / 2;
        for (int i = 0; i < length; i++) {
            this.d.b(b.a(i)).b(": ").b(b.b(i)).b(HTTP.CRLF);
        }
        this.d.b(HTTP.CRLF);
        this.e = 1;
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final void a(O o) {
        Proxy.Type type = this.b.b().a.b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(o.b);
        sb.append(' ');
        if (!o.a.b() && type == Proxy.Type.HTTP) {
            sb.append(o.a);
        } else {
            sb.append(C1061ax.a(o.a));
        }
        sb.append(" HTTP/1.1");
        a(o.c, sb.toString());
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final T b() {
        return d();
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final void c() throws IOException {
        C1048ak c1048akB = this.b.b();
        if (c1048akB != null) {
            C1039ab.a(c1048akB.b);
        }
    }

    public final T d() {
        C1063az c1063azA;
        T tA;
        int i = this.e;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.e);
        }
        do {
            try {
                c1063azA = C1063az.a(this.c.o());
                T t = new T();
                t.b = c1063azA.a;
                t.c = c1063azA.b;
                t.d = c1063azA.c;
                tA = t.a(e());
            } catch (EOFException e) {
                IOException iOException = new IOException("unexpected end of stream on " + this.b);
                iOException.initCause(e);
                throw iOException;
            }
        } while (c1063azA.b == 100);
        this.e = 4;
        return tA;
    }

    public final B e() {
        C c = new C();
        while (true) {
            String strO = this.c.o();
            if (strO.length() == 0) {
                return c.a();
            }
            Z.a.a(c, strO);
        }
    }
}
