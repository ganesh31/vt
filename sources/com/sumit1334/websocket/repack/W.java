package com.sumit1334.websocket.repack;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes2.dex */
public final class W {
    public final C1094f a;
    public final Proxy b;
    public final InetSocketAddress c;

    public W(C1094f c1094f, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (c1094f == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.a = c1094f;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof W) {
            W w = (W) obj;
            if (this.a.equals(w.a) && this.b.equals(w.b) && this.c.equals(w.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() + 527) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }
}
