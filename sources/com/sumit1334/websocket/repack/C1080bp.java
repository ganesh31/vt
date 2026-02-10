package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.bp, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1080bp {
    final C1080bp[] a;
    final int b;
    final int c;

    C1080bp() {
        this.a = new C1080bp[256];
        this.b = 0;
        this.c = 0;
    }

    C1080bp(int i, int i2) {
        this.a = null;
        this.b = i;
        int i3 = i2 & 7;
        this.c = i3 == 0 ? 8 : i3;
    }
}
