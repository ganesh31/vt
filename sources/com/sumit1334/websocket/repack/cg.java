package com.sumit1334.websocket.repack;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes2.dex */
public final class cg implements cr {
    private final cr a;
    private final Inflater b;
    private int c;
    private boolean d;

    cg(cr crVar, Inflater inflater) {
        if (crVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = crVar;
        this.b = inflater;
    }

    private void c() {
        int i = this.c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.b.getRemaining();
        this.c -= remaining;
        this.a.f(remaining);
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.a.a();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws DataFormatException, IOException {
        boolean z;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            z = false;
            if (this.b.needsInput()) {
                c();
                if (this.b.getRemaining() != 0) {
                    throw new IllegalStateException("?");
                }
                if (this.a.d()) {
                    z = true;
                } else {
                    cn cnVar = this.a.b().a;
                    this.c = cnVar.c - cnVar.b;
                    this.b.setInput(cnVar.a, cnVar.b, this.c);
                }
            }
            try {
                cn cnVarE = cbVar.e(1);
                int iInflate = this.b.inflate(cnVarE.a, cnVarE.c, 8192 - cnVarE.c);
                if (iInflate > 0) {
                    cnVarE.c += iInflate;
                    long j2 = iInflate;
                    cbVar.b += j2;
                    return j2;
                }
                if (!this.b.finished() && !this.b.needsDictionary()) {
                }
                c();
                if (cnVarE.b != cnVarE.c) {
                    return -1L;
                }
                cbVar.a = cnVarE.a();
                co.a(cnVarE);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!z);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }
}
