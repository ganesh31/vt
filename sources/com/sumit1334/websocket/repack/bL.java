package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes2.dex */
public final class bL implements G {
    private /* synthetic */ O a;
    private /* synthetic */ int b;
    private /* synthetic */ bJ c;

    public bL(bJ bJVar, O o, int i) {
        this.c = bJVar;
        this.a = o;
        this.b = i;
    }

    @Override // com.sumit1334.websocket.repack.G
    public final void a(InterfaceC1100l interfaceC1100l, S s) throws IOException {
        try {
            bJ bJVar = this.c;
            if (s.c != 101) {
                throw new ProtocolException("Expected HTTP 101 response but was '" + s.c + " " + s.d + "'");
            }
            String strA = s.a("Connection");
            if (!"Upgrade".equalsIgnoreCase(strA)) {
                throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strA + "'");
            }
            String strA2 = s.a("Upgrade");
            if (!"websocket".equalsIgnoreCase(strA2)) {
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strA2 + "'");
            }
            String strA3 = s.a("Sec-WebSocket-Accept");
            String strB = cc.a(bJVar.d + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").c().b();
            if (!strB.equals(strA3)) {
                throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strB + "' but was '" + strA3 + "'");
            }
            C1051an c1051anA = Z.a.a(interfaceC1100l);
            c1051anA.d();
            bN bNVar = new bN(c1051anA);
            try {
                this.c.c.a(s);
                this.c.a("OkHttp WebSocket " + this.a.a.h(), this.b, bNVar);
                c1051anA.b().c.setSoTimeout(0);
                this.c.e();
            } catch (Exception e) {
                this.c.a(e);
            }
        } catch (ProtocolException e2) {
            this.c.a((Exception) e2);
            C1039ab.a(s);
        }
    }

    @Override // com.sumit1334.websocket.repack.G
    public final void a(IOException iOException) {
        this.c.a((Exception) iOException);
    }
}
