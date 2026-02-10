package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
final class cl implements cq {
    private cb a = new cb();
    private cq b;
    private boolean c;

    cl(cq cqVar) {
        if (cqVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.b = cqVar;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return this.b.a();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(cbVar, j);
        s();
    }

    @Override // com.sumit1334.websocket.repack.cq, com.sumit1334.websocket.repack.cr
    public final cb b() {
        return this.a;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq b(cc ccVar) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(ccVar);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq b(String str) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(str);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq c() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long j = this.a.b;
        if (j > 0) {
            this.b.a(this.a, j);
        }
        return this;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq c(byte[] bArr) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.c(bArr);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq c(byte[] bArr, int i, int i2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(bArr, 0, i2);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.c) {
            return;
        }
        Throwable th = null;
        try {
            if (this.a.b > 0) {
                this.b.a(this.a, this.a.b);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.b.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.c = true;
        if (th != null) {
            cu.a(th);
        }
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq f(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.f(i);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final void flush() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b > 0) {
            cq cqVar = this.b;
            cb cbVar = this.a;
            cqVar.a(cbVar, cbVar.b);
        }
        this.b.flush();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq g(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.g(i);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq h(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.h(i);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq i(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.i(j);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq j(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.j(j);
        return s();
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cq s() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jE = this.a.e();
        if (jE > 0) {
            this.b.a(this.a, jE);
        }
        return this;
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }
}
