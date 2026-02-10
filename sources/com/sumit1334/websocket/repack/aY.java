package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
final class aY extends AbstractRunnableC1038aa {
    private /* synthetic */ int a;
    private /* synthetic */ aR b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aY(aR aRVar, String str, Object[] objArr, int i) {
        super(str, objArr);
        this.b = aRVar;
        this.a = i;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        synchronized (this.b) {
            this.b.q.remove(Integer.valueOf(this.a));
        }
    }
}
