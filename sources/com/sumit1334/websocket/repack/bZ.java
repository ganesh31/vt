package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
final class bZ extends Thread {
    public bZ() {
        super("Okio Watchdog");
        setDaemon(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0017, code lost:
    
        r1.a();
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r3 = this;
        L0:
            java.lang.Class<com.sumit1334.websocket.repack.bW> r0 = com.sumit1334.websocket.repack.bW.class
            monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
            com.sumit1334.websocket.repack.bW r1 = com.sumit1334.websocket.repack.bW.e()     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            goto L0
        Lb:
            com.sumit1334.websocket.repack.bW r2 = com.sumit1334.websocket.repack.bW.f()     // Catch: java.lang.Throwable -> L1b
            if (r1 != r2) goto L16
            com.sumit1334.websocket.repack.bW.g()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            return
        L16:
            monitor-exit(r0)     // Catch: java.lang.InterruptedException -> L0
            r1.a()     // Catch: java.lang.InterruptedException -> L0
            goto L0
        L1b:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.InterruptedException -> L0
            goto L1f
        L1e:
            throw r1
        L1f:
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.bZ.run():void");
    }
}
