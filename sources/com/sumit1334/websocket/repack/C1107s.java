package com.sumit1334.websocket.repack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* renamed from: com.sumit1334.websocket.repack.s, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1107s {
    public static final C1107s a;
    public static final C1107s b;
    public static final C1107s c;
    private static final C1104p[] h = {C1104p.j, C1104p.l, C1104p.k, C1104p.m, C1104p.o, C1104p.n, C1104p.f, C1104p.h, C1104p.g, C1104p.i, C1104p.d, C1104p.e, C1104p.b, C1104p.c, C1104p.a};
    final boolean d;
    public final boolean e;
    final String[] f;
    final String[] g;

    static {
        C1108t c1108t = new C1108t(true);
        C1104p[] c1104pArr = h;
        if (!c1108t.a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        String[] strArr = new String[15];
        for (int i = 0; i < 15; i++) {
            strArr[i] = c1104pArr[i].p;
        }
        C1107s c1107sB = c1108t.a(strArr).a(X.a, X.b, X.c, X.d).a().b();
        a = c1107sB;
        b = new C1108t(c1107sB).a(X.d).a().b();
        c = new C1108t(false).b();
    }

    C1107s(C1108t c1108t) {
        this.d = c1108t.a;
        this.f = c1108t.b;
        this.g = c1108t.c;
        this.e = c1108t.d;
    }

    private List a() {
        if (this.g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.g.length);
        for (String str : this.g) {
            arrayList.add(X.a(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static boolean a(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                if (C1039ab.a((Object[]) strArr2, (Object) str) != -1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean a(SSLSocket sSLSocket) {
        if (!this.d) {
            return false;
        }
        String[] strArr = this.g;
        if (strArr != null && !a(strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f;
        return strArr2 == null || a(strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1107s)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C1107s c1107s = (C1107s) obj;
        boolean z = this.d;
        if (z != c1107s.d) {
            return false;
        }
        return !z || (Arrays.equals(this.f, c1107s.f) && Arrays.equals(this.g, c1107s.g) && this.e == c1107s.e);
    }

    public final int hashCode() {
        if (this.d) {
            return ((((Arrays.hashCode(this.f) + 527) * 31) + Arrays.hashCode(this.g)) * 31) + (!this.e ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        String string;
        List listUnmodifiableList;
        if (!this.d) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f;
        if (strArr != null) {
            if (strArr == null) {
                listUnmodifiableList = null;
            } else {
                ArrayList arrayList = new ArrayList(this.f.length);
                for (String str : this.f) {
                    arrayList.add(C1104p.a(str));
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            }
            string = listUnmodifiableList.toString();
        } else {
            string = "[all enabled]";
        }
        return "ConnectionSpec(cipherSuites=" + string + ", tlsVersions=" + (this.g != null ? a().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.e + ")";
    }
}
