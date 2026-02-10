package com.sumit1334.websocket.repack;

import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class B {
    public final String[] a;

    B(C c) {
        this.a = (String[]) c.a.toArray(new String[c.a.size()]);
    }

    public final C a() {
        C c = new C();
        Collections.addAll(c.a, this.a);
        return c;
    }

    public final String a(int i) {
        return this.a[i << 1];
    }

    public final String a(String str) {
        String[] strArr = this.a;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public final String b(int i) {
        return this.a[(i << 1) + 1];
    }

    public final boolean equals(Object obj) {
        return (obj instanceof B) && Arrays.equals(((B) obj).a, this.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.a.length / 2;
        for (int i = 0; i < length; i++) {
            sb.append(a(i));
            sb.append(": ");
            sb.append(b(i));
            sb.append("\n");
        }
        return sb.toString();
    }
}
