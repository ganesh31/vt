package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.List;

/* renamed from: com.sumit1334.websocket.repack.bj, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1074bj {
    static final /* synthetic */ boolean k = !C1074bj.class.desiredAssertionStatus();
    long b;
    final int c;
    final aR d;
    List e;
    final C1076bl f;
    final C1075bk g;
    long a = 0;
    final C1077bm h = new C1077bm(this);
    final C1077bm i = new C1077bm(this);
    aJ j = null;

    C1074bj(int i, aR aRVar, boolean z, boolean z2, List list) {
        if (aRVar == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.c = i;
        this.d = aRVar;
        this.b = aRVar.n.b();
        this.f = new C1076bl(this, aRVar.m.b());
        this.g = new C1075bk(this);
        this.f.b = z2;
        this.g.b = z;
    }

    private boolean d(aJ aJVar) {
        if (!k && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.j != null) {
                return false;
            }
            if (this.f.b && this.g.b) {
                return false;
            }
            this.j = aJVar;
            notifyAll();
            this.d.b(this.c);
            return true;
        }
    }

    final void a(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void a(aJ aJVar) {
        if (d(aJVar)) {
            this.d.b(this.c, aJVar);
        }
    }

    public final synchronized boolean a() {
        if (this.j != null) {
            return false;
        }
        if ((this.f.b || this.f.a) && (this.g.b || this.g.a)) {
            if (this.e != null) {
                return false;
            }
        }
        return true;
    }

    public final void b(aJ aJVar) {
        if (d(aJVar)) {
            this.d.a(this.c, aJVar);
        }
    }

    public final boolean b() {
        return this.d.b == ((this.c & 1) == 1);
    }

    public final synchronized List c() {
        this.h.c();
        while (this.e == null && this.j == null) {
            try {
                h();
            } catch (Throwable th) {
                this.h.b();
                throw th;
            }
        }
        this.h.b();
        if (this.e == null) {
            throw new C1084bt(this.j);
        }
        return this.e;
    }

    final synchronized void c(aJ aJVar) {
        if (this.j == null) {
            this.j = aJVar;
            notifyAll();
        }
    }

    public final cq d() {
        synchronized (this) {
            if (this.e == null && !b()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.g;
    }

    final void e() {
        boolean zA;
        if (!k && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.f.b = true;
            zA = a();
            notifyAll();
        }
        if (zA) {
            return;
        }
        this.d.b(this.c);
    }

    final void f() {
        boolean z;
        boolean zA;
        if (!k && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.f.b && this.f.a && (this.g.b || this.g.a);
            zA = a();
        }
        if (z) {
            a(aJ.CANCEL);
        } else {
            if (zA) {
                return;
            }
            this.d.b(this.c);
        }
    }

    final void g() throws IOException {
        if (this.g.a) {
            throw new IOException("stream closed");
        }
        if (this.g.b) {
            throw new IOException("stream finished");
        }
        if (this.j != null) {
            throw new C1084bt(this.j);
        }
    }

    final void h() throws InterruptedException, InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }
}
