package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class aS extends AbstractRunnableC1038aa {
    private /* synthetic */ int a;
    private /* synthetic */ aJ b;
    private /* synthetic */ aR c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aS(aR aRVar, String str, Object[] objArr, int i, aJ aJVar) {
        super(str, objArr);
        this.c = aRVar;
        this.a = i;
        this.b = aJVar;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        try {
            this.c.b(this.a, this.b);
        } catch (IOException unused) {
        }
    }
}
