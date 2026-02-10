package com.sumit1334.websocket.repack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sumit1334.websocket.repack.x, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1112x {
    private ExecutorService c;
    private int a = 64;
    private int b = 5;
    private final Deque d = new ArrayDeque();
    private final Deque e = new ArrayDeque();
    private final Deque f = new ArrayDeque();

    private synchronized ExecutorService a() {
        if (this.c == null) {
            this.c = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C1039ab.a("OkHttp Dispatcher", false));
        }
        return this.c;
    }

    private void b() {
        if (this.e.size() < this.a && !this.d.isEmpty()) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                N n = (N) it.next();
                if (c(n) < this.b) {
                    it.remove();
                    this.e.add(n);
                    a().execute(n);
                }
                if (this.e.size() >= this.a) {
                    return;
                }
            }
        }
    }

    private synchronized int c() {
        return this.e.size() + this.f.size();
    }

    private int c(N n) {
        Iterator it = this.e.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((N) it.next()).a().equals(n.a())) {
                i++;
            }
        }
        return i;
    }

    final synchronized void a(N n) {
        if (this.e.size() >= this.a || c(n) >= this.b) {
            this.d.add(n);
        } else {
            this.e.add(n);
            a().execute(n);
        }
    }

    final void b(N n) {
        Deque deque = this.e;
        synchronized (this) {
            if (!deque.remove(n)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            b();
            c();
        }
    }
}
