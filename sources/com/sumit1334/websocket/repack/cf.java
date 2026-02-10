package com.sumit1334.websocket.repack;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes2.dex */
public final class cf implements cr {
    private final cr b;
    private final Inflater c;
    private final cg d;
    private int a = 0;
    private final CRC32 e = new CRC32();

    public cf(cr crVar) {
        if (crVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.c = new Inflater(true);
        cr crVarA = ch.a(crVar);
        this.b = crVarA;
        this.d = new cg(crVarA, this.c);
    }

    private void a(cb cbVar, long j, long j2) {
        cn cnVar = cbVar.a;
        while (j >= cnVar.c - cnVar.b) {
            j -= cnVar.c - cnVar.b;
            cnVar = cnVar.f;
        }
        while (j2 > 0) {
            int iMin = (int) Math.min(cnVar.c - r6, j2);
            this.e.update(cnVar.a, (int) (cnVar.b + j), iMin);
            j2 -= iMin;
            cnVar = cnVar.f;
            j = 0;
        }
    }

    private static void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.b.a();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) throws DataFormatException, IOException {
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.a == 0) {
            this.b.a(10L);
            byte b = this.b.b().b(3L);
            boolean z = ((b >> 1) & 1) == 1;
            if (z) {
                a(this.b.b(), 0L, 10L);
            }
            a("ID1ID2", 8075, this.b.g());
            this.b.f(8L);
            if (((b >> 2) & 1) == 1) {
                this.b.a(2L);
                if (z) {
                    a(this.b.b(), 0L, 2L);
                }
                long j3 = this.b.b().j();
                this.b.a(j3);
                if (z) {
                    j2 = j3;
                    a(this.b.b(), 0L, j3);
                } else {
                    j2 = j3;
                }
                this.b.f(j2);
            }
            if (((b >> 3) & 1) == 1) {
                long jR = this.b.r();
                if (jR == -1) {
                    throw new EOFException();
                }
                if (z) {
                    a(this.b.b(), 0L, jR + 1);
                }
                this.b.f(jR + 1);
            }
            if (((b >> 4) & 1) == 1) {
                long jR2 = this.b.r();
                if (jR2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    a(this.b.b(), 0L, jR2 + 1);
                }
                this.b.f(jR2 + 1);
            }
            if (z) {
                a("FHCRC", this.b.j(), (short) this.e.getValue());
                this.e.reset();
            }
            this.a = 1;
        }
        if (this.a == 1) {
            long j4 = cbVar.b;
            long jA_ = this.d.a_(cbVar, j);
            if (jA_ != -1) {
                a(cbVar, j4, jA_);
                return jA_;
            }
            this.a = 2;
        }
        if (this.a == 2) {
            a("CRC", this.b.k(), (int) this.e.getValue());
            a("ISIZE", this.b.k(), (int) this.c.getBytesWritten());
            this.a = 3;
            if (!this.b.d()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }
}
