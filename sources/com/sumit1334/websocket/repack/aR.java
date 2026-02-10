package com.sumit1334.websocket.repack;

import androidx.core.internal.view.SupportMenu;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class aR implements Closeable {
    final boolean b;
    final AbstractC1065ba c;
    final String e;
    int f;
    int g;
    boolean h;
    final ExecutorService i;
    final InterfaceC1081bq j;
    long l;
    final C1078bn p;
    private Socket r;
    private C1067bc s;
    private static /* synthetic */ boolean t = !aR.class.desiredAssertionStatus();
    static final ExecutorService a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C1039ab.a("OkHttp FramedConnection", true));
    final Map d = new LinkedHashMap();
    long k = 0;
    C1083bs m = new C1083bs();
    final C1083bs n = new C1083bs();
    boolean o = false;
    final Set q = new LinkedHashSet();

    aR(aZ aZVar) {
        this.j = aZVar.f;
        this.b = aZVar.g;
        this.c = aZVar.e;
        this.g = aZVar.g ? 1 : 2;
        if (aZVar.g) {
            this.g += 2;
        }
        if (aZVar.g) {
            this.m.a(7, 16777216);
        }
        this.e = aZVar.b;
        this.i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C1039ab.a(C1039ab.a("OkHttp %s Push Observer", this.e), true));
        this.n.a(7, SupportMenu.USER_MASK);
        this.n.a(5, 16384);
        this.l = this.n.b();
        this.r = aZVar.a;
        this.p = new C1078bn(aZVar.d, this.b);
        this.s = new C1067bc(this, new C1071bg(aZVar.c, this.b));
    }

    private void a(aJ aJVar) {
        synchronized (this.p) {
            synchronized (this) {
                if (this.h) {
                    return;
                }
                this.h = true;
                this.p.a(this.f, aJVar, C1039ab.a);
            }
        }
    }

    static boolean c(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public final synchronized int a() {
        C1083bs c1083bs = this.n;
        if ((c1083bs.a & 16) == 0) {
            return Integer.MAX_VALUE;
        }
        return c1083bs.b[4];
    }

    final synchronized C1074bj a(int i) {
        return (C1074bj) this.d.get(Integer.valueOf(i));
    }

    final C1074bj a(List list, boolean z) {
        int i;
        C1074bj c1074bj;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.p) {
            synchronized (this) {
                if (this.h) {
                    throw new aI();
                }
                i = this.g;
                this.g += 2;
                c1074bj = new C1074bj(i, this, z3, false, list);
                z2 = !z || this.l == 0 || c1074bj.b == 0;
                if (c1074bj.a()) {
                    this.d.put(Integer.valueOf(i), c1074bj);
                }
            }
            this.p.a(z3, i, list);
        }
        if (z2) {
            this.p.b();
        }
        return c1074bj;
    }

    final void a(int i, long j) {
        a.execute(new aT(this, "OkHttp Window Update %s stream %d", new Object[]{this.e, Integer.valueOf(i)}, i, j));
    }

    final void a(int i, aJ aJVar) {
        a.execute(new aS(this, "OkHttp %s stream %d", new Object[]{this.e, Integer.valueOf(i)}, i, aJVar));
    }

    public final void a(int i, boolean z, cb cbVar, long j) {
        int iMin;
        long j2;
        if (j == 0) {
            this.p.a(z, i, cbVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.l <= 0) {
                    try {
                        if (!this.d.containsKey(Integer.valueOf(i))) {
                            throw new IOException("stream closed");
                        }
                        wait();
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j, this.l), this.p.a);
                j2 = iMin;
                this.l -= j2;
            }
            j -= j2;
            this.p.a(z && j == 0, i, cbVar, iMin);
        }
    }

    final void a(aJ aJVar, aJ aJVar2) throws IOException {
        if (!t && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        C1074bj[] c1074bjArr = null;
        try {
            a(aJVar);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            if (!this.d.isEmpty()) {
                c1074bjArr = (C1074bj[]) this.d.values().toArray(new C1074bj[this.d.size()]);
                this.d.clear();
            }
        }
        if (c1074bjArr != null) {
            for (C1074bj c1074bj : c1074bjArr) {
                try {
                    c1074bj.a(aJVar2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        try {
            this.p.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.r.close();
        } catch (IOException e4) {
            e = e4;
        }
        if (e != null) {
            throw e;
        }
    }

    final void a(boolean z, int i, int i2, C1046ai c1046ai) {
        synchronized (this.p) {
            this.p.a(z, i, i2);
        }
    }

    final synchronized C1074bj b(int i) {
        C1074bj c1074bj;
        c1074bj = (C1074bj) this.d.remove(Integer.valueOf(i));
        notifyAll();
        return c1074bj;
    }

    public final void b() {
        this.p.a();
        this.p.b(this.m);
        if (this.m.b() != 65535) {
            this.p.a(0, r0 - SupportMenu.USER_MASK);
        }
        new Thread(this.s).start();
    }

    final void b(int i, aJ aJVar) {
        this.p.a(i, aJVar);
    }

    public final synchronized boolean c() {
        return this.h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        a(aJ.NO_ERROR, aJ.CANCEL);
    }
}
