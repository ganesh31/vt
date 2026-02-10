package com.sumit1334.websocket.repack;

import com.google.appinventor.components.runtime.repackaged.org.json.HTTP;

/* loaded from: classes2.dex */
final class aD implements cq {
    private final ce a;
    private boolean b;
    private /* synthetic */ aB c;

    aD(aB aBVar) {
        this.c = aBVar;
        this.a = new ce(this.c.d.a());
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return this.a;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return;
        }
        this.c.d.i(j);
        this.c.d.b(HTTP.CRLF);
        this.c.d.a(cbVar, j);
        this.c.d.b(HTTP.CRLF);
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.c.d.b("0\r\n\r\n");
        aB.a(this.a);
        this.c.e = 3;
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final synchronized void flush() {
        if (this.b) {
            return;
        }
        this.c.d.flush();
    }
}
