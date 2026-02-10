package com.sumit1334.websocket.repack;

import java.util.List;

/* renamed from: com.sumit1334.websocket.repack.av, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1059av implements H {
    public final C1051an a;
    final InterfaceC1055ar b;
    public final O c;
    private final List d;
    private final G e;
    private final int f;
    private int g;

    public C1059av(List list, C1051an c1051an, InterfaceC1055ar interfaceC1055ar, G g, int i, O o) {
        this.d = list;
        this.e = g;
        this.a = c1051an;
        this.b = interfaceC1055ar;
        this.f = i;
        this.c = o;
    }

    private boolean a(D d) {
        return d.b.equals(this.e.a().a.a.b) && d.c == this.e.a().a.a.c;
    }

    @Override // com.sumit1334.websocket.repack.H
    public final O a() {
        return this.c;
    }

    @Override // com.sumit1334.websocket.repack.H
    public final S a(O o) {
        return a(o, this.a, this.b, this.e);
    }

    public final S a(O o, C1051an c1051an, InterfaceC1055ar interfaceC1055ar, G g) {
        if (this.f >= this.d.size()) {
            throw new AssertionError();
        }
        this.g++;
        if (this.b != null && !a(o.a)) {
            throw new IllegalStateException("network interceptor " + this.d.get(this.f - 1) + " must retain the same host and port");
        }
        if (this.b != null && this.g > 1) {
            throw new IllegalStateException("network interceptor " + this.d.get(this.f - 1) + " must call proceed() exactly once");
        }
        C1059av c1059av = new C1059av(this.d, c1051an, interfaceC1055ar, g, this.f + 1, o);
        G g2 = (G) this.d.get(this.f);
        S sA = g2.a(c1059av);
        if (interfaceC1055ar != null && this.f + 1 < this.d.size() && c1059av.g != 1) {
            throw new IllegalStateException("network interceptor " + g2 + " must call proceed() exactly once");
        }
        if (sA != null) {
            return sA;
        }
        throw new NullPointerException("interceptor " + g2 + " returned null");
    }
}
