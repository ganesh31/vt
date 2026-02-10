package com.sumit1334.websocket.repack;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes2.dex */
public interface cq extends Closeable, Flushable {
    cs a();

    void a(cb cbVar, long j);

    cb b();

    cq b(cc ccVar);

    cq b(String str);

    cq c();

    cq c(byte[] bArr);

    cq c(byte[] bArr, int i, int i2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    cq f(int i);

    void flush();

    cq g(int i);

    cq h(int i);

    cq i(long j);

    cq j(long j);

    cq s();
}
