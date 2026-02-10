package com.sumit1334.websocket.repack;

import java.net.Socket;

/* loaded from: classes2.dex */
public final class aZ {
    Socket a;
    String b;
    cr c;
    cq d;
    public AbstractC1065ba e = AbstractC1065ba.m;
    InterfaceC1081bq f = InterfaceC1081bq.a;
    boolean g = true;

    public final aR a() {
        return new aR(this);
    }

    public final aZ a(Socket socket, String str, cr crVar, cq cqVar) {
        this.a = socket;
        this.b = str;
        this.c = crVar;
        this.d = cqVar;
        return this;
    }
}
