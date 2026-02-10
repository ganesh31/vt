package com.sumit1334.websocket.repack;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: com.sumit1334.websocket.repack.am, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1050am {
    final C1094f a;
    final C1046ai b;
    private Proxy c;
    private InetSocketAddress d;
    private List e;
    private int f;
    private int h;
    private List g = Collections.emptyList();
    private final List i = new ArrayList();

    public C1050am(C1094f c1094f, C1046ai c1046ai) {
        List listA;
        this.e = Collections.emptyList();
        this.a = c1094f;
        this.b = c1046ai;
        D d = c1094f.a;
        Proxy proxy = c1094f.g;
        if (proxy != null) {
            listA = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.a.f.select(d.a());
            listA = (listSelect == null || listSelect.isEmpty()) ? C1039ab.a(Proxy.NO_PROXY) : C1039ab.a(listSelect);
        }
        this.e = listA;
        this.f = 0;
    }

    private void a(Proxy proxy) throws SocketException {
        String hostName;
        int port;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            hostName = this.a.a.b;
            port = this.a.a.c;
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            InetAddress address = inetSocketAddress.getAddress();
            hostName = address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
            port = inetSocketAddress.getPort();
        }
        if (port <= 0 || port > 65535) {
            throw new SocketException("No route to " + hostName + ":" + port + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(hostName, port));
        } else {
            List listA = this.a.b.a(hostName);
            int size = listA.size();
            for (int i = 0; i < size; i++) {
                this.g.add(new InetSocketAddress((InetAddress) listA.get(i), port));
            }
        }
        this.h = 0;
    }

    public final W a() {
        while (true) {
            if (!c()) {
                if (!b()) {
                    if (d()) {
                        return (W) this.i.remove(0);
                    }
                    throw new NoSuchElementException();
                }
                if (!b()) {
                    throw new SocketException("No route to " + this.a.a.b + "; exhausted proxy configurations: " + this.e);
                }
                List list = this.e;
                int i = this.f;
                this.f = i + 1;
                Proxy proxy = (Proxy) list.get(i);
                a(proxy);
                this.c = proxy;
            }
            if (!c()) {
                throw new SocketException("No route to " + this.a.a.b + "; exhausted inet socket addresses: " + this.g);
            }
            List list2 = this.g;
            int i2 = this.h;
            this.h = i2 + 1;
            InetSocketAddress inetSocketAddress = (InetSocketAddress) list2.get(i2);
            this.d = inetSocketAddress;
            W w = new W(this.a, this.c, inetSocketAddress);
            if (!this.b.c(w)) {
                return w;
            }
            this.i.add(w);
        }
    }

    final boolean b() {
        return this.f < this.e.size();
    }

    final boolean c() {
        return this.h < this.g.size();
    }

    final boolean d() {
        return !this.i.isEmpty();
    }
}
