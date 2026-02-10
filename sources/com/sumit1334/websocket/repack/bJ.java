package com.sumit1334.websocket.repack;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class bJ implements G, bT {
    public final O b;
    final Y c;
    public final String d;
    public InterfaceC1100l e;
    private final Random f;
    private final Runnable g;
    private bS h;
    private bU i;
    private ScheduledExecutorService j;
    private bR k;
    private long n;
    private boolean o;
    private ScheduledFuture p;
    private boolean r;
    private int s;
    private int t;
    private static /* synthetic */ boolean u = !bJ.class.desiredAssertionStatus();
    public static final List a = Collections.singletonList(L.b);
    private final ArrayDeque l = new ArrayDeque();
    private final ArrayDeque m = new ArrayDeque();
    private int q = -1;

    public bJ(O o, Y y, Random random) {
        if (!"GET".equals(o.b)) {
            throw new IllegalArgumentException("Request must be GET: " + o.b);
        }
        this.b = o;
        this.c = y;
        this.f = random;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.d = cc.a(bArr).b();
        this.g = new bK(this);
    }

    static /* synthetic */ void a(bJ bJVar) {
        synchronized (bJVar) {
            if (bJVar.r) {
                return;
            }
            bU bUVar = bJVar.i;
            try {
                bUVar.a(cc.a);
            } catch (IOException e) {
                bJVar.a((Exception) e);
            }
        }
    }

    private synchronized boolean b(int i, String str) {
        C1099k.b(i);
        cc ccVarA = null;
        if (str != null) {
            ccVarA = cc.a(str);
            if (ccVarA.g() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: ".concat(String.valueOf(str)));
            }
        }
        if (!this.r && !this.o) {
            this.o = true;
            this.m.add(new bO(i, ccVarA));
            h();
            return true;
        }
        return false;
    }

    private synchronized boolean b(cc ccVar) {
        if (!this.r && !this.o) {
            if (this.n + ccVar.g() > 16777216) {
                b(1001, null);
                return false;
            }
            this.n += ccVar.g();
            this.m.add(new bP(ccVar));
            h();
            return true;
        }
        return false;
    }

    private void h() {
        if (!u && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ScheduledExecutorService scheduledExecutorService = this.j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.g);
        }
    }

    @Override // com.sumit1334.websocket.repack.bT
    public final void a(int i, String str) {
        bR bRVar;
        if (i == -1) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            if (this.q != -1) {
                throw new IllegalStateException("already closed");
            }
            this.q = i;
            bRVar = null;
            if (this.o && this.m.isEmpty()) {
                bR bRVar2 = this.k;
                this.k = null;
                if (this.p != null) {
                    this.p.cancel(false);
                }
                this.j.shutdown();
                bRVar = bRVar2;
            }
        }
        try {
            this.c.a(this, str);
        } finally {
            C1039ab.a(bRVar);
        }
    }

    @Override // com.sumit1334.websocket.repack.bT
    public final synchronized void a(cc ccVar) {
        if (!this.r && (!this.o || !this.m.isEmpty())) {
            this.l.add(ccVar);
            h();
            this.s++;
        }
    }

    final void a(Exception exc) {
        synchronized (this) {
            if (this.r) {
                return;
            }
            this.r = true;
            bR bRVar = this.k;
            this.k = null;
            if (this.p != null) {
                this.p.cancel(false);
            }
            if (this.j != null) {
                this.j.shutdown();
            }
            try {
                this.c.a(exc);
            } finally {
                C1039ab.a(bRVar);
            }
        }
    }

    public final void a(String str, long j, bR bRVar) {
        synchronized (this) {
            this.k = bRVar;
            this.i = new bU(bRVar.b, this.f);
            byte b = 0;
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, C1039ab.a(str, false));
            this.j = scheduledThreadPoolExecutor;
            if (j != 0) {
                scheduledThreadPoolExecutor.scheduleAtFixedRate(new bQ(this, b), j, j, TimeUnit.MILLISECONDS);
            }
            if (!this.m.isEmpty()) {
                h();
            }
        }
        this.h = new bS(bRVar.a, this);
    }

    @Override // com.sumit1334.websocket.repack.G
    public final boolean a(String str) {
        if (str != null) {
            return b(cc.a(str));
        }
        throw new NullPointerException("text == null");
    }

    @Override // com.sumit1334.websocket.repack.G
    public final boolean b(String str) {
        return b(1000, str);
    }

    @Override // com.sumit1334.websocket.repack.bT
    public final void c(String str) {
        this.c.a(str);
    }

    public final void e() throws ProtocolException {
        while (this.q == -1) {
            bS bSVar = this.h;
            bSVar.a();
            if (bSVar.c) {
                bSVar.b();
            } else {
                int i = bSVar.b;
                if (i != 1 && i != 2) {
                    throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
                }
                cb cbVar = new cb();
                bSVar.a(cbVar);
                if (i == 1) {
                    bSVar.a.c(cbVar.n());
                } else {
                    cbVar.m();
                }
            }
        }
    }

    @Override // com.sumit1334.websocket.repack.bT
    public final synchronized void f() {
        this.t++;
    }

    final boolean g() {
        bR bRVar;
        synchronized (this) {
            if (this.r) {
                return false;
            }
            bU bUVar = this.i;
            cc ccVar = (cc) this.l.poll();
            Object obj = null;
            if (ccVar == null) {
                Object objPoll = this.m.poll();
                if (objPoll instanceof bO) {
                    if (this.q != -1) {
                        bRVar = this.k;
                        this.k = null;
                        this.j.shutdown();
                        obj = objPoll;
                    } else {
                        this.p = this.j.schedule(new bM(this), 60000L, TimeUnit.MILLISECONDS);
                    }
                } else if (objPoll == null) {
                    return false;
                }
                bRVar = null;
                obj = objPoll;
            } else {
                bRVar = null;
            }
            try {
                if (ccVar != null) {
                    synchronized (bUVar) {
                        bUVar.a(10, ccVar);
                    }
                } else if (obj instanceof bP) {
                    cc ccVar2 = ((bP) obj).a;
                    long jG = ccVar2.g();
                    if (bUVar.e) {
                        throw new IllegalStateException("Another message writer is active. Did you call close()?");
                    }
                    bUVar.e = true;
                    bUVar.d.a = 1;
                    bUVar.d.b = jG;
                    bUVar.d.c = true;
                    bUVar.d.d = false;
                    cq cqVarA = ch.a(bUVar.d);
                    cqVarA.b(ccVar2);
                    cqVarA.close();
                    synchronized (this) {
                        this.n -= ccVar2.g();
                    }
                } else {
                    if (!(obj instanceof bO)) {
                        throw new AssertionError();
                    }
                    bO bOVar = (bO) obj;
                    int i = bOVar.a;
                    cc ccVar3 = bOVar.b;
                    cc ccVarM = cc.a;
                    if (i != 0 || ccVar3 != null) {
                        if (i != 0) {
                            C1099k.b(i);
                        }
                        cb cbVar = new cb();
                        cbVar.g(i);
                        if (ccVar3 != null) {
                            cbVar.b(ccVar3);
                        }
                        ccVarM = cbVar.m();
                    }
                    synchronized (bUVar) {
                        try {
                            bUVar.a(8, ccVarM);
                        } finally {
                            bUVar.b = true;
                        }
                    }
                }
                return true;
            } finally {
                C1039ab.a(bRVar);
            }
        }
    }
}
