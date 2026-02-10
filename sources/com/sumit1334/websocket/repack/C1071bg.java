package com.sumit1334.websocket.repack;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.sumit1334.websocket.repack.bg, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C1071bg implements Closeable {
    static final Logger a = Logger.getLogger(aO.class.getName());
    final cr b;
    final boolean c;
    private final C1072bh d;
    private aM e;

    public C1071bg(cr crVar, boolean z) {
        this.b = crVar;
        this.c = z;
        C1072bh c1072bh = new C1072bh(crVar);
        this.d = c1072bh;
        this.e = new aM(c1072bh);
    }

    private static int a(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw aO.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }

    static int a(cr crVar) {
        return (crVar.f() & 255) | ((crVar.f() & 255) << 16) | ((crVar.f() & 255) << 8);
    }

    private List a(int i, short s, byte b, int i2) {
        C1072bh c1072bh = this.d;
        c1072bh.d = i;
        c1072bh.a = i;
        this.d.e = s;
        this.d.b = b;
        this.d.c = i2;
        this.e.a();
        return this.e.b();
    }

    private void a() {
        this.b.h();
        this.b.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(InterfaceC1073bi interfaceC1073bi) throws IOException {
        cr crVar;
        long j;
        try {
            this.b.a(9L);
            int iA = a(this.b);
            if (iA < 0 || iA > 16384) {
                throw aO.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iA));
            }
            byte bF = this.b.f();
            byte bF2 = this.b.f();
            int iH = this.b.h() & Integer.MAX_VALUE;
            if (a.isLoggable(Level.FINE)) {
                a.fine(aO.a(true, iH, iA, bF, bF2));
            }
            switch (bF) {
                case 0:
                    boolean z = (bF2 & 1) != 0;
                    if ((bF2 & 32) != 0) {
                        throw aO.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                    }
                    short sF = (bF2 & 8) != 0 ? (short) (this.b.f() & 255) : (short) 0;
                    interfaceC1073bi.a(z, iH, this.b, a(iA, bF2, sF));
                    crVar = this.b;
                    j = sF;
                    crVar.f(j);
                    return true;
                case 1:
                    if (iH == 0) {
                        throw aO.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                    }
                    boolean z2 = (bF2 & 1) != 0;
                    short sF2 = (bF2 & 8) != 0 ? (short) (this.b.f() & 255) : (short) 0;
                    if ((bF2 & 32) != 0) {
                        a();
                        iA -= 5;
                    }
                    interfaceC1073bi.a(z2, iH, a(a(iA, bF2, sF2), sF2, bF2, iH));
                    return true;
                case 2:
                    if (iA != 5) {
                        throw aO.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iA));
                    }
                    if (iH == 0) {
                        throw aO.b("TYPE_PRIORITY streamId == 0", new Object[0]);
                    }
                    a();
                    return true;
                case 3:
                    if (iA != 4) {
                        throw aO.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iA));
                    }
                    if (iH == 0) {
                        throw aO.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
                    }
                    int iH2 = this.b.h();
                    aJ aJVarA = aJ.a(iH2);
                    if (aJVarA == null) {
                        throw aO.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iH2));
                    }
                    interfaceC1073bi.a(iH, aJVarA);
                    return true;
                case 4:
                    if (iH != 0) {
                        throw aO.b("TYPE_SETTINGS streamId != 0", new Object[0]);
                    }
                    if ((bF2 & 1) == 0) {
                        if (iA % 6 != 0) {
                            throw aO.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iA));
                        }
                        C1083bs c1083bs = new C1083bs();
                        for (int i = 0; i < iA; i += 6) {
                            short sG = this.b.g();
                            int iH3 = this.b.h();
                            if (sG == 2) {
                                if (iH3 != 0 && iH3 != 1) {
                                    throw aO.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                }
                            } else if (sG == 3) {
                                sG = 4;
                            } else if (sG == 4) {
                                sG = 7;
                                if (iH3 < 0) {
                                    throw aO.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                            } else if (sG == 5 && (iH3 < 16384 || iH3 > 16777215)) {
                                throw aO.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iH3));
                            }
                            c1083bs.a(sG, iH3);
                        }
                        interfaceC1073bi.a(c1083bs);
                    } else if (iA != 0) {
                        throw aO.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    }
                    return true;
                case 5:
                    if (iH == 0) {
                        throw aO.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                    }
                    short sF3 = (bF2 & 8) != 0 ? (short) (this.b.f() & 255) : (short) 0;
                    int iH4 = this.b.h() & Integer.MAX_VALUE;
                    a(a(iA - 4, bF2, sF3), sF3, bF2, iH);
                    interfaceC1073bi.a(iH4);
                    return true;
                case 6:
                    if (iA != 8) {
                        throw aO.b("TYPE_PING length != 8: %s", Integer.valueOf(iA));
                    }
                    if (iH != 0) {
                        throw aO.b("TYPE_PING streamId != 0", new Object[0]);
                    }
                    interfaceC1073bi.a((bF2 & 1) != 0, this.b.h(), this.b.h());
                    return true;
                case 7:
                    if (iA < 8) {
                        throw aO.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iA));
                    }
                    if (iH != 0) {
                        throw aO.b("TYPE_GOAWAY streamId != 0", new Object[0]);
                    }
                    int iH5 = this.b.h();
                    int iH6 = this.b.h();
                    int i2 = iA - 8;
                    if (aJ.a(iH6) == null) {
                        throw aO.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iH6));
                    }
                    cc ccVarC = cc.a;
                    if (i2 > 0) {
                        ccVarC = this.b.c(i2);
                    }
                    interfaceC1073bi.a(iH5, ccVarC);
                    return true;
                case 8:
                    if (iA != 4) {
                        throw aO.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iA));
                    }
                    long jH = this.b.h() & 2147483647L;
                    if (jH == 0) {
                        throw aO.b("windowSizeIncrement was 0", Long.valueOf(jH));
                    }
                    interfaceC1073bi.a(iH, jH);
                    return true;
                default:
                    crVar = this.b;
                    j = iA;
                    crVar.f(j);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
