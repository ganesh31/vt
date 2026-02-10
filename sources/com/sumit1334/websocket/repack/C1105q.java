package com.sumit1334.websocket.repack;

import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sumit1334.websocket.repack.q, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1105q {
    final Runnable b;
    final Deque c;
    final C1046ai d;
    boolean e;
    private final long g;
    static final /* synthetic */ boolean f = !C1105q.class.desiredAssertionStatus();
    static final Executor a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C1039ab.a("OkHttp ConnectionPool", true));

    public C1105q() {
        this(TimeUnit.MINUTES);
    }

    private C1105q(TimeUnit timeUnit) {
        this.b = new RunnableC1106r(this);
        this.c = new ArrayDeque();
        this.d = new C1046ai();
        this.g = timeUnit.toNanos(5L);
    }

    final long a(long j) {
        int size;
        synchronized (this) {
            C1048ak c1048ak = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (C1048ak c1048ak2 : this.c) {
                List list = c1048ak2.j;
                int i3 = 0;
                while (true) {
                    if (i3 >= list.size()) {
                        size = list.size();
                        break;
                    }
                    Reference reference = (Reference) list.get(i3);
                    if (reference.get() == null) {
                        bB.b().a("A connection to " + c1048ak2.a.a.a + " was leaked. Did you forget to close a response body?", ((C1052ao) reference).a);
                        list.remove(i3);
                        c1048ak2.k = true;
                        if (list.isEmpty()) {
                            c1048ak2.l = j - this.g;
                            size = 0;
                            break;
                        }
                    } else {
                        i3++;
                    }
                }
                if (size > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - c1048ak2.l;
                    if (j3 > j2) {
                        c1048ak = c1048ak2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.g && i <= 5) {
                if (i > 0) {
                    return this.g - j2;
                }
                if (i2 > 0) {
                    return this.g;
                }
                this.e = false;
                return -1L;
            }
            this.c.remove(c1048ak);
            C1039ab.a(c1048ak.c);
            return 0L;
        }
    }
}
