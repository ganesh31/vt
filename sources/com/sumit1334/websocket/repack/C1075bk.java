package com.sumit1334.websocket.repack;

import com.google.appinventor.components.runtime.repackaged.org.json.zip.JSONzip;

/* renamed from: com.sumit1334.websocket.repack.bk, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1075bk implements cq {
    private static /* synthetic */ boolean d = !C1074bj.class.desiredAssertionStatus();
    boolean a;
    boolean b;
    private final cb c = new cb();
    private /* synthetic */ C1074bj e;

    C1075bk(C1074bj c1074bj) {
        this.e = c1074bj;
    }

    private void a(boolean z) {
        long jMin;
        synchronized (this.e) {
            this.e.i.c();
            while (this.e.b <= 0 && !this.b && !this.a && this.e.j == null) {
                try {
                    this.e.h();
                } finally {
                }
            }
            this.e.i.b();
            this.e.g();
            jMin = Math.min(this.e.b, this.c.b);
            this.e.b -= jMin;
        }
        this.e.i.c();
        try {
            this.e.d.a(this.e.c, z && jMin == this.c.b, this.c, jMin);
        } finally {
        }
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return this.e.i;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) {
        if (!d && Thread.holdsLock(this.e)) {
            throw new AssertionError();
        }
        this.c.a(cbVar, j);
        while (this.c.b >= JSONzip.int14) {
            a(false);
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!d && Thread.holdsLock(this.e)) {
            throw new AssertionError();
        }
        synchronized (this.e) {
            if (this.a) {
                return;
            }
            if (!this.e.g.b) {
                if (this.c.b > 0) {
                    while (this.c.b > 0) {
                        a(true);
                    }
                } else {
                    this.e.d.a(this.e.c, true, (cb) null, 0L);
                }
            }
            synchronized (this.e) {
                this.a = true;
            }
            this.e.d.p.b();
            this.e.f();
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final void flush() {
        if (!d && Thread.holdsLock(this.e)) {
            throw new AssertionError();
        }
        synchronized (this.e) {
            this.e.g();
        }
        while (this.c.b > 0) {
            a(false);
            this.e.d.p.b();
        }
    }
}
