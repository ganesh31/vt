package com.sumit1334.websocket.repack;

import java.io.IOException;

/* renamed from: com.sumit1334.websocket.repack.bf, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1070bf extends AbstractRunnableC1038aa {
    private /* synthetic */ C1083bs a;
    private /* synthetic */ C1067bc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1070bf(C1067bc c1067bc, String str, Object[] objArr, C1083bs c1083bs) {
        super(str, objArr);
        this.b = c1067bc;
        this.a = c1083bs;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        try {
            this.b.a.p.a(this.a);
        } catch (IOException unused) {
        }
    }
}
