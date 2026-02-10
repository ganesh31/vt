package com.sumit1334.websocket.repack;

import java.io.IOException;

/* renamed from: com.sumit1334.websocket.repack.bd, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1068bd extends AbstractRunnableC1038aa {
    private /* synthetic */ C1074bj a;
    private /* synthetic */ C1067bc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1068bd(C1067bc c1067bc, String str, Object[] objArr, C1074bj c1074bj) {
        super(str, objArr);
        this.b = c1067bc;
        this.a = c1074bj;
    }

    @Override // com.sumit1334.websocket.repack.AbstractRunnableC1038aa
    public final void b() {
        try {
            this.b.a.c.a(this.a);
        } catch (IOException e) {
            bB.b().a(4, "FramedConnection.Listener failure for " + this.b.a.e, e);
            try {
                this.a.a(aJ.PROTOCOL_ERROR);
            } catch (IOException unused) {
            }
        }
    }
}
