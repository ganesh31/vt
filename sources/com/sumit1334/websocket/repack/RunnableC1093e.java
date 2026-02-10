package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.e, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC1093e implements Runnable {
    private /* synthetic */ Throwable a;
    private /* synthetic */ C1037a b;

    RunnableC1093e(C1037a c1037a, Throwable th) {
        this.b = c1037a;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.ErrorOccurred(this.a.getMessage());
    }
}
