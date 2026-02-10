package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class bV implements cq {
    int a;
    long b;
    boolean c;
    boolean d;
    private /* synthetic */ bU e;

    bV(bU bUVar) {
        this.e = bUVar;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return this.e.a.a();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) throws IOException {
        if (this.d) {
            throw new IOException("closed");
        }
        this.e.c.a(cbVar, j);
        boolean z = this.c && this.b != -1 && this.e.c.b > this.b - 8192;
        long jE = this.e.c.e();
        if (jE <= 0 || z) {
            return;
        }
        synchronized (this.e) {
            this.e.a(this.a, jE, this.c, false);
        }
        this.c = false;
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.d) {
            throw new IOException("closed");
        }
        synchronized (this.e) {
            this.e.a(this.a, this.e.c.b, this.c, true);
        }
        this.d = true;
        this.e.e = false;
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final void flush() throws IOException {
        if (this.d) {
            throw new IOException("closed");
        }
        synchronized (this.e) {
            this.e.a(this.a, this.e.c.b, this.c, false);
        }
        this.c = false;
    }
}
