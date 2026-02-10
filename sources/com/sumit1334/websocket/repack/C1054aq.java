package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: com.sumit1334.websocket.repack.aq, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1054aq implements G {
    private final boolean a;

    public C1054aq(boolean z) {
        this.a = z;
    }

    @Override // com.sumit1334.websocket.repack.G
    public final S a(H h) throws IOException {
        S sA;
        C1059av c1059av = (C1059av) h;
        InterfaceC1055ar interfaceC1055ar = c1059av.b;
        C1051an c1051an = c1059av.a;
        O oA = h.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        interfaceC1055ar.a(oA);
        if (C1099k.b(oA.b) && oA.d != null) {
            cq cqVarA = ch.a(interfaceC1055ar.a(oA, oA.d.a()));
            oA.d.a(cqVarA);
            cqVarA.close();
        }
        interfaceC1055ar.a();
        T tB = interfaceC1055ar.b();
        tB.a = oA;
        tB.e = c1051an.b().d;
        tB.k = jCurrentTimeMillis;
        tB.l = System.currentTimeMillis();
        S sA2 = tB.a();
        int i = sA2.c;
        if (this.a && i == 101) {
            T tA = sA2.a();
            tA.g = C1039ab.c;
            sA = tA.a();
        } else {
            T tA2 = sA2.a();
            tA2.g = interfaceC1055ar.a(sA2);
            sA = tA2.a();
        }
        if ("close".equalsIgnoreCase(sA.a.a("Connection")) || "close".equalsIgnoreCase(sA.a("Connection"))) {
            c1051an.a(true, false, false);
        }
        if ((i != 204 && i != 205) || sA.g.a() <= 0) {
            return sA;
        }
        throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + sA.g.a());
    }
}
