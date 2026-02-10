package com.sumit1334.websocket.repack;

import java.util.List;
import org.jsoup.helper.HttpConnection;

/* renamed from: com.sumit1334.websocket.repack.ap, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1053ap implements G {
    private final InterfaceC1110v a;

    public C1053ap(InterfaceC1110v interfaceC1110v) {
        this.a = interfaceC1110v;
    }

    @Override // com.sumit1334.websocket.repack.G
    public final S a(H h) {
        boolean z;
        O oA = h.a();
        P pA = oA.a();
        Q q = oA.d;
        if (q != null) {
            long jA = q.a();
            if (jA != -1) {
                pA.a("Content-Length", Long.toString(jA));
                pA.a("Transfer-Encoding");
            } else {
                pA.a("Transfer-Encoding", "chunked");
                pA.a("Content-Length");
            }
        }
        if (oA.a("Host") == null) {
            pA.a("Host", C1039ab.a(oA.a, false));
        }
        if (oA.a("Connection") == null) {
            pA.a("Connection", "Keep-Alive");
        }
        if (oA.a("Accept-Encoding") == null) {
            pA.a("Accept-Encoding", "gzip");
            z = true;
        } else {
            z = false;
        }
        List listA = this.a.a();
        if (!listA.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = listA.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("; ");
                }
                C1109u c1109u = (C1109u) listA.get(i);
                sb.append(c1109u.a);
                sb.append('=');
                sb.append(c1109u.b);
            }
            pA.a("Cookie", sb.toString());
        }
        if (oA.a("User-Agent") == null) {
            pA.a("User-Agent", "okhttp/3.5.0");
        }
        S sA = h.a(pA.a());
        C1058au.a(this.a, oA.a, sA.f);
        T tA = sA.a();
        tA.a = oA;
        if (z && "gzip".equalsIgnoreCase(sA.a(HttpConnection.CONTENT_ENCODING)) && C1058au.b(sA)) {
            cf cfVar = new cf(sA.g.b());
            B bA = sA.f.a().a(HttpConnection.CONTENT_ENCODING).a("Content-Length").a();
            tA.a(bA);
            tA.g = new C1060aw(bA, ch.a(cfVar));
        }
        return tA.a();
    }
}
