package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.d, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC1092d implements Runnable {
    private /* synthetic */ String a;
    private /* synthetic */ C1037a b;

    RunnableC1092d(C1037a c1037a, String str) {
        this.b = c1037a;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.Disconnected(this.a);
    }
}
