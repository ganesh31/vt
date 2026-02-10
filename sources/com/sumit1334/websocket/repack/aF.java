package com.sumit1334.websocket.repack;

import java.net.ProtocolException;

/* loaded from: classes2.dex */
final class aF implements cq {
    private final ce a;
    private boolean b;
    private long c;
    private /* synthetic */ aB d;

    aF(aB aBVar, long j) {
        this.d = aBVar;
        this.a = new ce(this.d.d.a());
        this.c = j;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return this.a;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) throws ProtocolException {
        if (this.b) {
            throw new IllegalStateException("closed");
        }
        C1039ab.a(cbVar.b, j);
        if (j <= this.c) {
            this.d.d.a(cbVar, j);
            this.c -= j;
        } else {
            throw new ProtocolException("expected " + this.c + " bytes but received " + j);
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws ProtocolException {
        if (this.b) {
            return;
        }
        this.b = true;
        if (this.c > 0) {
            throw new ProtocolException("unexpected end of stream");
        }
        aB.a(this.a);
        this.d.e = 3;
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final void flush() {
        if (this.b) {
            return;
        }
        this.d.d.flush();
    }
}
