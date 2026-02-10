package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
public final class O {
    public final D a;
    public final String b;
    public final B c;
    public final Q d;
    final Object e;
    private volatile C1098j f;

    O(P p) {
        this.a = p.a;
        this.b = p.b;
        this.c = p.c.a();
        this.d = p.d;
        this.e = p.e != null ? p.e : this;
    }

    public final P a() {
        return new P(this);
    }

    public final String a(String str) {
        return this.c.a(str);
    }

    public final C1098j b() throws NumberFormatException {
        C1098j c1098j = this.f;
        if (c1098j != null) {
            return c1098j;
        }
        C1098j c1098jA = C1098j.a(this.c);
        this.f = c1098jA;
        return c1098jA;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        sb.append(", tag=");
        Object obj = this.e;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return sb.toString();
    }
}
