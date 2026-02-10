package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
final class cj implements cr {
    private /* synthetic */ cs a;
    private /* synthetic */ InputStream b;

    cj(cs csVar, InputStream inputStream) {
        this.a = csVar;
        this.b = inputStream;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.a;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return 0L;
        }
        try {
            this.a.f_();
            cn cnVarE = cbVar.e(1);
            int i = this.b.read(cnVarE.a, cnVarE.c, (int) Math.min(j, 8192 - cnVarE.c));
            if (i == -1) {
                return -1L;
            }
            cnVarE.c += i;
            long j2 = i;
            cbVar.b += j2;
            return j2;
        } catch (AssertionError e) {
            if (ch.a(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    public final String toString() {
        return "source(" + this.b + ")";
    }
}
