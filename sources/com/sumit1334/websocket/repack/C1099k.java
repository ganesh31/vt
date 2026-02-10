package com.sumit1334.websocket.repack;

/* renamed from: com.sumit1334.websocket.repack.k, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1099k {
    boolean a;
    int b = -1;
    int c = -1;
    int d = -1;
    boolean e;

    public static String a(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): ".concat(String.valueOf(i));
        }
        if ((i < 1004 || i > 1006) && (i < 1012 || i > 2999)) {
            return null;
        }
        return "Code " + i + " is reserved and may not be used.";
    }

    public static void a(byte[] bArr, long j, byte[] bArr2, long j2) {
        int length = bArr2.length;
        int i = 0;
        while (i < j) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[(int) (j2 % length)]);
            i++;
            j2++;
        }
    }

    public static boolean a(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static void b(int i) {
        String strA = a(i);
        if (strA != null) {
            throw new IllegalArgumentException(strA);
        }
    }

    public static boolean b(String str) {
        return a(str) || str.equals("OPTIONS") || str.equals("DELETE") || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    public final C1098j a() {
        return new C1098j(this);
    }
}
