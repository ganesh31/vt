package com.sumit1334.websocket.repack;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
public final class X {
    public static final X a = new X("TLS_1_3", 0, "TLSv1.3");
    public static final X b = new X("TLS_1_2", 1, "TLSv1.2");
    public static final X c = new X("TLS_1_1", 2, "TLSv1.1");
    public static final X d = new X("TLS_1_0", 3, "TLSv1");
    private static X f = new X("SSL_3_0", 4, "SSLv3");
    final String e;

    private X(String str, int i, String str2) {
        this.e = str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.sumit1334.websocket.repack.X a(java.lang.String r6) {
        /*
            int r0 = r6.hashCode()
            r1 = 79201641(0x4b88569, float:4.338071E-36)
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == r1) goto L3e
            r1 = 79923350(0x4c38896, float:4.5969714E-36)
            if (r0 == r1) goto L34
            switch(r0) {
                case -503070503: goto L2a;
                case -503070502: goto L20;
                case -503070501: goto L16;
                default: goto L15;
            }
        L15:
            goto L48
        L16:
            java.lang.String r0 = "TLSv1.3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = 0
            goto L49
        L20:
            java.lang.String r0 = "TLSv1.2"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = 1
            goto L49
        L2a:
            java.lang.String r0 = "TLSv1.1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = 2
            goto L49
        L34:
            java.lang.String r0 = "TLSv1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = 3
            goto L49
        L3e:
            java.lang.String r0 = "SSLv3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = 4
            goto L49
        L48:
            r0 = -1
        L49:
            if (r0 == 0) goto L6f
            if (r0 == r5) goto L6c
            if (r0 == r4) goto L69
            if (r0 == r3) goto L66
            if (r0 != r2) goto L56
            com.sumit1334.websocket.repack.X r6 = com.sumit1334.websocket.repack.X.f
            return r6
        L56:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r1 = "Unexpected TLS version: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        L66:
            com.sumit1334.websocket.repack.X r6 = com.sumit1334.websocket.repack.X.d
            return r6
        L69:
            com.sumit1334.websocket.repack.X r6 = com.sumit1334.websocket.repack.X.c
            return r6
        L6c:
            com.sumit1334.websocket.repack.X r6 = com.sumit1334.websocket.repack.X.b
            return r6
        L6f:
            com.sumit1334.websocket.repack.X r6 = com.sumit1334.websocket.repack.X.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.X.a(java.lang.String):com.sumit1334.websocket.repack.X");
    }
}
