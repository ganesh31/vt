package com.sumit1334.websocket.repack;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* renamed from: com.sumit1334.websocket.repack.by, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1089by extends bB {
    private final Method a;
    private final Method b;
    private final Method c;
    private final Class d;
    private final Class e;

    private C1089by(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.a = method;
        this.b = method2;
        this.c = method3;
        this.d = cls;
        this.e = cls2;
    }

    public static bB a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new C1089by(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final String a(SSLSocket sSLSocket) {
        try {
            C1090bz c1090bz = (C1090bz) Proxy.getInvocationHandler(this.b.invoke(null, sSLSocket));
            if (!c1090bz.a && c1090bz.b == null) {
                bB.b().a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            }
            if (c1090bz.a) {
                return null;
            }
            return c1090bz.b;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final void a(SSLSocket sSLSocket, String str, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.a.invoke(null, sSLSocket, Proxy.newProxyInstance(bB.class.getClassLoader(), new Class[]{this.d, this.e}, new C1090bz(a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final void b(SSLSocket sSLSocket) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.c.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }
}
