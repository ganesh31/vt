package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class bX implements cq {
    private /* synthetic */ cq a;
    private /* synthetic */ bW b;

    bX(bW bWVar, cq cqVar) {
        this.b = bWVar;
        this.a = cqVar;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return this.b;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) throws IOException {
        cu.a(cbVar.b, 0L, j);
        while (true) {
            long j2 = 0;
            if (j <= 0) {
                return;
            }
            while (true) {
                if (j2 >= 65536) {
                    break;
                }
                j2 += cbVar.a.c - cbVar.a.b;
                if (j2 >= j) {
                    j2 = j;
                    break;
                }
            }
            this.b.c();
            try {
                try {
                    this.a.a(cbVar, j2);
                    j -= j2;
                    this.b.a(true);
                } catch (IOException e) {
                    throw this.b.b(e);
                }
            } catch (Throwable th) {
                this.b.a(false);
                throw th;
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.c();
        try {
            try {
                this.a.close();
                this.b.a(true);
            } catch (IOException e) {
                throw this.b.b(e);
            }
        } catch (Throwable th) {
            this.b.a(false);
            throw th;
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final void flush() throws IOException {
        this.b.c();
        try {
            try {
                this.a.flush();
                this.b.a(true);
            } catch (IOException e) {
                throw this.b.b(e);
            }
        } catch (Throwable th) {
            this.b.a(false);
            throw th;
        }
    }

    public final String toString() {
        return "AsyncTimeout.sink(" + this.a + ")";
    }
}
