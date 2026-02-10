package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.util.logging.Level;

/* renamed from: com.sumit1334.websocket.repack.bh, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1072bh implements cr {
    int a;
    byte b;
    int c;
    int d;
    short e;
    private final cr f;

    public C1072bh(cr crVar) {
        this.f = crVar;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.f.a();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws IOException {
        int i;
        int iH;
        do {
            int i2 = this.d;
            if (i2 != 0) {
                long jA_ = this.f.a_(cbVar, Math.min(j, i2));
                if (jA_ == -1) {
                    return -1L;
                }
                this.d = (int) (this.d - jA_);
                return jA_;
            }
            this.f.f(this.e);
            this.e = (short) 0;
            if ((this.b & 4) != 0) {
                return -1L;
            }
            i = this.c;
            int iA = C1071bg.a(this.f);
            this.d = iA;
            this.a = iA;
            byte bF = this.f.f();
            this.b = this.f.f();
            if (C1071bg.a.isLoggable(Level.FINE)) {
                C1071bg.a.fine(aO.a(true, this.c, this.a, bF, this.b));
            }
            iH = this.f.h() & Integer.MAX_VALUE;
            this.c = iH;
            if (bF != 9) {
                throw aO.b("%s != TYPE_CONTINUATION", Byte.valueOf(bF));
            }
        } while (iH == i);
        throw aO.b("TYPE_CONTINUATION streamId changed", new Object[0]);
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
