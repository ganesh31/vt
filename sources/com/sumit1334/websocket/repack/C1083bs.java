package com.sumit1334.websocket.repack;

import androidx.core.internal.view.SupportMenu;

/* renamed from: com.sumit1334.websocket.repack.bs, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1083bs {
    int a;
    final int[] b = new int[10];

    final int a() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    final C1083bs a(int i, int i2) {
        if (i >= 10) {
            return this;
        }
        this.a = (1 << i) | this.a;
        this.b[i] = i2;
        return this;
    }

    final boolean a(int i) {
        return ((1 << i) & this.a) != 0;
    }

    final int b() {
        return (this.a & 128) != 0 ? this.b[7] : SupportMenu.USER_MASK;
    }
}
