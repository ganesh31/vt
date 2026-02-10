package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class M implements InterfaceC1100l {
    final I a;
    final C1062ay b;
    final O c;
    final boolean d;
    private boolean e;

    M(I i, O o, boolean z) {
        this.a = i;
        this.c = o;
        this.d = z;
        this.b = new C1062ay(i, z);
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1100l
    public final void a() throws IOException {
        InterfaceC1055ar interfaceC1055ar;
        C1048ak c1048ak;
        C1062ay c1062ay = this.b;
        c1062ay.c = true;
        C1051an c1051an = c1062ay.a;
        if (c1051an != null) {
            synchronized (c1051an.a) {
                c1051an.c = true;
                interfaceC1055ar = c1051an.d;
                c1048ak = c1051an.b;
            }
            if (interfaceC1055ar != null) {
                interfaceC1055ar.c();
            } else if (c1048ak != null) {
                C1039ab.a(c1048ak.b);
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1100l
    public final void a(G g) {
        synchronized (this) {
            if (this.e) {
                throw new IllegalStateException("Already Executed");
            }
            this.e = true;
        }
        this.b.b = bB.b().a("response.body().close()");
        this.a.c.a(new N(this, g));
    }

    final String b() {
        return this.c.a.h();
    }

    public final /* synthetic */ Object clone() {
        return new M(this.a, this.c, this.d);
    }
}
