package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
final class cn {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    cn f;
    cn g;

    cn() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    cn(cn cnVar) {
        this(cnVar.a, cnVar.b, cnVar.c);
        cnVar.d = true;
    }

    cn(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.e = false;
        this.d = true;
    }

    public final cn a() {
        cn cnVar = this.f;
        if (cnVar == this) {
            cnVar = null;
        }
        cn cnVar2 = this.g;
        cnVar2.f = this.f;
        this.f.g = cnVar2;
        this.f = null;
        this.g = null;
        return cnVar;
    }

    public final cn a(int i) {
        cn cnVarA;
        if (i <= 0 || i > this.c - this.b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            cnVarA = new cn(this);
        } else {
            cnVarA = co.a();
            System.arraycopy(this.a, this.b, cnVarA.a, 0, i);
        }
        cnVarA.c = cnVarA.b + i;
        this.b += i;
        this.g.a(cnVarA);
        return cnVarA;
    }

    public final cn a(cn cnVar) {
        cnVar.g = this;
        cnVar.f = this.f;
        this.f.g = cnVar;
        this.f = cnVar;
        return cnVar;
    }

    public final void a(cn cnVar, int i) {
        if (!cnVar.e) {
            throw new IllegalArgumentException();
        }
        int i2 = cnVar.c;
        if (i2 + i > 8192) {
            if (cnVar.d) {
                throw new IllegalArgumentException();
            }
            int i3 = cnVar.b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = cnVar.a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            cnVar.c -= cnVar.b;
            cnVar.b = 0;
        }
        System.arraycopy(this.a, this.b, cnVar.a, cnVar.c, i);
        cnVar.c += i;
        this.b += i;
    }

    public final void b() {
        cn cnVar = this.g;
        if (cnVar == this) {
            throw new IllegalStateException();
        }
        if (cnVar.e) {
            int i = this.c - this.b;
            if (i > (8192 - cnVar.c) + (cnVar.d ? 0 : cnVar.b)) {
                return;
            }
            a(this.g, i);
            a();
            co.a(this);
        }
    }
}
