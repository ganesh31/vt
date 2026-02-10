package com.dreamers.bubbletabbar.repack;

import java.util.Iterator;

/* loaded from: classes.dex */
public class o implements Iterable {
    public final int a;
    public final int b;
    public final int c;

    static {
        new p((byte) 0);
    }

    public o(int i, int i2) {
        this.a = i;
        this.b = i < i2 ? i2 - p.a(p.a(i2, 1) - p.a(i, 1), 1) : i2;
        this.c = 1;
    }

    public boolean a() {
        return this.a > this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        if (a() && ((o) obj).a()) {
            return true;
        }
        o oVar = (o) obj;
        return this.a == oVar.a && this.b == oVar.b;
    }

    public int hashCode() {
        if (a()) {
            return -1;
        }
        return (((this.a * 31) + this.b) * 31) + 1;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator iterator() {
        return new q(this.a, this.b, 1);
    }

    public String toString() {
        return this.a + ".." + this.b + " step 1";
    }
}
