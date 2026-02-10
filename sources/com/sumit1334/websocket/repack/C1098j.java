package com.sumit1334.websocket.repack;

import java.util.concurrent.TimeUnit;

/* renamed from: com.sumit1334.websocket.repack.j, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1098j {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final int h;
    public final boolean i;
    private final int j;
    private final boolean k;
    private String l;

    static {
        C1099k c1099k = new C1099k();
        c1099k.a = true;
        c1099k.a();
        C1099k c1099k2 = new C1099k();
        c1099k2.e = true;
        long seconds = TimeUnit.SECONDS.toSeconds(2147483647L);
        c1099k2.c = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
        c1099k2.a();
    }

    C1098j(C1099k c1099k) {
        this.a = c1099k.a;
        this.b = false;
        this.c = c1099k.b;
        this.j = -1;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = c1099k.c;
        this.h = c1099k.d;
        this.i = c1099k.e;
        this.k = false;
    }

    private C1098j(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, String str) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.j = i2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = i3;
        this.h = i4;
        this.i = z6;
        this.k = z7;
        this.l = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.sumit1334.websocket.repack.C1098j a(com.sumit1334.websocket.repack.B r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.C1098j.a(com.sumit1334.websocket.repack.B):com.sumit1334.websocket.repack.j");
    }

    public final String toString() {
        String string;
        String str = this.l;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a) {
            sb.append("no-cache, ");
        }
        if (this.b) {
            sb.append("no-store, ");
        }
        if (this.c != -1) {
            sb.append("max-age=");
            sb.append(this.c);
            sb.append(", ");
        }
        if (this.j != -1) {
            sb.append("s-maxage=");
            sb.append(this.j);
            sb.append(", ");
        }
        if (this.d) {
            sb.append("private, ");
        }
        if (this.e) {
            sb.append("public, ");
        }
        if (this.f) {
            sb.append("must-revalidate, ");
        }
        if (this.g != -1) {
            sb.append("max-stale=");
            sb.append(this.g);
            sb.append(", ");
        }
        if (this.h != -1) {
            sb.append("min-fresh=");
            sb.append(this.h);
            sb.append(", ");
        }
        if (this.i) {
            sb.append("only-if-cached, ");
        }
        if (this.k) {
            sb.append("no-transform, ");
        }
        if (sb.length() == 0) {
            string = "";
        } else {
            sb.delete(sb.length() - 2, sb.length());
            string = sb.toString();
        }
        this.l = string;
        return string;
    }
}
