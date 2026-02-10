package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class bK implements Runnable {
    private /* synthetic */ bJ a;

    bK(bJ bJVar) {
        this.a = bJVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        do {
            try {
            } catch (IOException e) {
                this.a.a((Exception) e);
                return;
            }
        } while (this.a.g());
    }
}
