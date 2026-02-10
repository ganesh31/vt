package com.sumit1334.websocket.repack;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
final class N extends AbstractRunnableC1038aa {
    private final G a;
    private /* synthetic */ M b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N(M m, G g) {
        super("OkHttp %s", m.b());
        this.b = m;
        this.a = g;
    }

    final String a() {
        return this.b.c.a.b;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        M m;
        ArrayList arrayList;
        I i;
        boolean z = false;
        try {
            try {
                m = this.b;
                arrayList = new ArrayList();
                arrayList.addAll(m.a.g);
                arrayList.add(m.b);
                arrayList.add(new C1053ap(m.a.j));
                i = m.a;
            } catch (IOException e) {
                e = e;
            }
            if (i.k != null) {
                throw null;
            }
            arrayList.add(new C1041ad(i.l));
            arrayList.add(new C1047aj(m.a));
            if (!m.d) {
                arrayList.addAll(m.a.h);
            }
            arrayList.add(new C1054aq(m.d));
            S sA = new C1059av(arrayList, null, null, null, 0, m.c).a(m.c);
            try {
                if (this.b.b.c) {
                    this.a.a(new IOException("Canceled"));
                } else {
                    this.a.a(this.b, sA);
                }
            } catch (IOException e2) {
                e = e2;
                z = true;
                if (z) {
                    bB bBVarB = bB.b();
                    StringBuilder sb = new StringBuilder("Callback failure for ");
                    M m2 = this.b;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m2.b.c ? "canceled " : "");
                    sb2.append(m2.d ? "web socket" : NotificationCompat.CATEGORY_CALL);
                    sb2.append(" to ");
                    sb2.append(m2.b());
                    sb.append(sb2.toString());
                    bBVarB.a(4, sb.toString(), e);
                } else {
                    this.a.a(e);
                }
            }
        } finally {
            this.b.a.c.b(this);
        }
    }
}
