package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* renamed from: com.sumit1334.websocket.repack.bm, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1077bm extends bW {
    private /* synthetic */ C1074bj a;

    C1077bm(C1074bj c1074bj) {
        this.a = c1074bj;
    }

    @Override // com.sumit1334.websocket.repack.bW
    public final IOException a(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // com.sumit1334.websocket.repack.bW
    public final void a() {
        this.a.b(aJ.CANCEL);
    }

    public final void b() {
        if (d()) {
            throw a((IOException) null);
        }
    }
}
