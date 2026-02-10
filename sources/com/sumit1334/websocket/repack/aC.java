package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
abstract class aC implements cr {
    protected boolean a;
    private ce b;
    private /* synthetic */ aB c;

    private aC(aB aBVar) {
        this.c = aBVar;
        this.b = new ce(this.c.c.a());
    }

    /* synthetic */ aC(aB aBVar, byte b) {
        this(aBVar);
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.b;
    }

    protected final void a(boolean z) throws IOException {
        if (this.c.e == 6) {
            return;
        }
        if (this.c.e != 5) {
            throw new IllegalStateException("state: " + this.c.e);
        }
        aB.a(this.b);
        this.c.e = 6;
        if (this.c.b != null) {
            this.c.b.a(!z, this.c);
        }
    }
}
