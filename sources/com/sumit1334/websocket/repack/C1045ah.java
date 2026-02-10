package com.sumit1334.websocket.repack;

import java.io.Closeable;
import java.io.Flushable;
import java.util.regex.Pattern;

/* renamed from: com.sumit1334.websocket.repack.ah, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1045ah implements Closeable, Flushable {
    static {
        C1045ah.class.desiredAssertionStatus();
        Pattern.compile("[a-z0-9_-]{1,120}");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
    }
}
