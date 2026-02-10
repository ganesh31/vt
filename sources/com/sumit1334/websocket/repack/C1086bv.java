package com.sumit1334.websocket.repack;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* renamed from: com.sumit1334.websocket.repack.bv, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1086bv extends bD {
    private final Object a;
    private final Method b;

    C1086bv(Object obj, Method method) {
        this.a = obj;
        this.b = method;
    }

    @Override // com.sumit1334.websocket.repack.bD
    public final List a(List list, String str) throws SSLPeerUnverifiedException {
        try {
            return (List) this.b.invoke(this.a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
            sSLPeerUnverifiedException.initCause(e2);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return obj instanceof C1086bv;
    }

    public final int hashCode() {
        return 0;
    }
}
