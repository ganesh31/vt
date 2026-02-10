package com.sumit1334.websocket.repack;

import java.util.regex.Pattern;

/* renamed from: com.sumit1334.websocket.repack.au, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1058au {
    static {
        Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");
    }

    public static int a(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static int a(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static long a(B b) {
        return a(b.a("Content-Length"));
    }

    public static long a(S s) {
        return a(s.f);
    }

    private static long a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static void a(InterfaceC1110v interfaceC1110v, D d, B b) {
        if (interfaceC1110v == InterfaceC1110v.a) {
            return;
        }
        C1109u.a(d, b).isEmpty();
    }

    public static int b(String str, int i) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static boolean b(S s) {
        if (s.a.b.equals("HEAD")) {
            return false;
        }
        int i = s.c;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && a(s.f) == -1 && !"chunked".equalsIgnoreCase(s.a("Transfer-Encoding"))) ? false : true;
    }
}
