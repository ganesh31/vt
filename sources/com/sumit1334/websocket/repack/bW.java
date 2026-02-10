package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class bW extends cs {
    private static final long a = TimeUnit.SECONDS.toMillis(60);
    private static final long c = TimeUnit.MILLISECONDS.toNanos(a);
    private static bW d;
    private boolean e;
    private bW f;
    private long g;

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:17:0x003c, B:18:0x0041, B:20:0x0045, B:23:0x004f, B:24:0x0052, B:26:0x005c, B:16:0x0036, B:31:0x0063, B:32:0x0068), top: B:38:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static synchronized void a(com.sumit1334.websocket.repack.bW r6, long r7, boolean r9) {
        /*
            java.lang.Class<com.sumit1334.websocket.repack.bW> r0 = com.sumit1334.websocket.repack.bW.class
            monitor-enter(r0)
            com.sumit1334.websocket.repack.bW r1 = com.sumit1334.websocket.repack.bW.d     // Catch: java.lang.Throwable -> L69
            if (r1 != 0) goto L16
            com.sumit1334.websocket.repack.bW r1 = new com.sumit1334.websocket.repack.bW     // Catch: java.lang.Throwable -> L69
            r1.<init>()     // Catch: java.lang.Throwable -> L69
            com.sumit1334.websocket.repack.bW.d = r1     // Catch: java.lang.Throwable -> L69
            com.sumit1334.websocket.repack.bZ r1 = new com.sumit1334.websocket.repack.bZ     // Catch: java.lang.Throwable -> L69
            r1.<init>()     // Catch: java.lang.Throwable -> L69
            r1.start()     // Catch: java.lang.Throwable -> L69
        L16:
            long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L69
            r3 = 0
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L2f
            if (r9 == 0) goto L2f
            long r3 = r6.c_()     // Catch: java.lang.Throwable -> L69
            long r3 = r3 - r1
            long r7 = java.lang.Math.min(r7, r3)     // Catch: java.lang.Throwable -> L69
        L2b:
            long r7 = r7 + r1
            r6.g = r7     // Catch: java.lang.Throwable -> L69
            goto L3c
        L2f:
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            goto L2b
        L34:
            if (r9 == 0) goto L63
            long r7 = r6.c_()     // Catch: java.lang.Throwable -> L69
            r6.g = r7     // Catch: java.lang.Throwable -> L69
        L3c:
            long r7 = r6.g     // Catch: java.lang.Throwable -> L69
            long r7 = r7 - r1
            com.sumit1334.websocket.repack.bW r9 = com.sumit1334.websocket.repack.bW.d     // Catch: java.lang.Throwable -> L69
        L41:
            com.sumit1334.websocket.repack.bW r3 = r9.f     // Catch: java.lang.Throwable -> L69
            if (r3 == 0) goto L52
            com.sumit1334.websocket.repack.bW r3 = r9.f     // Catch: java.lang.Throwable -> L69
            long r3 = r3.g     // Catch: java.lang.Throwable -> L69
            long r3 = r3 - r1
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 >= 0) goto L4f
            goto L52
        L4f:
            com.sumit1334.websocket.repack.bW r9 = r9.f     // Catch: java.lang.Throwable -> L69
            goto L41
        L52:
            com.sumit1334.websocket.repack.bW r7 = r9.f     // Catch: java.lang.Throwable -> L69
            r6.f = r7     // Catch: java.lang.Throwable -> L69
            r9.f = r6     // Catch: java.lang.Throwable -> L69
            com.sumit1334.websocket.repack.bW r6 = com.sumit1334.websocket.repack.bW.d     // Catch: java.lang.Throwable -> L69
            if (r9 != r6) goto L61
            r0.notify()     // Catch: java.lang.Throwable -> L69
            monitor-exit(r0)
            return
        L61:
            monitor-exit(r0)
            return
        L63:
            java.lang.AssertionError r6 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L69
            r6.<init>()     // Catch: java.lang.Throwable -> L69
            throw r6     // Catch: java.lang.Throwable -> L69
        L69:
            r6 = move-exception
            monitor-exit(r0)
            goto L6d
        L6c:
            throw r6
        L6d:
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.bW.a(com.sumit1334.websocket.repack.bW, long, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000b, code lost:
    
        r1.f = r3.f;
        r3.f = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        r3 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static synchronized boolean a(com.sumit1334.websocket.repack.bW r3) {
        /*
            java.lang.Class<com.sumit1334.websocket.repack.bW> r0 = com.sumit1334.websocket.repack.bW.class
            monitor-enter(r0)
            com.sumit1334.websocket.repack.bW r1 = com.sumit1334.websocket.repack.bW.d     // Catch: java.lang.Throwable -> L1a
        L5:
            if (r1 == 0) goto L18
            com.sumit1334.websocket.repack.bW r2 = r1.f     // Catch: java.lang.Throwable -> L1a
            if (r2 != r3) goto L15
            com.sumit1334.websocket.repack.bW r2 = r3.f     // Catch: java.lang.Throwable -> L1a
            r1.f = r2     // Catch: java.lang.Throwable -> L1a
            r1 = 0
            r3.f = r1     // Catch: java.lang.Throwable -> L1a
            r3 = 0
        L13:
            monitor-exit(r0)
            return r3
        L15:
            com.sumit1334.websocket.repack.bW r1 = r1.f     // Catch: java.lang.Throwable -> L1a
            goto L5
        L18:
            r3 = 1
            goto L13
        L1a:
            r3 = move-exception
            monitor-exit(r0)
            goto L1e
        L1d:
            throw r3
        L1e:
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.bW.a(com.sumit1334.websocket.repack.bW):boolean");
    }

    static bW e() throws InterruptedException {
        bW bWVar = d.f;
        long jNanoTime = System.nanoTime();
        if (bWVar == null) {
            bW.class.wait(a);
            if (d.f != null || System.nanoTime() - jNanoTime < c) {
                return null;
            }
            return d;
        }
        long j = bWVar.g - jNanoTime;
        if (j > 0) {
            long j2 = j / 1000000;
            bW.class.wait(j2, (int) (j - (1000000 * j2)));
            return null;
        }
        d.f = bWVar.f;
        bWVar.f = null;
        return bWVar;
    }

    static /* synthetic */ bW g() {
        d = null;
        return null;
    }

    protected IOException a(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    protected void a() {
    }

    final void a(boolean z) throws IOException {
        if (d() && z) {
            throw a((IOException) null);
        }
    }

    final IOException b(IOException iOException) {
        return !d() ? iOException : a(iOException);
    }

    public final void c() {
        if (this.e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jA_ = a_();
        boolean zB_ = b_();
        if (jA_ != 0 || zB_) {
            this.e = true;
            a(this, jA_, zB_);
        }
    }

    public final boolean d() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return a(this);
    }
}
