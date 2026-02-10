package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sumit1334.websocket.repack.ae, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1042ae implements cr {
    private boolean a;
    private /* synthetic */ cr b;
    private /* synthetic */ cq c;

    C1042ae(cr crVar, cq cqVar) {
        this.b = crVar;
        this.c = cqVar;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.b.a();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws IOException {
        try {
            long jA_ = this.b.a_(cbVar, j);
            if (jA_ != -1) {
                cbVar.a(this.c.b(), cbVar.b - jA_, jA_);
                this.c.s();
                return jA_;
            }
            if (!this.a) {
                this.a = true;
                this.c.close();
            }
            return -1L;
        } catch (IOException e) {
            if (!this.a) {
                this.a = true;
            }
            throw e;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.a && !C1039ab.a((cr) this, TimeUnit.MILLISECONDS)) {
            this.a = true;
        }
        this.b.close();
    }
}
