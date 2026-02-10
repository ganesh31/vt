package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes2.dex */
final class ci implements cq {
    private /* synthetic */ cs a;
    private /* synthetic */ OutputStream b;

    ci(cs csVar, OutputStream outputStream) {
        this.a = csVar;
        this.b = outputStream;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final cs a() {
        return this.a;
    }

    @Override // com.sumit1334.websocket.repack.cq
    public final void a(cb cbVar, long j) throws IOException {
        cu.a(cbVar.b, 0L, j);
        while (j > 0) {
            this.a.f_();
            cn cnVar = cbVar.a;
            int iMin = (int) Math.min(j, cnVar.c - cnVar.b);
            this.b.write(cnVar.a, cnVar.b, iMin);
            cnVar.b += iMin;
            long j2 = iMin;
            j -= j2;
            cbVar.b -= j2;
            if (cnVar.b == cnVar.c) {
                cbVar.a = cnVar.a();
                co.a(cnVar);
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // com.sumit1334.websocket.repack.cq, java.io.Flushable
    public final void flush() throws IOException {
        this.b.flush();
    }

    public final String toString() {
        return "sink(" + this.b + ")";
    }
}
