package com.sumit1334.websocket.repack;

import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.sumit1334.websocket.repack.bl, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1076bl implements cr {
    private static /* synthetic */ boolean f = !C1074bj.class.desiredAssertionStatus();
    boolean a;
    boolean b;
    private final cb c = new cb();
    private final cb d = new cb();
    private final long e;
    private /* synthetic */ C1074bj g;

    C1076bl(C1074bj c1074bj, long j) {
        this.g = c1074bj;
        this.e = j;
    }

    private void c() {
        this.g.h.c();
        while (this.d.b == 0 && !this.b && !this.a && this.g.j == null) {
            try {
                this.g.h();
            } finally {
                this.g.h.b();
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.g.h;
    }

    final void a(cr crVar, long j) throws EOFException {
        boolean z;
        boolean z2;
        boolean z3;
        if (!f && Thread.holdsLock(this.g)) {
            throw new AssertionError();
        }
        while (j > 0) {
            synchronized (this.g) {
                z = this.b;
                z2 = true;
                z3 = this.d.b + j > this.e;
            }
            if (z3) {
                crVar.f(j);
                this.g.b(aJ.FLOW_CONTROL_ERROR);
                return;
            }
            if (z) {
                crVar.f(j);
                return;
            }
            long jA_ = crVar.a_(this.c, j);
            if (jA_ == -1) {
                throw new EOFException();
            }
            j -= jA_;
            synchronized (this.g) {
                if (this.d.b != 0) {
                    z2 = false;
                }
                this.d.a(this.c);
                if (z2) {
                    this.g.notifyAll();
                }
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        synchronized (this.g) {
            c();
            if (this.a) {
                throw new IOException("stream closed");
            }
            if (this.g.j != null) {
                throw new C1084bt(this.g.j);
            }
            if (this.d.b == 0) {
                return -1L;
            }
            long jA_ = this.d.a_(cbVar, Math.min(j, this.d.b));
            this.g.a += jA_;
            if (this.g.a >= this.g.d.m.b() / 2) {
                this.g.d.a(this.g.c, this.g.a);
                this.g.a = 0L;
            }
            synchronized (this.g.d) {
                this.g.d.k += jA_;
                if (this.g.d.k >= this.g.d.m.b() / 2) {
                    this.g.d.a(0, this.g.d.k);
                    this.g.d.k = 0L;
                }
            }
            return jA_;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.g) {
            this.a = true;
            this.d.q();
            this.g.notifyAll();
        }
        this.g.f();
    }
}
