package com.sumit1334.websocket.repack;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class E {
    String a;
    String d;
    final List f;
    List g;
    String h;
    String b = "";
    String c = "";
    int e = -1;

    public E() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    static String a(String str, int i, int i2) {
        String strA = D.a(str, i, i2, false);
        if (!strA.contains(":")) {
            return C1039ab.a(strA);
        }
        InetAddress inetAddressF = (strA.startsWith("[") && strA.endsWith("]")) ? f(strA, 1, strA.length() - 1) : f(strA, 0, strA.length());
        if (inetAddressF == null) {
            return null;
        }
        byte[] address = inetAddressF.getAddress();
        if (address.length == 16) {
            return a(address);
        }
        throw new AssertionError();
    }

    private static String a(byte[] bArr) {
        int i = 0;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4) {
                i2 = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        cb cbVar = new cb();
        while (i < bArr.length) {
            if (i == i2) {
                cbVar.h(58);
                i += i4;
                if (i == 16) {
                    cbVar.h(58);
                }
            } else {
                if (i > 0) {
                    cbVar.h(58);
                }
                cbVar.i(((bArr[i] & 255) << 8) | (bArr[i + 1] & 255));
                i += 2;
            }
        }
        return cbVar.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void b(java.lang.String r13, int r14, int r15) {
        /*
            r12 = this;
            if (r14 != r15) goto L3
            return
        L3:
            char r0 = r13.charAt(r14)
            r1 = 47
            java.lang.String r2 = ""
            r3 = 1
            if (r0 == r1) goto L1e
            r1 = 92
            if (r0 != r1) goto L13
            goto L1e
        L13:
            java.util.List r0 = r12.f
            int r1 = r0.size()
            int r1 = r1 - r3
            r0.set(r1, r2)
            goto L2a
        L1e:
            java.util.List r0 = r12.f
            r0.clear()
            java.util.List r0 = r12.f
            r0.add(r2)
        L28:
            int r14 = r14 + 1
        L2a:
            r5 = r14
            if (r5 >= r15) goto Ld4
            java.lang.String r14 = "/\\"
            int r14 = com.sumit1334.websocket.repack.C1039ab.a(r13, r5, r15, r14)
            r0 = 0
            if (r14 >= r15) goto L38
            r1 = 1
            goto L39
        L38:
            r1 = 0
        L39:
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 1
            java.lang.String r7 = " \"<>^`{}|/\\?#"
            r4 = r13
            r6 = r14
            java.lang.String r4 = com.sumit1334.websocket.repack.D.a(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r5 = "."
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L58
            java.lang.String r5 = "%2e"
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 == 0) goto L56
            goto L58
        L56:
            r5 = 0
            goto L59
        L58:
            r5 = 1
        L59:
            if (r5 != 0) goto Ld0
            java.lang.String r5 = ".."
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L7b
            java.lang.String r5 = "%2e."
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 != 0) goto L7b
            java.lang.String r5 = ".%2e"
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 != 0) goto L7b
            java.lang.String r5 = "%2e%2e"
            boolean r5 = r4.equalsIgnoreCase(r5)
            if (r5 == 0) goto L7c
        L7b:
            r0 = 1
        L7c:
            if (r0 == 0) goto Laa
            java.util.List r0 = r12.f
            int r4 = r0.size()
            int r4 = r4 - r3
            java.lang.Object r0 = r0.remove(r4)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La4
            java.util.List r0 = r12.f
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La4
            java.util.List r0 = r12.f
            int r4 = r0.size()
            int r4 = r4 - r3
            r0.set(r4, r2)
            goto Ld0
        La4:
            java.util.List r0 = r12.f
            r0.add(r2)
            goto Ld0
        Laa:
            java.util.List r0 = r12.f
            int r5 = r0.size()
            int r5 = r5 - r3
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lc8
            java.util.List r0 = r12.f
            int r5 = r0.size()
            int r5 = r5 - r3
            r0.set(r5, r4)
            goto Lcd
        Lc8:
            java.util.List r0 = r12.f
            r0.add(r4)
        Lcd:
            if (r1 == 0) goto Ld0
            goto La4
        Ld0:
            if (r1 == 0) goto L2a
            goto L28
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.E.b(java.lang.String, int, int):void");
    }

    private static int c(String str, int i, int i2) {
        if (i2 - i < 2) {
            return -1;
        }
        char cCharAt = str.charAt(i);
        if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
            while (true) {
                i++;
                if (i >= i2) {
                    break;
                }
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                    if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                        if (cCharAt2 < '0' || cCharAt2 > '9') {
                            if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                if (cCharAt2 == ':') {
                                    return i;
                                }
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    private static int d(String str, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\\' && cCharAt != '/') {
                break;
            }
            i3++;
            i++;
        }
        return i3;
    }

    private static int e(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ':') {
                return i;
            }
            if (cCharAt == '[') {
                do {
                    i++;
                    if (i < i2) {
                    }
                } while (str.charAt(i) != ']');
            }
            i++;
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00cc, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086 A[LOOP:2: B:24:0x004a->B:48:0x0086, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0095 A[EDGE_INSN: B:92:0x0095->B:51:0x0095 BREAK  A[LOOP:2: B:24:0x004a->B:48:0x0086], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.net.InetAddress f(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.E.f(java.lang.String, int, int):java.net.InetAddress");
    }

    private static int g(String str, int i, int i2) throws NumberFormatException {
        int i3;
        try {
            i3 = Integer.parseInt(D.a(str, i, i2, "", false, false, false, true));
        } catch (NumberFormatException unused) {
        }
        if (i3 <= 0 || i3 > 65535) {
            return -1;
        }
        return i3;
    }

    final int a() {
        int i = this.e;
        return i != -1 ? i : D.a(this.a);
    }

    final int a(D d, String str) throws NumberFormatException {
        int iA;
        int i;
        int iA2 = C1039ab.a(str, 0, str.length());
        int iB = C1039ab.b(str, iA2, str.length());
        if (c(str, iA2, iB) != -1) {
            if (str.regionMatches(true, iA2, "https:", 0, 6)) {
                this.a = "https";
                iA2 += 6;
            } else {
                if (!str.regionMatches(true, iA2, "http:", 0, 5)) {
                    return F.c;
                }
                this.a = "http";
                iA2 += 5;
            }
        } else {
            if (d == null) {
                return F.b;
            }
            this.a = d.a;
        }
        int iD = d(str, iA2, iB);
        char c = '?';
        char c2 = '#';
        if (iD >= 2 || d == null || !d.a.equals(this.a)) {
            int i2 = iA2 + iD;
            boolean z = false;
            boolean z2 = false;
            while (true) {
                iA = C1039ab.a(str, i2, iB, "@/\\?#");
                char cCharAt = iA != iB ? str.charAt(iA) : (char) 65535;
                if (cCharAt == 65535 || cCharAt == c2 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c) {
                    break;
                }
                if (cCharAt == '@') {
                    if (z) {
                        i = iA;
                        this.c += "%40" + D.a(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                    } else {
                        int iA3 = C1039ab.a(str, i2, iA, ':');
                        i = iA;
                        String strA = D.a(str, i2, iA3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                        if (z2) {
                            strA = this.b + "%40" + strA;
                        }
                        this.b = strA;
                        if (iA3 != i) {
                            this.c = D.a(str, iA3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                            z = true;
                        }
                        z2 = true;
                    }
                    i2 = i + 1;
                    c = '?';
                    c2 = '#';
                }
            }
            int iE = e(str, i2, iA);
            int i3 = iE + 1;
            this.d = a(str, i2, iE);
            if (i3 < iA) {
                int iG = g(str, i3, iA);
                this.e = iG;
                if (iG == -1) {
                    return F.d;
                }
            } else {
                this.e = D.a(this.a);
            }
            if (this.d == null) {
                return F.e;
            }
            iA2 = iA;
        } else {
            this.b = d.c();
            this.c = d.d();
            this.d = d.b;
            this.e = d.c;
            this.f.clear();
            this.f.addAll(d.f());
            if (iA2 == iB || str.charAt(iA2) == '#') {
                a(d.g());
            }
        }
        int iA4 = C1039ab.a(str, iA2, iB, "?#");
        b(str, iA2, iA4);
        if (iA4 < iB && str.charAt(iA4) == '?') {
            int iA5 = C1039ab.a(str, iA4, iB, '#');
            this.g = D.b(D.a(str, iA4 + 1, iA5, " \"'<>#", true, false, true, true));
            iA4 = iA5;
        }
        if (iA4 < iB && str.charAt(iA4) == '#') {
            this.h = D.a(str, 1 + iA4, iB, "", true, false, false, false);
        }
        return F.a;
    }

    public final E a(String str) {
        this.g = str != null ? D.b(D.a(str, " \"'<>#", true, false, true, true)) : null;
        return this;
    }

    public final D b() {
        if (this.a == null) {
            throw new IllegalStateException("scheme == null");
        }
        if (this.d != null) {
            return new D(this);
        }
        throw new IllegalStateException("host == null");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("://");
        if (!this.b.isEmpty() || !this.c.isEmpty()) {
            sb.append(this.b);
            if (!this.c.isEmpty()) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        if (this.d.indexOf(58) != -1) {
            sb.append('[');
            sb.append(this.d);
            sb.append(']');
        } else {
            sb.append(this.d);
        }
        int iA = a();
        if (iA != D.a(this.a)) {
            sb.append(':');
            sb.append(iA);
        }
        D.a(sb, this.f);
        if (this.g != null) {
            sb.append('?');
            D.b(sb, this.g);
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
