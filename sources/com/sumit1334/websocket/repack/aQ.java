package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
final class aQ extends cd {
    private /* synthetic */ aP a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aQ(aP aPVar, cr crVar) {
        super(crVar);
        this.a = aPVar;
    }

    @Override // com.sumit1334.websocket.repack.cd, com.sumit1334.websocket.repack.cr, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.a.a(false, (InterfaceC1055ar) this.a);
        super.close();
    }
}
