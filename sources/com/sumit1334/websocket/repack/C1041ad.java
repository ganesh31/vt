package com.sumit1334.websocket.repack;

import com.google.appinventor.components.runtime.Component;

/* renamed from: com.sumit1334.websocket.repack.ad, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1041ad implements G {
    private G a;

    public C1041ad(G g) {
        this.a = g;
    }

    private static B a(B b, B b2) {
        C c = new C();
        int length = b.a.length / 2;
        for (int i = 0; i < length; i++) {
            String strA = b.a(i);
            String strB = b.b(i);
            if ((!"Warning".equalsIgnoreCase(strA) || !strB.startsWith(Component.CHIP_TYPE_ACTION)) && (!c(strA) || b2.a(strA) == null)) {
                Z.a.a(c, strA, strB);
            }
        }
        int length2 = b2.a.length / 2;
        for (int i2 = 0; i2 < length2; i2++) {
            String strA2 = b2.a(i2);
            if (!"Content-Length".equalsIgnoreCase(strA2) && c(strA2)) {
                Z.a.a(c, strA2, b2.b(i2));
            }
        }
        return c.a();
    }

    private static S a(S s) {
        if (s == null || s.g == null) {
            return s;
        }
        T tA = s.a();
        tA.g = null;
        return tA.a();
    }

    private static boolean c(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a6  */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v17, types: [com.sumit1334.websocket.repack.O, com.sumit1334.websocket.repack.S] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // com.sumit1334.websocket.repack.G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.sumit1334.websocket.repack.S a(com.sumit1334.websocket.repack.H r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.C1041ad.a(com.sumit1334.websocket.repack.H):com.sumit1334.websocket.repack.S");
    }
}
