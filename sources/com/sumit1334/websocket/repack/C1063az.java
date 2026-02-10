package com.sumit1334.websocket.repack;

import java.net.ProtocolException;

/* renamed from: com.sumit1334.websocket.repack.az, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1063az {
    public final L a;
    public final int b;
    public final String c;

    private C1063az(L l, int i, String str) {
        this.a = l;
        this.b = i;
        this.c = str;
    }

    public static C1063az a(String str) throws ProtocolException, NumberFormatException {
        L l;
        String strSubstring;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(String.valueOf(str)));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                l = L.a;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(String.valueOf(str)));
                }
                l = L.b;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(String.valueOf(str)));
            }
            l = L.a;
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(String.valueOf(str)));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(String.valueOf(str)));
                }
                strSubstring = str.substring(i + 4);
            }
            return new C1063az(l, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(String.valueOf(str)));
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a == L.a ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.b);
        if (this.c != null) {
            sb.append(' ');
            sb.append(this.c);
        }
        return sb.toString();
    }
}
