package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
final class bQ implements Runnable {
    private /* synthetic */ bJ a;

    private bQ(bJ bJVar) {
        this.a = bJVar;
    }

    /* synthetic */ bQ(bJ bJVar, byte b) {
        this(bJVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        bJ.a(this.a);
    }
}
