package com.sumit1334.websocket.repack;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ce extends cs {
    public cs a;

    public ce(cs csVar) {
        if (csVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = csVar;
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final cs a(long j) {
        return this.a.a(j);
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final cs a(long j, TimeUnit timeUnit) {
        return this.a.a(j, timeUnit);
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final long a_() {
        return this.a.a_();
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final boolean b_() {
        return this.a.b_();
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final long c_() {
        return this.a.c_();
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final cs d_() {
        return this.a.d_();
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final cs e_() {
        return this.a.e_();
    }

    @Override // com.sumit1334.websocket.repack.cs
    public final void f_() throws InterruptedIOException {
        this.a.f_();
    }
}
