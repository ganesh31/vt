package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.util.Random;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: classes2.dex */
final class bU {
    private static /* synthetic */ boolean j = !bU.class.desiredAssertionStatus();
    final cq a;
    boolean b;
    final cb c = new cb();
    final bV d = new bV(this);
    boolean e;
    private boolean f;
    private Random g;
    private byte[] h;
    private byte[] i;

    bU(cq cqVar, Random random) {
        if (cqVar == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.f = true;
        this.a = cqVar;
        this.g = random;
        this.h = new byte[4];
        this.i = new byte[8192];
    }

    final void a(int i, long j2, boolean z, boolean z2) throws IOException {
        if (!j && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.b) {
            throw new IOException("closed");
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= 128;
        }
        this.a.h(i);
        int i2 = this.f ? 128 : 0;
        if (j2 <= 125) {
            this.a.h(i2 | ((int) j2));
        } else if (j2 <= 65535) {
            this.a.h(i2 | 126);
            this.a.g((int) j2);
        } else {
            this.a.h(i2 | WorkQueueKt.MASK);
            this.a.j(j2);
        }
        if (this.f) {
            this.g.nextBytes(this.h);
            this.a.c(this.h);
            long j3 = 0;
            while (j3 < j2) {
                int iA = this.c.a(this.i, 0, (int) Math.min(j2, this.i.length));
                if (iA == -1) {
                    throw new AssertionError();
                }
                long j4 = iA;
                C1099k.a(this.i, j4, this.h, j3);
                this.a.c(this.i, 0, iA);
                j3 += j4;
            }
        } else {
            this.a.a(this.c, j2);
        }
        this.a.c();
    }

    final void a(int i, cc ccVar) throws IOException {
        if (!j && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (this.b) {
            throw new IOException("closed");
        }
        int iG = ccVar.g();
        if (iG > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.a.h(i | 128);
        if (this.f) {
            this.a.h(iG | 128);
            this.g.nextBytes(this.h);
            this.a.c(this.h);
            byte[] bArrH = ccVar.h();
            C1099k.a(bArrH, bArrH.length, this.h, 0L);
            this.a.c(bArrH);
        } else {
            this.a.h(iG);
            this.a.b(ccVar);
        }
        this.a.flush();
    }

    final void a(cc ccVar) {
        synchronized (this) {
            a(9, ccVar);
        }
    }
}
