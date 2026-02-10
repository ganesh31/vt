package com.sumit1334.websocket.repack;

import java.util.Date;

/* renamed from: com.sumit1334.websocket.repack.ag, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1044ag {
    final long a;
    final O b;
    final S c;
    Date d;
    String e;
    Date f;
    String g;
    Date h;
    long i;
    long j;
    String k;
    int l;

    public C1044ag(long j, O o, S s) {
        this.l = -1;
        this.a = j;
        this.b = o;
        this.c = s;
        if (s != null) {
            this.i = s.k;
            this.j = s.l;
            B b = s.f;
            int length = b.a.length / 2;
            for (int i = 0; i < length; i++) {
                String strA = b.a(i);
                String strB = b.b(i);
                if ("Date".equalsIgnoreCase(strA)) {
                    this.d = C1056as.a(strB);
                    this.e = strB;
                } else if ("Expires".equalsIgnoreCase(strA)) {
                    this.h = C1056as.a(strB);
                } else if ("Last-Modified".equalsIgnoreCase(strA)) {
                    this.f = C1056as.a(strB);
                    this.g = strB;
                } else if ("ETag".equalsIgnoreCase(strA)) {
                    this.k = strB;
                } else if ("Age".equalsIgnoreCase(strA)) {
                    this.l = C1058au.b(strB, -1);
                }
            }
        }
    }
}
