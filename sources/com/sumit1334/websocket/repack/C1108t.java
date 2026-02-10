package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.t, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1108t {
    boolean a;
    String[] b;
    String[] c;
    boolean d;

    public C1108t(C1107s c1107s) {
        this.a = c1107s.d;
        this.b = c1107s.f;
        this.c = c1107s.g;
        this.d = c1107s.e;
    }

    C1108t(boolean z) {
        this.a = z;
    }

    public final C1108t a() {
        if (!this.a) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        this.d = true;
        return this;
    }

    public final C1108t a(X... xArr) {
        if (!this.a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        String[] strArr = new String[xArr.length];
        for (int i = 0; i < xArr.length; i++) {
            strArr[i] = xArr[i].e;
        }
        return b(strArr);
    }

    public final C1108t a(String... strArr) {
        if (!this.a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.b = (String[]) strArr.clone();
        return this;
    }

    public final C1107s b() {
        return new C1107s(this);
    }

    public final C1108t b(String... strArr) {
        if (!this.a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.c = (String[]) strArr.clone();
        return this;
    }
}
