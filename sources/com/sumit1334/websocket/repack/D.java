package com.sumit1334.websocket.repack;

import gnu.bytecode.Access;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;

/* loaded from: classes2.dex */
public final class D {
    private static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', Access.CLASS_CONTEXT, 'D', 'E', Access.FIELD_CONTEXT};
    public final String a;
    public final String b;
    public final int c;
    public final List d;
    private final String f;
    private final String g;
    private final String h;
    private final String i;

    D(E e2) {
        this.a = e2.a;
        this.f = a(e2.b, false);
        this.g = a(e2.c, false);
        this.b = e2.d;
        this.c = e2.a();
        a(e2.f, false);
        this.d = e2.g != null ? a(e2.g, true) : null;
        this.h = e2.h != null ? a(e2.h, false) : null;
        this.i = e2.toString();
    }

    static int a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    public static int a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z || (z2 && !a(str, iCharCount, i2)))) || (iCodePointAt == 43 && z3)))) {
                cb cbVar = new cb();
                cbVar.a(str, i, iCharCount);
                cb cbVar2 = null;
                while (iCharCount < i2) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            cbVar.b(z ? "+" : "%2B");
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z4) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z || (z2 && !a(str, iCharCount, i2)))))) {
                            if (cbVar2 == null) {
                                cbVar2 = new cb();
                            }
                            cbVar2.a(iCodePointAt2);
                            while (!cbVar2.d()) {
                                int iF = cbVar2.f() & 255;
                                cbVar.h(37);
                                cbVar.h((int) e[(iF >> 4) & 15]);
                                cbVar.h((int) e[iF & 15]);
                            }
                        } else {
                            cbVar.a(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return cbVar.n();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }

    static String a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                cb cbVar = new cb();
                cbVar.a(str, i, i3);
                a(cbVar, str, i3, i2, z);
                return cbVar.n();
            }
        }
        return str.substring(i, i2);
    }

    static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4);
    }

    private static String a(String str, boolean z) {
        return a(str, 0, str.length(), z);
    }

    private static List a(List list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = (String) list.get(i);
            arrayList.add(str != null ? a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(com.sumit1334.websocket.repack.cb r5, java.lang.String r6, int r7, int r8, boolean r9) {
        /*
        L0:
            if (r7 >= r8) goto L42
            int r0 = r6.codePointAt(r7)
            r1 = 37
            if (r0 != r1) goto L2d
            int r1 = r7 + 2
            if (r1 >= r8) goto L2d
            int r2 = r7 + 1
            char r2 = r6.charAt(r2)
            int r2 = a(r2)
            char r3 = r6.charAt(r1)
            int r3 = a(r3)
            r4 = -1
            if (r2 == r4) goto L39
            if (r3 == r4) goto L39
            int r7 = r2 << 4
            int r7 = r7 + r3
            r5.h(r7)
            r7 = r1
            goto L3c
        L2d:
            r1 = 43
            if (r0 != r1) goto L39
            if (r9 == 0) goto L39
            r1 = 32
            r5.h(r1)
            goto L3c
        L39:
            r5.a(r0)
        L3c:
            int r0 = java.lang.Character.charCount(r0)
            int r7 = r7 + r0
            goto L0
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.D.a(com.sumit1334.websocket.repack.cb, java.lang.String, int, int, boolean):void");
    }

    static void a(StringBuilder sb, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append((String) list.get(i));
        }
    }

    private static boolean a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && a(str.charAt(i + 1)) != -1 && a(str.charAt(i3)) != -1;
    }

    static List b(String str) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                strSubstring = null;
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                strSubstring = str.substring(iIndexOf2 + 1, iIndexOf);
            }
            arrayList.add(strSubstring);
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static void b(StringBuilder sb, List list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = (String) list.get(i);
            String str2 = (String) list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static D d(String str) {
        E e2 = new E();
        if (e2.a(null, str) == F.a) {
            return e2.b();
        }
        return null;
    }

    public final URI a() {
        E e2 = new E();
        e2.a = this.a;
        e2.b = c();
        e2.c = d();
        e2.d = this.b;
        e2.e = this.c != a(this.a) ? this.c : -1;
        e2.f.clear();
        e2.f.addAll(f());
        e2.a(g());
        e2.h = this.h == null ? null : this.i.substring(this.i.indexOf(35) + 1);
        int size = e2.f.size();
        for (int i = 0; i < size; i++) {
            e2.f.set(i, a((String) e2.f.get(i), "[]", true, true, false, true));
        }
        if (e2.g != null) {
            int size2 = e2.g.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = (String) e2.g.get(i2);
                if (str != null) {
                    e2.g.set(i2, a(str, "\\^`{|}", true, true, true, true));
                }
            }
        }
        if (e2.h != null) {
            e2.h = a(e2.h, " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = e2.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e3) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e3);
            }
        }
    }

    public final boolean b() {
        return this.a.equals("https");
    }

    public final E c(String str) {
        E e2 = new E();
        if (e2.a(this, str) == F.a) {
            return e2;
        }
        return null;
    }

    public final String c() {
        if (this.f.isEmpty()) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return this.i.substring(length, C1039ab.a(str, length, str.length(), ":@"));
    }

    public final String d() {
        if (this.g.isEmpty()) {
            return "";
        }
        return this.i.substring(this.i.indexOf(58, this.a.length() + 3) + 1, this.i.indexOf(64));
    }

    public final String e() {
        int iIndexOf = this.i.indexOf(47, this.a.length() + 3);
        String str = this.i;
        return this.i.substring(iIndexOf, C1039ab.a(str, iIndexOf, str.length(), "?#"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof D) && ((D) obj).i.equals(this.i);
    }

    public final List f() {
        int iIndexOf = this.i.indexOf(47, this.a.length() + 3);
        String str = this.i;
        int iA = C1039ab.a(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iA) {
            int i = iIndexOf + 1;
            int iA2 = C1039ab.a(this.i, i, iA, '/');
            arrayList.add(this.i.substring(i, iA2));
            iIndexOf = iA2;
        }
        return arrayList;
    }

    public final String g() {
        if (this.d == null) {
            return null;
        }
        int iIndexOf = this.i.indexOf(63) + 1;
        String str = this.i;
        return this.i.substring(iIndexOf, C1039ab.a(str, iIndexOf + 1, str.length(), '#'));
    }

    public final String h() {
        E eC = c("/...");
        eC.b = a("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        eC.c = a("", " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return eC.b().toString();
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
