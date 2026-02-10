package com.sumit1334.websocket.repack;

import java.io.IOException;

/* loaded from: classes2.dex */
public final class aO {
    static final cc a = cc.a("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    private static String[] c = new String[64];
    private static String[] d = new String[256];

    static {
        for (int i = 0; i < 256; i++) {
            d[i] = C1039ab.a("%8s", Integer.toBinaryString(i)).replace(' ', '0');
        }
        String[] strArr = c;
        strArr[0] = "";
        strArr[1] = "END_STREAM";
        int[] iArr = {1};
        strArr[8] = "PADDED";
        for (int i2 = 0; i2 <= 0; i2++) {
            int i3 = iArr[0];
            c[i3 | 8] = c[i3] + "|PADDED";
        }
        String[] strArr2 = c;
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            for (int i6 = 0; i6 <= 0; i6++) {
                int i7 = iArr[i6];
                int i8 = i7 | i5;
                c[i8] = c[i7] + '|' + c[i5];
                c[i8 | 8] = c[i7] + '|' + c[i5] + "|PADDED";
            }
        }
        for (int i9 = 0; i9 < 64; i9++) {
            String[] strArr3 = c;
            if (strArr3[i9] == null) {
                strArr3[i9] = d[i9];
            }
        }
    }

    private aO() {
    }

    static IllegalArgumentException a(String str, Object... objArr) {
        throw new IllegalArgumentException(C1039ab.a(str, objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.String a(boolean r9, int r10, int r11, byte r12, byte r13) {
        /*
            r0 = 0
            r1 = 1
            r2 = 10
            if (r12 >= r2) goto Lb
            java.lang.String[] r2 = com.sumit1334.websocket.repack.aO.b
            r2 = r2[r12]
            goto L19
        Lb:
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r12)
            r2[r0] = r3
            java.lang.String r3 = "0x%02x"
            java.lang.String r2 = com.sumit1334.websocket.repack.C1039ab.a(r3, r2)
        L19:
            r3 = 5
            r4 = 3
            r5 = 2
            r6 = 4
            if (r13 != 0) goto L22
            java.lang.String r12 = ""
            goto L69
        L22:
            if (r12 == r5) goto L65
            if (r12 == r4) goto L65
            if (r12 == r6) goto L5b
            r7 = 6
            if (r12 == r7) goto L5b
            r7 = 7
            if (r12 == r7) goto L65
            r7 = 8
            if (r12 == r7) goto L65
            r7 = 64
            if (r13 >= r7) goto L3b
            java.lang.String[] r7 = com.sumit1334.websocket.repack.aO.c
            r7 = r7[r13]
            goto L3f
        L3b:
            java.lang.String[] r7 = com.sumit1334.websocket.repack.aO.d
            r7 = r7[r13]
        L3f:
            if (r12 != r3) goto L4e
            r8 = r13 & 4
            if (r8 == 0) goto L4e
            java.lang.String r12 = "HEADERS"
            java.lang.String r13 = "PUSH_PROMISE"
        L49:
            java.lang.String r12 = r7.replace(r12, r13)
            goto L69
        L4e:
            if (r12 != 0) goto L59
            r12 = r13 & 32
            if (r12 == 0) goto L59
            java.lang.String r12 = "PRIORITY"
            java.lang.String r13 = "COMPRESSED"
            goto L49
        L59:
            r12 = r7
            goto L69
        L5b:
            if (r13 != r1) goto L60
            java.lang.String r12 = "ACK"
            goto L69
        L60:
            java.lang.String[] r12 = com.sumit1334.websocket.repack.aO.d
            r12 = r12[r13]
            goto L69
        L65:
            java.lang.String[] r12 = com.sumit1334.websocket.repack.aO.d
            r12 = r12[r13]
        L69:
            java.lang.Object[] r13 = new java.lang.Object[r3]
            if (r9 == 0) goto L70
            java.lang.String r9 = "<<"
            goto L72
        L70:
            java.lang.String r9 = ">>"
        L72:
            r13[r0] = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r13[r1] = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            r13[r5] = r9
            r13[r4] = r2
            r13[r6] = r12
            java.lang.String r9 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r9 = com.sumit1334.websocket.repack.C1039ab.a(r9, r13)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.aO.a(boolean, int, int, byte, byte):java.lang.String");
    }

    static IOException b(String str, Object... objArr) throws IOException {
        throw new IOException(C1039ab.a(str, objArr));
    }
}
