package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class aT extends AbstractRunnableC1038aa {
    private /* synthetic */ int a;
    private /* synthetic */ long b;
    private /* synthetic */ aR c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aT(aR aRVar, String str, Object[] objArr, int i, long j) {
        super(str, objArr);
        this.c = aRVar;
        this.a = i;
        this.b = j;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        try {
            this.c.p.a(this.a, this.b);
        } catch (IOException unused) {
        }
    }
}
