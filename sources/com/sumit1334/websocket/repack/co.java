package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
final class co {
    private static cn a;
    private static long b;

    private co() {
    }

    static cn a() {
        synchronized (co.class) {
            if (a == null) {
                return new cn();
            }
            cn cnVar = a;
            a = cnVar.f;
            cnVar.f = null;
            b -= 8192;
            return cnVar;
        }
    }

    static void a(cn cnVar) {
        if (cnVar.f != null || cnVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (cnVar.d) {
            return;
        }
        synchronized (co.class) {
            if (b + 8192 > 65536) {
                return;
            }
            b += 8192;
            cnVar.f = a;
            cnVar.c = 0;
            cnVar.b = 0;
            a = cnVar;
        }
    }
}
