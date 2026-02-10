package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.c, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class RunnableC1091c implements Runnable {
    private /* synthetic */ String a;
    private /* synthetic */ C1037a b;

    RunnableC1091c(C1037a c1037a, String str) {
        this.b = c1037a;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.MessageReceived(this.a);
    }
}
