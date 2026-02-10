package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class bY implements cr {
    private /* synthetic */ cr a;
    private /* synthetic */ bW b;

    bY(bW bWVar, cr crVar) {
        this.b = bWVar;
        this.a = crVar;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.b;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws IOException {
        this.b.c();
        try {
            try {
                long jA_ = this.a.a_(cbVar, j);
                this.b.a(true);
                return jA_;
            } catch (IOException e) {
                throw this.b.b(e);
            }
        } catch (Throwable th) {
            this.b.a(false);
            throw th;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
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

    public final String toString() {
        return "AsyncTimeout.source(" + this.a + ")";
    }
}
