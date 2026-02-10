package com.sumit1334.websocket.repack;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class cc implements Serializable, Comparable {
    transient int b;
    private byte[] d;
    private transient String e;
    private static char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final cc a = a(new byte[0]);

    cc(byte[] bArr) {
        this.d = bArr;
    }

    private static int a(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = 'a';
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: ".concat(String.valueOf(c2)));
            }
        }
        return (c2 - c3) + 10;
    }

    public static cc a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        cc ccVar = new cc(str.getBytes(cu.a));
        ccVar.e = str;
        return ccVar;
    }

    public static cc a(byte... bArr) {
        if (bArr != null) {
            return new cc((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public static cc b(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(String.valueOf(str)));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i << 1;
            bArr[i] = (byte) ((a(str.charAt(i2)) << 4) + a(str.charAt(i2 + 1)));
        }
        return a(bArr);
    }

    private cc c(String str) {
        try {
            return a(MessageDigest.getInstance(str).digest(this.d));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    public byte a(int i) {
        return this.d[i];
    }

    public cc a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.d;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.d.length + ")");
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(this.d, i, bArr2, 0, i3);
        return new cc(bArr2);
    }

    public String a() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.d, cu.a);
        this.e = str2;
        return str2;
    }

    void a(cb cbVar) {
        byte[] bArr = this.d;
        cbVar.b(bArr, 0, bArr.length);
    }

    public boolean a(int i, cc ccVar, int i2, int i3) {
        return ccVar.a(0, this.d, 0, i3);
    }

    public boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.d;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && cu.a(bArr2, i, bArr, i2, i3);
    }

    public String b() {
        return ca.a(this.d);
    }

    public cc c() {
        return c("SHA-1");
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        cc ccVar = (cc) obj;
        int iG = g();
        int iG2 = ccVar.g();
        int iMin = Math.min(iG, iG2);
        for (int i = 0; i < iMin; i++) {
            int iA = a(i) & 255;
            int iA2 = ccVar.a(i) & 255;
            if (iA != iA2) {
                return iA < iA2 ? -1 : 1;
            }
        }
        if (iG == iG2) {
            return 0;
        }
        return iG < iG2 ? -1 : 1;
    }

    public cc d() {
        return c("SHA-256");
    }

    public String e() {
        byte[] bArr = this.d;
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = c;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cc) {
            cc ccVar = (cc) obj;
            int iG = ccVar.g();
            byte[] bArr = this.d;
            if (iG == bArr.length && ccVar.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public cc f() {
        int i = 0;
        while (true) {
            byte[] bArr = this.d;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new cc(bArr2);
            }
            i++;
        }
    }

    public int g() {
        return this.d.length;
    }

    public byte[] h() {
        return (byte[]) this.d.clone();
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.d);
        this.b = iHashCode;
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r9 = this;
            byte[] r0 = r9.d
            int r0 = r0.length
            if (r0 != 0) goto L8
            java.lang.String r0 = "[size=0]"
            return r0
        L8:
            java.lang.String r0 = r9.a()
            int r1 = r0.length()
            r2 = 0
            r3 = 0
            r4 = 0
        L13:
            r5 = -1
            r6 = 64
            if (r3 >= r1) goto L3c
            if (r4 != r6) goto L1b
            goto L40
        L1b:
            int r7 = r0.codePointAt(r3)
            boolean r8 = java.lang.Character.isISOControl(r7)
            if (r8 == 0) goto L2d
            r8 = 10
            if (r7 == r8) goto L2d
            r8 = 13
            if (r7 != r8) goto L32
        L2d:
            r8 = 65533(0xfffd, float:9.1831E-41)
            if (r7 != r8) goto L34
        L32:
            r3 = -1
            goto L40
        L34:
            int r4 = r4 + 1
            int r5 = java.lang.Character.charCount(r7)
            int r3 = r3 + r5
            goto L13
        L3c:
            int r3 = r0.length()
        L40:
            java.lang.String r1 = "…]"
            java.lang.String r4 = "[size="
            java.lang.String r7 = "]"
            if (r3 != r5) goto L83
            byte[] r0 = r9.d
            int r0 = r0.length
            if (r0 > r6) goto L64
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[hex="
            r0.<init>(r1)
            java.lang.String r1 = r9.e()
            r0.append(r1)
        L5c:
            r0.append(r7)
        L5f:
            java.lang.String r0 = r0.toString()
            return r0
        L64:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            byte[] r3 = r9.d
            int r3 = r3.length
            r0.append(r3)
            java.lang.String r3 = " hex="
            r0.append(r3)
            com.sumit1334.websocket.repack.cc r2 = r9.a(r2, r6)
            java.lang.String r2 = r2.e()
        L7c:
            r0.append(r2)
            r0.append(r1)
            goto L5f
        L83:
            java.lang.String r2 = r0.substring(r2, r3)
            java.lang.String r5 = "\\"
            java.lang.String r6 = "\\\\"
            java.lang.String r2 = r2.replace(r5, r6)
            java.lang.String r5 = "\n"
            java.lang.String r6 = "\\n"
            java.lang.String r2 = r2.replace(r5, r6)
            java.lang.String r5 = "\r"
            java.lang.String r6 = "\\r"
            java.lang.String r2 = r2.replace(r5, r6)
            int r0 = r0.length()
            if (r3 >= r0) goto Lb6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r4)
            byte[] r3 = r9.d
            int r3 = r3.length
            r0.append(r3)
            java.lang.String r3 = " text="
            r0.append(r3)
            goto L7c
        Lb6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[text="
            r0.<init>(r1)
            r0.append(r2)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumit1334.websocket.repack.cc.toString():java.lang.String");
    }
}
