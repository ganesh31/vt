package com.google.appinventor.components.runtime.query;

import android.util.Log;

/* loaded from: classes.dex */
public class FirestoreLog {
    private static int a = 3;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void setLogLevel(java.lang.String r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Setting log level to : "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FirestoreJDL"
            w(r1, r0)
            java.lang.String r5 = r5.toLowerCase()
            int r0 = r5.hashCode()
            r2 = 2
            r3 = 1
            r4 = 3
            switch(r0) {
                case 3641990: goto L44;
                case 95458899: goto L3a;
                case 96784904: goto L30;
                case 1124446108: goto L25;
                default: goto L24;
            }
        L24:
            goto L4f
        L25:
            java.lang.String r0 = "warning"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L4f
            r5 = 3
            goto L50
        L30:
            java.lang.String r0 = "error"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L4f
            r5 = 1
            goto L50
        L3a:
            java.lang.String r0 = "debug"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L4f
            r5 = 0
            goto L50
        L44:
            java.lang.String r0 = "warn"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L4f
            r5 = 2
            goto L50
        L4f:
            r5 = -1
        L50:
            if (r5 == 0) goto L77
            if (r5 == r3) goto L73
            if (r5 == r2) goto L6f
            if (r5 == r4) goto L6f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "New logLevel unknown, leaving previous setting : "
            r5.append(r0)
            int r0 = com.google.appinventor.components.runtime.query.FirestoreLog.a
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            e(r1, r5)
            goto L79
        L6f:
            r5 = 5
            com.google.appinventor.components.runtime.query.FirestoreLog.a = r5
            goto L79
        L73:
            r5 = 6
            com.google.appinventor.components.runtime.query.FirestoreLog.a = r5
            goto L79
        L77:
            com.google.appinventor.components.runtime.query.FirestoreLog.a = r4
        L79:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "New logLevel : "
            r5.append(r0)
            int r0 = com.google.appinventor.components.runtime.query.FirestoreLog.a
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            d(r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.appinventor.components.runtime.query.FirestoreLog.setLogLevel(java.lang.String):void");
    }

    public static void d(String str, String str2) {
        if (a <= 3) {
            Log.d(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (a <= 5) {
            Log.w(str, str2);
        }
    }

    public static void w(String str, String str2, Exception exc) {
        if (a <= 5) {
            Log.w(str, str2, exc);
        }
    }

    public static void e(String str, String str2) {
        if (a <= 6) {
            Log.e(str, str2);
        }
    }

    public static void e(String str, String str2, Exception exc) {
        if (a <= 6) {
            Log.e(str, str2, exc);
        }
    }
}
