package com.sumit1334.websocket.repack;

import java.io.EOFException;

/* loaded from: classes2.dex */
final class cm implements cr {
    private cb a = new cb();
    private cr b;
    private boolean c;

    cm(cr crVar) {
        if (crVar == null) {
            throw new NullPointerException("source == null");
        }
        this.b = crVar;
    }

    private long a(byte b, long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jA = this.a.a(b, j);
            if (jA != -1) {
                return jA;
            }
            long j2 = this.a.b;
            if (this.b.a_(this.a, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, j2);
        }
    }

    private boolean b(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (this.a.b < j) {
            if (this.b.a_(this.a, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final int a(byte[] bArr, int i, int i2) {
        long j = i2;
        cu.a(bArr.length, i, j);
        if (this.a.b == 0 && this.b.a_(this.a, 8192L) == -1) {
            return -1;
        }
        return this.a.a(bArr, i, (int) Math.min(j, this.a.b));
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cs a() {
        return this.b.a();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void a(long j) throws EOFException {
        if (!b(j)) {
            throw new EOFException();
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void a(byte[] bArr) throws EOFException {
        try {
            a(bArr.length);
            this.a.a(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.a.b > 0) {
                cb cbVar = this.a;
                int iA = cbVar.a(bArr, i, (int) cbVar.b);
                if (iA == -1) {
                    throw new AssertionError();
                }
                i += iA;
            }
            throw e;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long a_(cb cbVar, long j) {
        if (cbVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b == 0 && this.b.a_(this.a, 8192L) == -1) {
            return -1L;
        }
        return this.a.a_(cbVar, Math.min(j, this.a.b));
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cb b() {
        return this.a;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void b(cb cbVar, long j) throws EOFException {
        try {
            a(j);
            this.a.b(cbVar, j);
        } catch (EOFException e) {
            cbVar.a(this.a);
            throw e;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final cc c(long j) throws EOFException {
        a(j);
        return this.a.c(j);
    }

    @Override // com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        this.a.q();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final boolean d() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.d() && this.b.a_(this.a, 8192L) == -1;
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final byte[] e(long j) throws EOFException {
        a(j);
        return this.a.e(j);
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final byte f() throws EOFException {
        a(1L);
        return this.a.f();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final void f(long j) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.a.b == 0 && this.b.a_(this.a, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.b);
            this.a.f(jMin);
            j -= jMin;
        }
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final short g() throws EOFException {
        a(2L);
        return this.a.g();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final int h() throws EOFException {
        a(4L);
        return this.a.h();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long i() throws EOFException {
        a(8L);
        return this.a.i();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final short j() throws EOFException {
        a(2L);
        return cu.a(this.a.g());
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final int k() throws EOFException {
        a(4L);
        return cu.a(this.a.h());
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long l() throws EOFException {
        byte b;
        a(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!b(i2)) {
                break;
            }
            b = this.a.b(i);
            if ((b < 48 || b > 57) && ((b < 97 || b > 102) && (b < 65 || b > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(b)));
        }
        return this.a.l();
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final String o() throws EOFException {
        long jA = a((byte) 10, 0L);
        if (jA != -1) {
            return this.a.d(jA);
        }
        cb cbVar = new cb();
        cb cbVar2 = this.a;
        cbVar2.a(cbVar, 0L, Math.min(32L, cbVar2.b));
        throw new EOFException("\\n not found: size=" + this.a.b + " content=" + cbVar.m().e() + "…");
    }

    @Override // com.sumit1334.websocket.repack.cr
    public final long r() {
        return a((byte) 0, 0L);
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }
}
