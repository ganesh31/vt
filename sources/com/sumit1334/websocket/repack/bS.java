package com.sumit1334.websocket.repack;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: classes2.dex */
final class bS {
    final bT a;
    int b;
    boolean c;
    private boolean d;
    private cr e;
    private boolean f;
    private long g;
    private long h;
    private boolean i;
    private boolean j;
    private byte[] k = new byte[4];
    private byte[] l = new byte[8192];

    bS(cr crVar, bT bTVar) {
        if (crVar == null) {
            throw new NullPointerException("source == null");
        }
        this.d = true;
        this.e = crVar;
        this.a = bTVar;
    }

    private void c() {
        while (!this.f) {
            a();
            if (!this.c) {
                return;
            } else {
                b();
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    final void a() {
        if (this.f) {
            throw new IOException("closed");
        }
        long jA_ = this.e.a().a_();
        this.e.a().d_();
        try {
            int iF = this.e.f() & 255;
            this.e.a().a(jA_, TimeUnit.NANOSECONDS);
            this.b = iF & 15;
            this.i = (iF & 128) != 0;
            boolean z = (iF & 8) != 0;
            this.c = z;
            if (z && !this.i) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z2 = (iF & 64) != 0;
            boolean z3 = (iF & 32) != 0;
            boolean z4 = (iF & 16) != 0;
            if (z2 || z3 || z4) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            int iF2 = this.e.f() & 255;
            boolean z5 = (iF2 & 128) != 0;
            this.j = z5;
            if (z5 == this.d) {
                throw new ProtocolException(this.d ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j = iF2 & WorkQueueKt.MASK;
            this.g = j;
            if (j == 126) {
                this.g = this.e.g() & 65535;
            } else if (j == 127) {
                long jI = this.e.i();
                this.g = jI;
                if (jI < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.g) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            this.h = 0L;
            if (this.c && this.g > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (this.j) {
                this.e.a(this.k);
            }
        } catch (Throwable th) {
            this.e.a().a(jA_, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    final void a(cb cbVar) {
        long jA_;
        while (!this.f) {
            if (this.h == this.g) {
                if (this.i) {
                    return;
                }
                c();
                if (this.b != 0) {
                    throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.b));
                }
                if (this.i && this.g == 0) {
                    return;
                }
            }
            long j = this.g - this.h;
            if (this.j) {
                jA_ = this.e.a(this.l, 0, (int) Math.min(j, 8192L));
                if (jA_ == -1) {
                    throw new EOFException();
                }
                C1099k.a(this.l, jA_, this.k, this.h);
                cbVar.b(this.l, 0, (int) jA_);
            } else {
                jA_ = this.e.a_(cbVar, j);
                if (jA_ == -1) {
                    throw new EOFException();
                }
            }
            this.h += jA_;
        }
        throw new IOException("closed");
    }

    final void b() {
        String strN;
        cb cbVar = new cb();
        long j = this.h;
        long j2 = this.g;
        if (j < j2) {
            if (!this.d) {
                while (true) {
                    long j3 = this.h;
                    long j4 = this.g;
                    if (j3 >= j4) {
                        break;
                    }
                    int iA = this.e.a(this.l, 0, (int) Math.min(j4 - j3, 8192L));
                    if (iA == -1) {
                        throw new EOFException();
                    }
                    long j5 = iA;
                    C1099k.a(this.l, j5, this.k, this.h);
                    cbVar.b(this.l, 0, iA);
                    this.h += j5;
                }
            } else {
                this.e.b(cbVar, j2);
            }
        }
        switch (this.b) {
            case 8:
                short sG = 1005;
                long j6 = cbVar.b;
                if (j6 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j6 != 0) {
                    sG = cbVar.g();
                    strN = cbVar.n();
                    String strA = C1099k.a(sG);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    strN = "";
                }
                this.a.a(sG, strN);
                this.f = true;
                return;
            case 9:
                this.a.a(cbVar.m());
                return;
            case 10:
                bT bTVar = this.a;
                cbVar.m();
                bTVar.f();
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.b));
        }
    }
}
