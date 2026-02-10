package com.google.appinventor.components.runtime.query;

import com.google.firebase.Timestamp;

/* loaded from: classes.dex */
public class JSONTimestampWrapper {
    private static String a = "__TIMESTAMP:";

    /* renamed from: a, reason: collision with other field name */
    private Timestamp f1818a;

    public JSONTimestampWrapper(Timestamp timestamp) {
        this.f1818a = timestamp;
    }

    public static void setTimestampPrefix(String str) {
        a = str;
    }

    public static boolean isWrappedTimestamp(Object obj) {
        return (obj instanceof String) && ((String) obj).startsWith(a);
    }

    public static Timestamp unwrapTimestamp(Object obj) throws NumberFormatException {
        long j;
        int i;
        String str = (String) obj;
        int length = a.length();
        String strSubstring = str.substring(length).substring(0, str.length() - length);
        if (strSubstring.contains("_")) {
            String[] strArrSplit = strSubstring.split("_");
            j = Long.parseLong(strArrSplit[0]);
            i = Integer.parseInt(strArrSplit[1]);
        } else {
            j = Long.parseLong(strSubstring);
            i = 0;
        }
        return new Timestamp(j, i);
    }

    public String toString() {
        return a + this.f1818a.getSeconds() + "_" + this.f1818a.getNanoseconds();
    }
}
