package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/* renamed from: com.sumit1334.websocket.repack.bc, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1067bc extends AbstractRunnableC1038aa implements InterfaceC1073bi {
    final /* synthetic */ aR a;
    private C1071bg b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1067bc(aR aRVar, C1071bg c1071bg) {
        super("OkHttp %s", aRVar.e);
        this.a = aRVar;
        this.b = c1071bg;
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(int i) {
        aR aRVar = this.a;
        synchronized (aRVar) {
            if (aRVar.q.contains(Integer.valueOf(i))) {
                aRVar.a(i, aJ.PROTOCOL_ERROR);
            } else {
                aRVar.q.add(Integer.valueOf(i));
                aRVar.i.execute(new aV(aRVar, "OkHttp %s Push Request[%s]", new Object[]{aRVar.e, Integer.valueOf(i)}, i));
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(int i, long j) {
        if (i == 0) {
            synchronized (this.a) {
                this.a.l += j;
                this.a.notifyAll();
            }
            return;
        }
        C1074bj c1074bjA = this.a.a(i);
        if (c1074bjA != null) {
            synchronized (c1074bjA) {
                c1074bjA.a(j);
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(int i, aJ aJVar) {
        if (aR.c(i)) {
            aR aRVar = this.a;
            aRVar.i.execute(new aY(aRVar, "OkHttp %s Push Reset[%s]", new Object[]{aRVar.e, Integer.valueOf(i)}, i));
        } else {
            C1074bj c1074bjB = this.a.b(i);
            if (c1074bjB != null) {
                c1074bjB.c(aJVar);
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(int i, cc ccVar) {
        C1074bj[] c1074bjArr;
        ccVar.g();
        synchronized (this.a) {
            c1074bjArr = (C1074bj[]) this.a.d.values().toArray(new C1074bj[this.a.d.size()]);
            this.a.h = true;
        }
        for (C1074bj c1074bj : c1074bjArr) {
            if (c1074bj.c > i && c1074bj.b()) {
                c1074bj.c(aJ.REFUSED_STREAM);
                this.a.b(c1074bj.c);
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(C1083bs c1083bs) {
        int i;
        C1074bj[] c1074bjArr;
        long j;
        synchronized (this.a) {
            int iB = this.a.n.b();
            C1083bs c1083bs2 = this.a.n;
            for (int i2 = 0; i2 < 10; i2++) {
                if (c1083bs.a(i2)) {
                    c1083bs2.a(i2, c1083bs.b[i2]);
                }
            }
            aR.a.execute(new C1070bf(this, "OkHttp %s ACK Settings", new Object[]{this.a.e}, c1083bs));
            int iB2 = this.a.n.b();
            c1074bjArr = null;
            if (iB2 == -1 || iB2 == iB) {
                j = 0;
            } else {
                j = iB2 - iB;
                if (!this.a.o) {
                    aR aRVar = this.a;
                    aRVar.l += j;
                    if (j > 0) {
                        aRVar.notifyAll();
                    }
                    this.a.o = true;
                }
                if (!this.a.d.isEmpty()) {
                    c1074bjArr = (C1074bj[]) this.a.d.values().toArray(new C1074bj[this.a.d.size()]);
                }
            }
            aR.a.execute(new C1069be(this, "OkHttp %s settings", this.a.e));
        }
        if (c1074bjArr == null || j == 0) {
            return;
        }
        for (C1074bj c1074bj : c1074bjArr) {
            synchronized (c1074bj) {
                c1074bj.a(j);
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(boolean z, int i, int i2) {
        if (z) {
            return;
        }
        aR aRVar = this.a;
        aR.a.execute(new aU(aRVar, "OkHttp %s ping %08x%08x", new Object[]{aRVar.e, Integer.valueOf(i), Integer.valueOf(i2)}, i, i2));
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(boolean z, int i, cr crVar, int i2) throws IOException {
        if (aR.c(i)) {
            aR aRVar = this.a;
            cb cbVar = new cb();
            long j = i2;
            crVar.a(j);
            crVar.a_(cbVar, j);
            if (cbVar.b == j) {
                aRVar.i.execute(new aX(aRVar, "OkHttp %s Push Data[%s]", new Object[]{aRVar.e, Integer.valueOf(i)}, i, cbVar, i2));
                return;
            }
            throw new IOException(cbVar.b + " != " + i2);
        }
        C1074bj c1074bjA = this.a.a(i);
        if (c1074bjA == null) {
            this.a.a(i, aJ.PROTOCOL_ERROR);
            crVar.f(i2);
        } else {
            if (!C1074bj.k && Thread.holdsLock(c1074bjA)) {
                throw new AssertionError();
            }
            c1074bjA.f.a(crVar, i2);
            if (z) {
                c1074bjA.e();
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.InterfaceC1073bi
    public final void a(boolean z, int i, List list) {
        boolean zA = true;
        if (aR.c(i)) {
            aR aRVar = this.a;
            aRVar.i.execute(new aW(aRVar, "OkHttp %s Push Headers[%s]", new Object[]{aRVar.e, Integer.valueOf(i)}, i));
            return;
        }
        synchronized (this.a) {
            if (this.a.h) {
                return;
            }
            C1074bj c1074bjA = this.a.a(i);
            if (c1074bjA == null) {
                if (i <= this.a.f) {
                    return;
                }
                if (i % 2 == this.a.g % 2) {
                    return;
                }
                C1074bj c1074bj = new C1074bj(i, this.a, false, z, list);
                this.a.f = i;
                this.a.d.put(Integer.valueOf(i), c1074bj);
                aR.a.execute(new C1068bd(this, "OkHttp %s stream %d", new Object[]{this.a.e, Integer.valueOf(i)}, c1074bj));
                return;
            }
            if (!C1074bj.k && Thread.holdsLock(c1074bjA)) {
                throw new AssertionError();
            }
            synchronized (c1074bjA) {
                if (c1074bjA.e == null) {
                    c1074bjA.e = list;
                    zA = c1074bjA.a();
                    c1074bjA.notifyAll();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(c1074bjA.e);
                    arrayList.addAll(list);
                    c1074bjA.e = arrayList;
                }
            }
            if (!zA) {
                c1074bjA.d.b(c1074bjA.c);
            }
            if (z) {
                c1074bjA.e();
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        aJ aJVar;
        aJ aJVar2;
        aR aRVar;
        aJ aJVar3 = aJ.INTERNAL_ERROR;
        aJ aJVar4 = aJ.INTERNAL_ERROR;
        try {
            try {
                try {
                    if (!this.a.b) {
                        C1071bg c1071bg = this.b;
                        if (!c1071bg.c) {
                            cc ccVarC = c1071bg.b.c(aO.a.g());
                            if (C1071bg.a.isLoggable(Level.FINE)) {
                                C1071bg.a.fine(C1039ab.a("<< CONNECTION %s", ccVarC.e()));
                            }
                            if (!aO.a.equals(ccVarC)) {
                                throw aO.b("Expected a connection header but was %s", ccVarC.a());
                            }
                        }
                    }
                    while (this.b.a(this)) {
                    }
                    aJVar = aJ.NO_ERROR;
                    aJVar2 = aJ.CANCEL;
                    aRVar = this.a;
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
                aJVar = aJ.PROTOCOL_ERROR;
                aJVar2 = aJ.PROTOCOL_ERROR;
                aRVar = this.a;
            }
            aRVar.a(aJVar, aJVar2);
            C1039ab.a(this.b);
        } catch (Throwable th) {
            try {
                this.a.a(aJVar3, aJVar4);
            } catch (IOException unused3) {
            }
            C1039ab.a(this.b);
            throw th;
        }
    }
}
