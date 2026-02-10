package com.sumit1334.websocket.repack;

import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: com.sumit1334.websocket.repack.ai, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1046ai {
    private final Set a = new LinkedHashSet();

    public final synchronized void a(W w) {
        this.a.add(w);
    }

    public final synchronized void b(W w) {
        this.a.remove(w);
    }

    public final synchronized boolean c(W w) {
        return this.a.contains(w);
    }
}
