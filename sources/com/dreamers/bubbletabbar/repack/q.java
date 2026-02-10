package com.dreamers.bubbletabbar.repack;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class q extends m {
    private final int a;
    private boolean b;
    private int c;
    private final int d;

    public q(int i, int i2, int i3) {
        this.d = i3;
        this.a = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.b = z;
        this.c = z ? i : this.a;
    }

    @Override // com.dreamers.bubbletabbar.repack.m
    public final int a() {
        int i = this.c;
        if (i != this.a) {
            this.c = this.d + i;
        } else {
            if (!this.b) {
                throw new NoSuchElementException();
            }
            this.b = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b;
    }
}
