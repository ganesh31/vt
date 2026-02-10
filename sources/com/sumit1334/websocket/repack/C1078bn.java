package com.sumit1334.websocket.repack;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.sumit1334.websocket.repack.bn, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1078bn implements Closeable {
    private static final Logger b = Logger.getLogger(aO.class.getName());
    int a;
    private final cq c;
    private final boolean d;
    private final cb e;
    private boolean f;
    private aN g;

    public C1078bn(cq cqVar, boolean z) {
        this.c = cqVar;
        this.d = z;
        cb cbVar = new cb();
        this.e = cbVar;
        this.g = new aN(cbVar);
        this.a = 16384;
    }

    private void a(int i, int i2, byte b2, byte b3) {
        if (b.isLoggable(Level.FINE)) {
            b.fine(aO.a(false, i, i2, b2, b3));
        }
        int i3 = this.a;
        if (i2 > i3) {
            throw aO.a("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw aO.a("reserved bit set: %s", Integer.valueOf(i));
        }
        a(this.c, i2);
        this.c.h(b2 & 255);
        this.c.h(b3 & 255);
        this.c.f(i & Integer.MAX_VALUE);
    }

    private static void a(cq cqVar, int i) {
        cqVar.h((i >>> 16) & 255);
        cqVar.h((i >>> 8) & 255);
        cqVar.h(i & 255);
    }

    private void b(int i, long j) {
        while (j > 0) {
            int iMin = (int) Math.min(this.a, j);
            long j2 = iMin;
            j -= j2;
            a(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.c.a(this.e, j2);
        }
    }

    public final synchronized void a() {
        if (this.f) {
            throw new IOException("closed");
        }
        if (this.d) {
            if (b.isLoggable(Level.FINE)) {
                b.fine(C1039ab.a(">> CONNECTION %s", aO.a.e()));
            }
            this.c.c(aO.a.h());
            this.c.flush();
        }
    }

    public final synchronized void a(int i, long j) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw aO.a("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
        a(i, 4, (byte) 8, (byte) 0);
        this.c.f((int) j);
        this.c.flush();
    }

    public final synchronized void a(int i, aJ aJVar) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (aJVar.g == -1) {
            throw new IllegalArgumentException();
        }
        a(i, 4, (byte) 3, (byte) 0);
        this.c.f(aJVar.g);
        this.c.flush();
    }

    public final synchronized void a(int i, aJ aJVar, byte[] bArr) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (aJVar.g == -1) {
            throw aO.a("errorCode.httpCode == -1", new Object[0]);
        }
        a(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.c.f(i);
        this.c.f(aJVar.g);
        if (bArr.length > 0) {
            this.c.c(bArr);
        }
        this.c.flush();
    }

    public final synchronized void a(C1083bs c1083bs) {
        if (this.f) {
            throw new IOException("closed");
        }
        int i = this.a;
        if ((c1083bs.a & 32) != 0) {
            i = c1083bs.b[5];
        }
        this.a = i;
        if (c1083bs.a() != -1) {
            this.g.a(c1083bs.a());
        }
        a(0, 0, (byte) 4, (byte) 1);
        this.c.flush();
    }

    public final synchronized void a(boolean z, int i, int i2) {
        if (this.f) {
            throw new IOException("closed");
        }
        a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.c.f(i);
        this.c.f(i2);
        this.c.flush();
    }

    public final synchronized void a(boolean z, int i, cb cbVar, int i2) {
        if (this.f) {
            throw new IOException("closed");
        }
        a(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
        if (i2 > 0) {
            this.c.a(cbVar, i2);
        }
    }

    public final synchronized void a(boolean z, int i, List list) {
        if (this.f) {
            throw new IOException("closed");
        }
        if (this.f) {
            throw new IOException("closed");
        }
        this.g.a(list);
        long j = this.e.b;
        int iMin = (int) Math.min(this.a, j);
        long j2 = iMin;
        byte b2 = j == j2 ? (byte) 4 : (byte) 0;
        if (z) {
            b2 = (byte) (b2 | 1);
        }
        a(i, iMin, (byte) 1, b2);
        this.c.a(this.e, j2);
        if (j > j2) {
            b(i, j - j2);
        }
    }

    public final synchronized void b() {
        if (this.f) {
            throw new IOException("closed");
        }
        this.c.flush();
    }

    public final synchronized void b(C1083bs c1083bs) {
        if (this.f) {
            throw new IOException("closed");
        }
        int i = 0;
        a(0, Integer.bitCount(c1083bs.a) * 6, (byte) 4, (byte) 0);
        while (i < 10) {
            if (c1083bs.a(i)) {
                this.c.g(i == 4 ? 3 : i == 7 ? 4 : i);
                this.c.f(c1083bs.b[i]);
            }
            i++;
        }
        this.c.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f = true;
        this.c.close();
    }
}
