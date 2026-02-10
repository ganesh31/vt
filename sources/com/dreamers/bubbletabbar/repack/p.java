package com.dreamers.bubbletabbar.repack;

/* loaded from: classes.dex */
public class p {
    private p() {
    }

    public /* synthetic */ p(byte b) {
        this();
    }

    static int a(int i, int i2) {
        return 0;
    }

    private static /* synthetic */ int a(CharSequence charSequence, CharSequence charSequence2, int i) {
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        r rVar = new r(0, i);
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int i2 = rVar.a;
            int i3 = rVar.b;
            if (i2 > i3) {
                return -1;
            }
            while (true) {
                String str = (String) charSequence2;
                String str2 = (String) charSequence;
                int length2 = charSequence2.length();
                n.b(str, "$this$regionMatches");
                n.b(str2, "other");
                if (str.regionMatches(0, str2, i2, length2)) {
                    return i2;
                }
                if (i2 == i3) {
                    return -1;
                }
                i2++;
            }
        } else {
            int i4 = rVar.a;
            int i5 = rVar.b;
            if (i4 > i5) {
                return -1;
            }
            while (true) {
                int length3 = charSequence2.length();
                n.b(charSequence2, "$this$regionMatchesImpl");
                n.b(charSequence, "other");
                boolean z = true;
                if (i4 < 0 || charSequence2.length() - length3 < 0 || i4 > charSequence.length() - length3) {
                    z = false;
                    break;
                }
                for (int i6 = 0; i6 < length3; i6++) {
                    if (!(charSequence2.charAt(i6) == charSequence.charAt(i4 + i6))) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return i4;
                }
                if (i4 == i5) {
                    return -1;
                }
                i4++;
            }
        }
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        n.b(charSequence, "$this$contains");
        n.b(charSequence2, "other");
        if (!(charSequence2 instanceof String)) {
            return a(charSequence, charSequence2, charSequence.length()) >= 0;
        }
        String str = (String) charSequence2;
        n.b(charSequence, "$this$indexOf");
        n.b(str, "string");
        return (!(charSequence instanceof String) ? a(charSequence, str, charSequence.length()) : ((String) charSequence).indexOf(str, 0)) >= 0;
    }
}
