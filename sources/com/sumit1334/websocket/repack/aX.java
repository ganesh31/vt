package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class aX extends AbstractRunnableC1038aa {
    private /* synthetic */ int a;
    private /* synthetic */ cb b;
    private /* synthetic */ int c;
    private /* synthetic */ aR d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aX(aR aRVar, String str, Object[] objArr, int i, cb cbVar, int i2) {
        super(str, objArr);
        this.d = aRVar;
        this.a = i;
        this.b = cbVar;
        this.c = i2;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        try {
            this.d.j.a(this.b, this.c);
            this.d.p.a(this.a, aJ.CANCEL);
            synchronized (this.d) {
                this.d.q.remove(Integer.valueOf(this.a));
            }
        } catch (IOException unused) {
        }
    }
}
