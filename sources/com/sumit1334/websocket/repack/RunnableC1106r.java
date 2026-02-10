package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.r, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC1106r implements Runnable {
    private /* synthetic */ C1105q a;

    RunnableC1106r(C1105q c1105q) {
        this.a = c1105q;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            long jA = this.a.a(System.nanoTime());
            if (jA == -1) {
                return;
            }
            if (jA > 0) {
                long j = jA / 1000000;
                long j2 = jA - (1000000 * j);
                synchronized (this.a) {
                    try {
                        this.a.wait(j, (int) j2);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }
}
