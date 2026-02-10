package com.sumit1334.websocket.repack;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.sumit1334.websocket.repack.bu, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1085bu extends bB {
    private final bA a;
    private final bA b;
    private final bA c;
    private final bA d;
    private final C1087bw e = C1087bw.a();

    private C1085bu(bA bAVar, bA bAVar2, bA bAVar3, bA bAVar4) {
        this.a = bAVar;
        this.b = bAVar2;
        this.c = bAVar3;
        this.d = bAVar4;
    }

    public static bB a() throws ClassNotFoundException {
        bA bAVar;
        bA bAVar2;
        try {
            try {
                Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            bA bAVar3 = new bA(null, "setUseSessionTickets", Boolean.TYPE);
            bA bAVar4 = new bA(null, "setHostname", String.class);
            try {
                Class.forName("android.net.Network");
                bAVar = new bA(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            } catch (ClassNotFoundException unused2) {
                bAVar = null;
            }
            try {
                bAVar2 = new bA(null, "setAlpnProtocols", byte[].class);
            } catch (ClassNotFoundException unused3) {
                bAVar2 = null;
                return new C1085bu(bAVar3, bAVar4, bAVar, bAVar2);
            }
            return new C1085bu(bAVar3, bAVar4, bAVar, bAVar2);
        } catch (ClassNotFoundException unused4) {
            return null;
        }
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final bD a(X509TrustManager x509TrustManager) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C1086bv(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.a(x509TrustManager);
        }
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final Object a(String str) {
        return this.e.a(str);
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final String a(SSLSocket sSLSocket) {
        byte[] bArr;
        bA bAVar = this.c;
        if (bAVar == null || !bAVar.a(sSLSocket) || (bArr = (byte[]) this.c.b(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, C1039ab.d);
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final void a(int i, String str, Throwable th) {
        int iMin;
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i3 = 0;
        int length = str.length();
        while (i3 < length) {
            int iIndexOf = str.indexOf(10, i3);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i3 + 4000);
                Log.println(i2, "OkHttp", str.substring(i3, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i3 = iMin;
                }
            }
            i3 = iMin + 1;
        }
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final void a(String str, Object obj) {
        if (this.e.a(obj)) {
            return;
        }
        a(5, str, (Throwable) null);
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final void a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (!C1039ab.a(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (SecurityException e2) {
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e2);
            throw iOException;
        }
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final void a(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.a.a(sSLSocket, Boolean.TRUE);
            this.b.a(sSLSocket, str);
        }
        bA bAVar = this.d;
        if (bAVar == null || !bAVar.a(sSLSocket)) {
            return;
        }
        Object[] objArr = new Object[1];
        cb cbVar = new cb();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            L l = (L) list.get(i);
            if (l != L.a) {
                cbVar.h(l.toString().length());
                cbVar.b(l.toString());
            }
        }
        objArr[0] = cbVar.p();
        this.d.b(sSLSocket, objArr);
    }

    @Override // com.sumit1334.websocket.repack.bB
    public final boolean b(String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), str)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.b(str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }
}
