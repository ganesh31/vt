package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class aU extends AbstractRunnableC1038aa {
    private /* synthetic */ boolean a = true;
    private /* synthetic */ int b;
    private /* synthetic */ int c;
    private /* synthetic */ aR d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aU(aR aRVar, String str, Object[] objArr, int i, int i2) {
        super(str, objArr);
        this.d = aRVar;
        this.b = i;
        this.c = i2;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        try {
            this.d.a(this.a, this.b, this.c, (C1046ai) null);
        } catch (IOException unused) {
        }
    }
}
