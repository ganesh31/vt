package com.sumit1334.websocket.repack;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
final class aG extends aC {
    private long b;
    private /* synthetic */ aB c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aG(aB aBVar, long j) {
        super(aBVar, (byte) 0);
        this.c = aBVar;
        this.b = j;
        if (j == 0) {
            a(true);
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws ProtocolException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.a) {
            throw new IllegalStateException("closed");
        }
        if (this.b == 0) {
            return -1L;
        }
        long jA_ = this.c.c.a_(cbVar, Math.min(this.b, j));
        if (jA_ == -1) {
            a(false);
            throw new ProtocolException("unexpected end of stream");
        }
        long j2 = this.b - jA_;
        this.b = j2;
        if (j2 == 0) {
            a(true);
        }
        return jA_;
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        if (this.b != 0 && !C1039ab.a((cr) this, TimeUnit.MILLISECONDS)) {
            a(false);
        }
        this.a = true;
    }
}
