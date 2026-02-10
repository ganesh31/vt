package com.sumit1334.websocket.repack;

import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
final class aE extends aC {
    private final D b;
    private long c;
    private boolean d;
    private /* synthetic */ aB e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aE(aB aBVar, D d) {
        super(aBVar, (byte) 0);
        this.e = aBVar;
        this.c = -1L;
        this.d = true;
        this.b = d;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws ProtocolException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.a) {
            throw new IllegalStateException("closed");
        }
        if (!this.d) {
            return -1L;
        }
        long j2 = this.c;
        if (j2 == 0 || j2 == -1) {
            if (this.c != -1) {
                this.e.c.o();
            }
            try {
                this.c = this.e.c.l();
                String strTrim = this.e.c.o().trim();
                if (this.c < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.c + strTrim + "\"");
                }
                if (this.c == 0) {
                    this.d = false;
                    C1058au.a(this.e.a.j, this.b, this.e.e());
                    a(true);
                }
                if (!this.d) {
                    return -1L;
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }
        long jA_ = this.e.c.a_(cbVar, Math.min(j, this.c));
        if (jA_ != -1) {
            this.c -= jA_;
            return jA_;
        }
        a(false);
        throw new ProtocolException("unexpected end of stream");
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        if (this.d && !C1039ab.a((cr) this, TimeUnit.MILLISECONDS)) {
            a(false);
        }
        this.a = true;
    }
}
