package com.google.appinventor.components.runtime.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* loaded from: classes.dex */
public final class YailNumberToString {
    private static final double a = 1000000.0d;

    /* renamed from: a, reason: collision with other field name */
    static final String f1997a = "YailNumberToString";
    private static final double b = 1.0E-6d;

    /* renamed from: a, reason: collision with other field name */
    static Locale f2000a = Locale.US;

    /* renamed from: a, reason: collision with other field name */
    static DecimalFormatSymbols f1999a = new DecimalFormatSymbols(f2000a);

    /* renamed from: b, reason: collision with other field name */
    private static final String f2001b = "#####0.0####";

    /* renamed from: a, reason: collision with other field name */
    static DecimalFormat f1998a = new DecimalFormat(f2001b, f1999a);
    private static final String c = "0.####E0";

    /* renamed from: b, reason: collision with other field name */
    static DecimalFormat f2002b = new DecimalFormat(c, f1999a);

    public static String format(double d) {
        if (Double.isInfinite(d)) {
            return d < 0.0d ? "-infinity" : "+infinity";
        }
        if (d == Math.rint(d)) {
            return String.valueOf((long) d);
        }
        double dAbs = Math.abs(d);
        if (dAbs < a && dAbs > b) {
            return f1998a.format(d);
        }
        return f2002b.format(d);
    }
}
