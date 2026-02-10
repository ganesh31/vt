package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.aa, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC1038aa implements Runnable {
    private String a;

    public AbstractRunnableC1038aa(String str, Object... objArr) {
        this.a = C1039ab.a(str, objArr);
    }

    protected abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
