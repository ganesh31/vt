package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
public final class T {
    public O a;
    public L b;
    public int c;
    public String d;
    public A e;
    C f;
    public U g;
    S h;
    S i;
    public S j;
    public long k;
    public long l;

    public T() {
        this.c = -1;
        this.f = new C();
    }

    T(S s) {
        this.c = -1;
        this.a = s.a;
        this.b = s.b;
        this.c = s.c;
        this.d = s.d;
        this.e = s.e;
        this.f = s.f.a();
        this.g = s.g;
        this.h = s.h;
        this.i = s.i;
        this.j = s.j;
        this.k = s.k;
        this.l = s.l;
    }

    private static void a(String str, S s) {
        if (s.g != null) {
            throw new IllegalArgumentException(str + ".body != null");
        }
        if (s.h != null) {
            throw new IllegalArgumentException(str + ".networkResponse != null");
        }
        if (s.i != null) {
            throw new IllegalArgumentException(str + ".cacheResponse != null");
        }
        if (s.j == null) {
            return;
        }
        throw new IllegalArgumentException(str + ".priorResponse != null");
    }

    public final S a() {
        if (this.a == null) {
            throw new IllegalStateException("request == null");
        }
        if (this.b == null) {
            throw new IllegalStateException("protocol == null");
        }
        if (this.c >= 0) {
            return new S(this);
        }
        throw new IllegalStateException("code < 0: " + this.c);
    }

    public final T a(B b) {
        this.f = b.a();
        return this;
    }

    public final T a(S s) {
        if (s != null) {
            a("networkResponse", s);
        }
        this.h = s;
        return this;
    }

    public final T a(String str, String str2) {
        C c = this.f;
        C.c(str, str2);
        c.a(str, str2);
        return this;
    }

    public final T b(S s) {
        if (s != null) {
            a("cacheResponse", s);
        }
        this.i = s;
        return this;
    }
}
