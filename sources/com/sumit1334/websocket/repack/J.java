package com.sumit1334.websocket.repack;

import javax.net.ssl.SSLSocket;

/* loaded from: classes2.dex */
final class J extends Z {
    J() {
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final C1046ai a(C1105q c1105q) {
        return c1105q.d;
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final C1048ak a(C1105q c1105q, C1094f c1094f, C1051an c1051an) {
        if (!C1105q.f && !Thread.holdsLock(c1105q)) {
            throw new AssertionError();
        }
        for (C1048ak c1048ak : c1105q.c) {
            if (c1048ak.j.size() < c1048ak.i && c1094f.equals(c1048ak.a.a) && !c1048ak.k) {
                c1051an.a(c1048ak);
                return c1048ak;
            }
        }
        return null;
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final C1051an a(InterfaceC1100l interfaceC1100l) {
        return ((M) interfaceC1100l).b.a;
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final InterfaceC1100l a(I i, O o) {
        return new M(i, o, true);
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final void a(C c, String str) {
        int iIndexOf = str.indexOf(":", 1);
        if (iIndexOf != -1) {
            c.a(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        } else if (str.startsWith(":")) {
            c.a("", str.substring(1));
        } else {
            c.a("", str);
        }
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final void a(C c, String str, String str2) {
        c.a(str, str2);
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final void a(C1107s c1107s, SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites = c1107s.f != null ? (String[]) C1039ab.a(String.class, c1107s.f, sSLSocket.getEnabledCipherSuites()) : sSLSocket.getEnabledCipherSuites();
        String[] enabledProtocols = c1107s.g != null ? (String[]) C1039ab.a(String.class, c1107s.g, sSLSocket.getEnabledProtocols()) : sSLSocket.getEnabledProtocols();
        if (z && C1039ab.a((Object[]) sSLSocket.getSupportedCipherSuites(), (Object) "TLS_FALLBACK_SCSV") != -1) {
            enabledCipherSuites = C1039ab.a(enabledCipherSuites, "TLS_FALLBACK_SCSV");
        }
        C1107s c1107sB = new C1108t(c1107s).a(enabledCipherSuites).b(enabledProtocols).b();
        if (c1107sB.g != null) {
            sSLSocket.setEnabledProtocols(c1107sB.g);
        }
        if (c1107sB.f != null) {
            sSLSocket.setEnabledCipherSuites(c1107sB.f);
        }
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final boolean a(C1105q c1105q, C1048ak c1048ak) {
        if (!C1105q.f && !Thread.holdsLock(c1105q)) {
            throw new AssertionError();
        }
        if (c1048ak.k) {
            c1105q.c.remove(c1048ak);
            return true;
        }
        c1105q.notifyAll();
        return false;
    }

    @Override // com.sumit1334.websocket.repack.Z
    public final void b(C1105q c1105q, C1048ak c1048ak) {
        if (!C1105q.f && !Thread.holdsLock(c1105q)) {
            throw new AssertionError();
        }
        if (!c1105q.e) {
            c1105q.e = true;
            C1105q.a.execute(c1105q.b);
        }
        c1105q.c.add(c1048ak);
    }
}
