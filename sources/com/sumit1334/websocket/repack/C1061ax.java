package com.sumit1334.websocket.repack;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* renamed from: com.sumit1334.websocket.repack.ax, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1061ax {
    public boolean a;
    public boolean b;
    private final List c;
    private int d = 0;

    public C1061ax(List list) {
        this.c = list;
    }

    public static String a(D d) {
        String strE = d.e();
        String strG = d.g();
        if (strG == null) {
            return strE;
        }
        return strE + '?' + strG;
    }

    private boolean b(SSLSocket sSLSocket) {
        for (int i = this.d; i < this.c.size(); i++) {
            if (((C1107s) this.c.get(i)).a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final C1107s a(SSLSocket sSLSocket) throws UnknownServiceException {
        C1107s c1107s;
        int i = this.d;
        int size = this.c.size();
        while (true) {
            if (i >= size) {
                c1107s = null;
                break;
            }
            c1107s = (C1107s) this.c.get(i);
            i++;
            if (c1107s.a(sSLSocket)) {
                this.d = i;
                break;
            }
        }
        if (c1107s != null) {
            this.a = b(sSLSocket);
            Z.a.a(c1107s, sSLSocket, this.b);
            return c1107s;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.b + ", modes=" + this.c + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }
}
