package com.sumit1334.websocket.repack;

import java.io.Closeable;

/* loaded from: classes2.dex */
public abstract class U implements Closeable {
    public static U a(byte[] bArr) {
        cb cbVarC = new cb().c(bArr);
        long length = bArr.length;
        if (cbVarC != null) {
            return new V(length, cbVarC);
        }
        throw new NullPointerException("source == null");
    }

    public abstract long a();

    public abstract cr b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C1039ab.a(b());
    }
}
