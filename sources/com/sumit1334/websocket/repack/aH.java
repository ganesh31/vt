package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
final class aH extends aC {
    private boolean b;
    private /* synthetic */ aB c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aH(aB aBVar) {
        super(aBVar, (byte) 0);
        this.c = aBVar;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.a) {
            throw new IllegalStateException("closed");
        }
        if (this.b) {
            return -1L;
        }
        long jA_ = this.c.c.a_(cbVar, j);
        if (jA_ != -1) {
            return jA_;
        }
        this.b = true;
        a(true);
        return -1L;
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        if (!this.b) {
            a(false);
        }
        this.a = true;
    }
}
