package com.sumit1334.websocket.repack;

/* loaded from: classes2.dex */
public final class aK {
    public static final cc a = cc.a(":");
    public static final cc b = cc.a(":status");
    public static final cc c = cc.a(":method");
    public static final cc d = cc.a(":path");
    public static final cc e = cc.a(":scheme");
    public static final cc f = cc.a(":authority");
    public final cc g;
    public final cc h;
    final int i;

    public aK(cc ccVar, cc ccVar2) {
        this.g = ccVar;
        this.h = ccVar2;
        this.i = ccVar.g() + 32 + ccVar2.g();
    }

    public aK(cc ccVar, String str) {
        this(ccVar, cc.a(str));
    }

    public aK(String str, String str2) {
        this(cc.a(str), cc.a(str2));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aK) {
            aK aKVar = (aK) obj;
            if (this.g.equals(aKVar.g) && this.h.equals(aKVar.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.g.hashCode() + 527) * 31) + this.h.hashCode();
    }

    public final String toString() {
        return C1039ab.a("%s: %s", this.g.a(), this.h.a());
    }
}
