package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.lang.ref.Reference;
import java.util.concurrent.TimeUnit;

/* renamed from: com.sumit1334.websocket.repack.an, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1051an {
    private static /* synthetic */ boolean k = !C1051an.class.desiredAssertionStatus();
    public final C1105q a;
    public C1048ak b;
    public boolean c;
    public InterfaceC1055ar d;
    private C1094f e;
    private W f;
    private final Object g;
    private final C1050am h;
    private int i;
    private boolean j;

    public C1051an(C1105q c1105q, C1094f c1094f, Object obj) {
        this.a = c1105q;
        this.e = c1094f;
        this.h = new C1050am(c1094f, f());
        this.g = obj;
    }

    private C1048ak a(int i, int i2, int i3, boolean z) throws Throwable {
        synchronized (this.a) {
            if (this.j) {
                throw new IllegalStateException("released");
            }
            if (this.d != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.c) {
                throw new IOException("Canceled");
            }
            C1048ak c1048ak = this.b;
            if (c1048ak != null && !c1048ak.k) {
                return c1048ak;
            }
            C1048ak c1048akA = Z.a.a(this.a, this.e, this);
            if (c1048akA != null) {
                this.b = c1048akA;
                return c1048akA;
            }
            W wA = this.f;
            if (wA == null) {
                wA = this.h.a();
                synchronized (this.a) {
                    this.f = wA;
                    this.i = 0;
                }
            }
            C1048ak c1048ak2 = new C1048ak(wA);
            synchronized (this.a) {
                a(c1048ak2);
                Z.a.b(this.a, c1048ak2);
                this.b = c1048ak2;
                if (this.c) {
                    throw new IOException("Canceled");
                }
            }
            c1048ak2.a(i, i2, i3, this.e.e, z);
            f().b(c1048ak2.a);
            return c1048ak2;
        }
    }

    private C1048ak a(int i, int i2, int i3, boolean z, boolean z2) throws Throwable {
        while (true) {
            C1048ak c1048akA = a(i, i2, i3, z);
            synchronized (this.a) {
                if (c1048akA.f == 0) {
                    return c1048akA;
                }
                if (c1048akA.a(z2)) {
                    return c1048akA;
                }
                a(true, false, false);
            }
        }
    }

    private void b(C1048ak c1048ak) {
        int size = c1048ak.j.size();
        for (int i = 0; i < size; i++) {
            if (((Reference) c1048ak.j.get(i)).get() == this) {
                c1048ak.j.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private C1046ai f() {
        return Z.a.a(this.a);
    }

    public final InterfaceC1055ar a() {
        InterfaceC1055ar interfaceC1055ar;
        synchronized (this.a) {
            interfaceC1055ar = this.d;
        }
        return interfaceC1055ar;
    }

    public final InterfaceC1055ar a(I i, boolean z) throws Throwable {
        InterfaceC1055ar aBVar;
        int i2 = i.y;
        int i3 = i.z;
        int i4 = i.A;
        try {
            C1048ak c1048akA = a(i2, i3, i4, i.x, z);
            if (c1048akA.e != null) {
                aBVar = new aP(i, this, c1048akA.e);
            } else {
                c1048akA.c.setSoTimeout(i3);
                c1048akA.g.a().a(i3, TimeUnit.MILLISECONDS);
                c1048akA.h.a().a(i4, TimeUnit.MILLISECONDS);
                aBVar = new aB(i, this, c1048akA.g, c1048akA.h);
            }
            synchronized (this.a) {
                this.d = aBVar;
            }
            return aBVar;
        } catch (IOException e) {
            throw new C1049al(e);
        }
    }

    public final void a(C1048ak c1048ak) {
        if (!k && !Thread.holdsLock(this.a)) {
            throw new AssertionError();
        }
        c1048ak.j.add(new C1052ao(this, this.g));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        if ((r10 instanceof com.sumit1334.websocket.repack.aI) != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0031 A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000a, B:8:0x0012, B:9:0x0017, B:11:0x001d, B:37:0x0074, B:34:0x006f, B:14:0x0022, B:16:0x0026, B:23:0x0035, B:25:0x003b, B:28:0x0041, B:30:0x004f, B:32:0x0055, B:33:0x006a, B:21:0x0031), top: B:43:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.io.IOException r10) throws java.io.IOException {
        /*
            r9 = this;
            com.sumit1334.websocket.repack.q r0 = r9.a
            monitor-enter(r0)
            boolean r1 = r10 instanceof com.sumit1334.websocket.repack.C1084bt     // Catch: java.lang.Throwable -> L79
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L22
            com.sumit1334.websocket.repack.bt r10 = (com.sumit1334.websocket.repack.C1084bt) r10     // Catch: java.lang.Throwable -> L79
            com.sumit1334.websocket.repack.aJ r1 = r10.a     // Catch: java.lang.Throwable -> L79
            com.sumit1334.websocket.repack.aJ r5 = com.sumit1334.websocket.repack.aJ.REFUSED_STREAM     // Catch: java.lang.Throwable -> L79
            if (r1 != r5) goto L17
            int r1 = r9.i     // Catch: java.lang.Throwable -> L79
            int r1 = r1 + r4
            r9.i = r1     // Catch: java.lang.Throwable -> L79
        L17:
            com.sumit1334.websocket.repack.aJ r10 = r10.a     // Catch: java.lang.Throwable -> L79
            com.sumit1334.websocket.repack.aJ r1 = com.sumit1334.websocket.repack.aJ.REFUSED_STREAM     // Catch: java.lang.Throwable -> L79
            if (r10 != r1) goto L6f
            int r10 = r9.i     // Catch: java.lang.Throwable -> L79
            if (r10 <= r4) goto L73
            goto L6f
        L22:
            com.sumit1334.websocket.repack.ak r1 = r9.b     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L31
            com.sumit1334.websocket.repack.ak r1 = r9.b     // Catch: java.lang.Throwable -> L79
            com.sumit1334.websocket.repack.aR r1 = r1.e     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L2e
            r1 = 1
            goto L2f
        L2e:
            r1 = 0
        L2f:
            if (r1 == 0) goto L35
        L31:
            boolean r1 = r10 instanceof com.sumit1334.websocket.repack.aI     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L73
        L35:
            com.sumit1334.websocket.repack.ak r1 = r9.b     // Catch: java.lang.Throwable -> L79
            int r1 = r1.f     // Catch: java.lang.Throwable -> L79
            if (r1 != 0) goto L71
            com.sumit1334.websocket.repack.W r1 = r9.f     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L6f
            if (r10 == 0) goto L6f
            com.sumit1334.websocket.repack.am r1 = r9.h     // Catch: java.lang.Throwable -> L79
            com.sumit1334.websocket.repack.W r5 = r9.f     // Catch: java.lang.Throwable -> L79
            java.net.Proxy r6 = r5.b     // Catch: java.lang.Throwable -> L79
            java.net.Proxy$Type r6 = r6.type()     // Catch: java.lang.Throwable -> L79
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT     // Catch: java.lang.Throwable -> L79
            if (r6 == r7) goto L6a
            com.sumit1334.websocket.repack.f r6 = r1.a     // Catch: java.lang.Throwable -> L79
            java.net.ProxySelector r6 = r6.f     // Catch: java.lang.Throwable -> L79
            if (r6 == 0) goto L6a
            com.sumit1334.websocket.repack.f r6 = r1.a     // Catch: java.lang.Throwable -> L79
            java.net.ProxySelector r6 = r6.f     // Catch: java.lang.Throwable -> L79
            com.sumit1334.websocket.repack.f r7 = r1.a     // Catch: java.lang.Throwable -> L79
            com.sumit1334.websocket.repack.D r7 = r7.a     // Catch: java.lang.Throwable -> L79
            java.net.URI r7 = r7.a()     // Catch: java.lang.Throwable -> L79
            java.net.Proxy r8 = r5.b     // Catch: java.lang.Throwable -> L79
            java.net.SocketAddress r8 = r8.address()     // Catch: java.lang.Throwable -> L79
            r6.connectFailed(r7, r8, r10)     // Catch: java.lang.Throwable -> L79
        L6a:
            com.sumit1334.websocket.repack.ai r10 = r1.b     // Catch: java.lang.Throwable -> L79
            r10.a(r5)     // Catch: java.lang.Throwable -> L79
        L6f:
            r9.f = r2     // Catch: java.lang.Throwable -> L79
        L71:
            r10 = 1
            goto L74
        L73:
            r10 = 0
        L74:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            r9.a(r10, r3, r4)
            return
        L79:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.C1051an.a(java.io.IOException):void");
    }

    public final void a(boolean z, InterfaceC1055ar interfaceC1055ar) throws IOException {
        synchronized (this.a) {
            if (interfaceC1055ar != null) {
                if (interfaceC1055ar == this.d) {
                    if (!z) {
                        this.b.f++;
                    }
                }
            }
            throw new IllegalStateException("expected " + this.d + " but was " + interfaceC1055ar);
        }
        a(z, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r3, boolean r4, boolean r5) throws java.io.IOException {
        /*
            r2 = this;
            com.sumit1334.websocket.repack.q r0 = r2.a
            monitor-enter(r0)
            r1 = 0
            if (r5 == 0) goto Lb
            r2.d = r1     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r3 = move-exception
            goto L5b
        Lb:
            r5 = 1
            if (r4 == 0) goto L10
            r2.j = r5     // Catch: java.lang.Throwable -> L9
        L10:
            com.sumit1334.websocket.repack.ak r4 = r2.b     // Catch: java.lang.Throwable -> L9
            if (r4 == 0) goto L52
            if (r3 == 0) goto L1a
            com.sumit1334.websocket.repack.ak r3 = r2.b     // Catch: java.lang.Throwable -> L9
            r3.k = r5     // Catch: java.lang.Throwable -> L9
        L1a:
            com.sumit1334.websocket.repack.ar r3 = r2.d     // Catch: java.lang.Throwable -> L9
            if (r3 != 0) goto L52
            boolean r3 = r2.j     // Catch: java.lang.Throwable -> L9
            if (r3 != 0) goto L28
            com.sumit1334.websocket.repack.ak r3 = r2.b     // Catch: java.lang.Throwable -> L9
            boolean r3 = r3.k     // Catch: java.lang.Throwable -> L9
            if (r3 == 0) goto L52
        L28:
            com.sumit1334.websocket.repack.ak r3 = r2.b     // Catch: java.lang.Throwable -> L9
            r2.b(r3)     // Catch: java.lang.Throwable -> L9
            com.sumit1334.websocket.repack.ak r3 = r2.b     // Catch: java.lang.Throwable -> L9
            java.util.List r3 = r3.j     // Catch: java.lang.Throwable -> L9
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L9
            if (r3 == 0) goto L4e
            com.sumit1334.websocket.repack.ak r3 = r2.b     // Catch: java.lang.Throwable -> L9
            long r4 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L9
            r3.l = r4     // Catch: java.lang.Throwable -> L9
            com.sumit1334.websocket.repack.Z r3 = com.sumit1334.websocket.repack.Z.a     // Catch: java.lang.Throwable -> L9
            com.sumit1334.websocket.repack.q r4 = r2.a     // Catch: java.lang.Throwable -> L9
            com.sumit1334.websocket.repack.ak r5 = r2.b     // Catch: java.lang.Throwable -> L9
            boolean r3 = r3.a(r4, r5)     // Catch: java.lang.Throwable -> L9
            if (r3 == 0) goto L4e
            com.sumit1334.websocket.repack.ak r3 = r2.b     // Catch: java.lang.Throwable -> L9
            goto L4f
        L4e:
            r3 = r1
        L4f:
            r2.b = r1     // Catch: java.lang.Throwable -> L9
            r1 = r3
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto L5a
            java.net.Socket r3 = r1.c
            com.sumit1334.websocket.repack.C1039ab.a(r3)
        L5a:
            return
        L5b:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.C1051an.a(boolean, boolean, boolean):void");
    }

    public final synchronized C1048ak b() {
        return this.b;
    }

    public final void c() throws IOException {
        a(false, true, false);
    }

    public final void d() throws IOException {
        a(true, false, false);
    }

    public final boolean e() {
        if (this.f == null) {
            C1050am c1050am = this.h;
            if (!(c1050am.c() || c1050am.b() || c1050am.d())) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return this.e.toString();
    }
}
