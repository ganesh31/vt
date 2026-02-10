package com.sumit1334.websocket.repack;

import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class aP implements InterfaceC1055ar {
    private static final cc b = cc.a("connection");
    private static final cc c = cc.a("host");
    private static final cc d = cc.a("keep-alive");
    private static final cc e = cc.a("proxy-connection");
    private static final cc f = cc.a("transfer-encoding");
    private static final cc g = cc.a("te");
    private static final cc h = cc.a("encoding");
    private static final cc i;
    private static final List j;
    private static final List k;
    final C1051an a;
    private final I l;
    private final aR m;
    private C1074bj n;

    static {
        cc ccVarA = cc.a("upgrade");
        i = ccVarA;
        j = C1039ab.a(b, c, d, e, g, f, h, ccVarA, aK.c, aK.d, aK.e, aK.f);
        k = C1039ab.a(b, c, d, e, g, f, h, i);
    }

    public aP(I i2, C1051an c1051an, aR aRVar) {
        this.l = i2;
        this.a = c1051an;
        this.m = aRVar;
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final U a(S s) {
        return new C1060aw(s.f, ch.a(new aQ(this, this.n.f)));
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final cq a(O o, long j2) {
        return this.n.d();
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final void a() {
        this.n.d().close();
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final void a(O o) {
        if (this.n != null) {
            return;
        }
        boolean z = o.d != null;
        B b2 = o.c;
        ArrayList arrayList = new ArrayList((b2.a.length / 2) + 4);
        arrayList.add(new aK(aK.c, o.b));
        arrayList.add(new aK(aK.d, C1061ax.a(o.a)));
        arrayList.add(new aK(aK.f, C1039ab.a(o.a, false)));
        arrayList.add(new aK(aK.e, o.a.a));
        int length = b2.a.length / 2;
        for (int i2 = 0; i2 < length; i2++) {
            cc ccVarA = cc.a(b2.a(i2).toLowerCase(Locale.US));
            if (!j.contains(ccVarA)) {
                arrayList.add(new aK(ccVarA, b2.b(i2)));
            }
        }
        C1074bj c1074bjA = this.m.a(arrayList, z);
        this.n = c1074bjA;
        c1074bjA.h.a(this.l.z, TimeUnit.MILLISECONDS);
        this.n.i.a(this.l.A, TimeUnit.MILLISECONDS);
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final T b() throws ProtocolException, NumberFormatException {
        List listC = this.n.c();
        C c2 = new C();
        int size = listC.size();
        String str = null;
        for (int i2 = 0; i2 < size; i2++) {
            cc ccVar = ((aK) listC.get(i2)).g;
            String strA = ((aK) listC.get(i2)).h.a();
            if (ccVar.equals(aK.b)) {
                str = strA;
            } else if (!k.contains(ccVar)) {
                Z.a.a(c2, ccVar.a(), strA);
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C1063az c1063azA = C1063az.a("HTTP/1.1 ".concat(String.valueOf(str)));
        T t = new T();
        t.b = L.d;
        t.c = c1063azA.b;
        t.d = c1063azA.c;
        return t.a(c2.a());
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1055ar
    public final void c() {
        C1074bj c1074bj = this.n;
        if (c1074bj != null) {
            c1074bj.b(aJ.CANCEL);
        }
    }
}
