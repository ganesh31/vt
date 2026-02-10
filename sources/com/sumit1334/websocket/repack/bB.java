package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes2.dex */
public class bB {
    private static final bB a;
    private static final Logger b;

    static {
        bB bBVarA = C1085bu.a();
        if (bBVarA == null && (bBVarA = C1088bx.a()) == null && (bBVarA = C1089by.a()) == null) {
            bBVarA = new bB();
        }
        a = bBVarA;
        b = Logger.getLogger(I.class.getName());
    }

    public static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            L l = (L) list.get(i);
            if (l != L.a) {
                arrayList.add(l.toString());
            }
        }
        return arrayList;
    }

    public static bB b() {
        return a;
    }

    public bD a(X509TrustManager x509TrustManager) {
        return new bC(bG.a(x509TrustManager));
    }

    public Object a(String str) {
        if (b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public String a(SSLSocket sSLSocket) {
        return null;
    }

    public void a(int i, String str, Throwable th) {
        b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        a(5, str, (Throwable) obj);
    }

    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void a(SSLSocket sSLSocket, String str, List list) {
    }

    public void b(SSLSocket sSLSocket) {
    }

    public boolean b(String str) {
        return true;
    }
}
