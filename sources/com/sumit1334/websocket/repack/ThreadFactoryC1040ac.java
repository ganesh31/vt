package com.sumit1334.websocket.repack;

import java.util.concurrent.ThreadFactory;

/* renamed from: com.sumit1334.websocket.repack.ac, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class ThreadFactoryC1040ac implements ThreadFactory {
    private /* synthetic */ String a;
    private /* synthetic */ boolean b;

    ThreadFactoryC1040ac(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.a);
        thread.setDaemon(this.b);
        return thread;
    }
}
