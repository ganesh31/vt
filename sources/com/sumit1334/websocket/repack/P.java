package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
public final class P {
    D a;
    String b;
    public C c;
    Q d;
    Object e;

    public P() {
        this.b = "GET";
        this.c = new C();
    }

    P(O o) {
        this.a = o.a;
        this.b = o.b;
        this.d = o.d;
        this.e = o.e;
        this.c = o.c.a();
    }

    public final O a() {
        if (this.a != null) {
            return new O(this);
        }
        throw new IllegalStateException("url == null");
    }

    public final P a(D d) {
        if (d == null) {
            throw new NullPointerException("url == null");
        }
        this.a = d;
        return this;
    }

    public final P a(String str) {
        this.c.a(str);
        return this;
    }

    public final P a(String str, Q q) {
        if (str == null) {
            throw new NullPointerException("method == null");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("method.length() == 0");
        }
        if (q != null && !C1099k.b(str)) {
            throw new IllegalArgumentException("method " + str + " must not have a request body.");
        }
        if (q != null || !C1099k.a(str)) {
            this.b = str;
            this.d = q;
            return this;
        }
        throw new IllegalArgumentException("method " + str + " must have a request body.");
    }

    public final P a(String str, String str2) {
        this.c.b(str, str2);
        return this;
    }
}
