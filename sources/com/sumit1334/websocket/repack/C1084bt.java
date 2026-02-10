package com.sumit1334.websocket.repack;

import java.io.IOException;

/* renamed from: com.sumit1334.websocket.repack.bt, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1084bt extends IOException {
    public final aJ a;

    public C1084bt(aJ aJVar) {
        super("stream was reset: ".concat(String.valueOf(aJVar)));
        this.a = aJVar;
    }
}
