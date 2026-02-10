package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.b, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC1064b implements Runnable {
    private /* synthetic */ S a;
    private /* synthetic */ C1037a b;

    RunnableC1064b(C1037a c1037a, S s) {
        this.b = c1037a;
        this.a = s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.Connected(this.a.toString());
    }
}
