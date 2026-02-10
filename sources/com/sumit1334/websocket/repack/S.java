package com.sumit1334.websocket.repack;

import java.io.Closeable;

/* loaded from: classes2.dex */
public final class S implements Closeable {
    public final O a;
    final L b;
    public final int c;
    public final String d;
    public final A e;
    public final B f;
    public final U g;
    final S h;
    final S i;
    final S j;
    public final long k;
    public final long l;
    private volatile C1098j m;

    S(T t) {
        this.a = t.a;
        this.b = t.b;
        this.c = t.c;
        this.d = t.d;
        this.e = t.e;
        this.f = t.f.a();
        this.g = t.g;
        this.h = t.h;
        this.i = t.i;
        this.j = t.j;
        this.k = t.k;
        this.l = t.l;
    }

    public final T a() {
        return new T(this);
    }

    public final String a(String str) {
        String strA = this.f.a(str);
        if (strA != null) {
            return strA;
        }
        return null;
    }

    public final C1098j b() throws NumberFormatException {
        C1098j c1098j = this.m;
        if (c1098j != null) {
            return c1098j;
        }
        C1098j c1098jA = C1098j.a(this.f);
        this.m = c1098jA;
        return c1098jA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.g.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.c + ", message=" + this.d + ", url=" + this.a.a + '}';
    }
}
