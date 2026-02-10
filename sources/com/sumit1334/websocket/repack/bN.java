package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class bN extends bR {
    private final C1051an c;

    bN(C1051an c1051an) {
        super(c1051an.b().g, c1051an.b().h);
        this.c = c1051an;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C1051an c1051an = this.c;
        c1051an.a(true, c1051an.a());
    }
}
