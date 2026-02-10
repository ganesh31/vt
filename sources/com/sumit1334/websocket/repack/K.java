package com.sumit1334.websocket.repack;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes2.dex */
public final class K {
    C1112x a;
    Proxy b;
    public List c;
    List d;
    final List e;
    final List f;
    ProxySelector g;
    InterfaceC1110v h;
    C1097i i;
    G j;
    SocketFactory k;
    SSLSocketFactory l;
    bD m;
    HostnameVerifier n;
    C1101m o;
    InterfaceC1095g p;
    InterfaceC1095g q;
    C1105q r;
    InterfaceC1113y s;
    boolean t;
    boolean u;
    boolean v;
    int w;
    int x;
    int y;
    int z;

    public K() {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = new C1112x();
        this.c = I.a;
        this.d = I.b;
        this.g = ProxySelector.getDefault();
        this.h = InterfaceC1110v.a;
        this.k = SocketFactory.getDefault();
        this.n = bF.a;
        this.o = C1101m.a;
        this.p = InterfaceC1095g.a;
        this.q = InterfaceC1095g.a;
        this.r = new C1105q();
        this.s = InterfaceC1113y.a;
        this.t = true;
        this.u = true;
        this.v = true;
        this.w = 10000;
        this.x = 10000;
        this.y = 10000;
        this.z = 0;
    }

    public K(I i) {
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.a = i.c;
        this.b = i.d;
        this.c = i.e;
        this.d = i.f;
        this.e.addAll(i.g);
        this.f.addAll(i.h);
        this.g = i.i;
        this.h = i.j;
        this.j = i.l;
        this.i = i.k;
        this.k = i.m;
        this.l = i.n;
        this.m = i.o;
        this.n = i.p;
        this.o = i.q;
        this.p = i.r;
        this.q = i.s;
        this.r = i.t;
        this.s = i.u;
        this.t = i.v;
        this.u = i.w;
        this.v = i.x;
        this.w = i.y;
        this.x = i.z;
        this.y = i.A;
        this.z = i.B;
    }
}
