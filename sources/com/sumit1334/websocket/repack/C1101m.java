package com.sumit1334.websocket.repack;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* renamed from: com.sumit1334.websocket.repack.m, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1101m {
    public static final C1101m a = new C1101m(new LinkedHashSet(new C1102n().a), null);
    final Set b;
    final bD c;

    C1101m(Set set, bD bDVar) {
        this.b = set;
        this.c = bDVar;
    }

    private static cc a(X509Certificate x509Certificate) {
        return cc.a(x509Certificate.getPublicKey().getEncoded()).d();
    }

    public static String a(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + a((X509Certificate) certificate).b();
    }

    public final void a(String str, List list) throws SSLPeerUnverifiedException {
        List listEmptyList = Collections.emptyList();
        Iterator it = this.b.iterator();
        if (it.hasNext()) {
            it.next();
            throw null;
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        bD bDVar = this.c;
        if (bDVar != null) {
            list = bDVar.a(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i);
            if (listEmptyList.size() > 0) {
                listEmptyList.get(0);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i2);
            sb.append("\n    ");
            sb.append(a((Certificate) x509Certificate));
            sb.append(": ");
            sb.append(x509Certificate.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size3 = listEmptyList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            C1103o c1103o = (C1103o) listEmptyList.get(i3);
            sb.append("\n    ");
            sb.append(c1103o);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1101m)) {
            return false;
        }
        C1101m c1101m = (C1101m) obj;
        return C1039ab.a(this.c, c1101m.c) && this.b.equals(c1101m.b);
    }

    public final int hashCode() {
        bD bDVar = this.c;
        return ((bDVar != null ? bDVar.hashCode() : 0) * 31) + this.b.hashCode();
    }
}
