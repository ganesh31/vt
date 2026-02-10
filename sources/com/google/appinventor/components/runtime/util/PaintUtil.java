package com.google.appinventor.components.runtime.util;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* loaded from: classes.dex */
public class PaintUtil {
    private PaintUtil() {
    }

    public static void changePaint(Paint paint, int i) {
        paint.setColor(16777215 & i);
        paint.setAlpha((i >> 24) & 255);
        paint.setXfermode(null);
    }

    public static void changePaintTransparent(Paint paint) {
        paint.setAlpha(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static int hexStringToInt(String str) throws NumberFormatException {
        if (str.startsWith("#x") || str.startsWith("&H")) {
            str = str.substring(2);
        }
        long j = Long.parseLong(str, 16);
        if (j > 2147483647L) {
            j += 0;
        }
        return (int) j;
    }
}
