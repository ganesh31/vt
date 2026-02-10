package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.Jh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0546Jh {
    public static byte[] A00;
    public static String[] A01 = {"DRlsPwjpEwtNoZv5ySnxf", "lqEqsXUgP0JMZJfgrKxewN2wIWHzYKcc", "dBjDOWAGvP7mSKAaP52zl", "ype", "mP5mKraLiX8XnVkHST8LkS5AYOMnukgh", "WxiRHArz5NNbCsZRJT7jzOWIY3Iz", "jBZrwNF22PwjCa8Ii6ulb8rFZ5hC5AS6", "qRbUwr6kgq5VO8gbp3xyKAMHfEJZ"};
    public static final AtomicReference<String> A02;
    public static final AtomicReference<String> A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_GT8, 6, 3, 9, 16, Ev3Constants.Opcode.MOVE32_8, 11, 8, 0, 0, 14, 9, 0, Ev3Constants.Opcode.CP_GT8, 12, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, 17, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, 43, 31, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, 31, 35, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_NAN, 10, 31, 31, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQ8, 21, Ev3Constants.Opcode.JR_NAN, 30, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, 30, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, 4, 24, 24, 28, 31, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR_NAN, 27, 27, 27, Ev3Constants.Opcode.CP_GT16, 31, Ev3Constants.Opcode.JR_TRUE, 10, 13, 15, 9, 14, 3, 3, 7, Ev3Constants.Opcode.JR_TRUE, 15, 3, 1, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQF};
    }

    static {
        A09();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>();
    }

    public static String A01(C7N c7n) {
        return A05(c7n) + A00(47, 19, 24);
    }

    public static String A02(C7N c7n) {
        String loggingEndpointPrefix = IK.A0R(c7n);
        StringBuilder sb = new StringBuilder();
        sb.append(A07(c7n, loggingEndpointPrefix));
        String loggingEndpointPrefix2 = A00(22, 14, 63);
        sb.append(loggingEndpointPrefix2);
        String loggingEndpointPrefix3 = sb.toString();
        return loggingEndpointPrefix3;
    }

    public static String A03(C7N c7n) {
        return A05(c7n) + A00(1, 21, 21);
    }

    public static String A04(C7N c7n) {
        String syncEndpointPrefix = IK.A0S(c7n);
        StringBuilder sb = new StringBuilder();
        sb.append(A07(c7n, syncEndpointPrefix));
        String syncEndpointPrefix2 = A00(36, 11, 123);
        sb.append(syncEndpointPrefix2);
        String syncEndpointPrefix3 = sb.toString();
        return syncEndpointPrefix3;
    }

    public static String A05(C7N c7n) {
        String str = A02.get();
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String urlOverride = A00(66, 28, 104);
        return A06(c7n, urlOverride);
    }

    public static String A06(C7N c7n, String str) {
        String string;
        String strA7x = c7n.A04().A7x();
        Locale locale = Locale.US;
        Object[] objArr = new Object[1];
        if (TextUtils.isEmpty(strA7x)) {
            string = A00(0, 0, 29);
        } else {
            StringBuilder sb = new StringBuilder();
            String prefix = A00(0, 1, 0);
            sb.append(prefix);
            sb.append(strA7x);
            string = sb.toString();
        }
        objArr[0] = string;
        if (A01[4].charAt(27) == 'a') {
            throw new RuntimeException();
        }
        A01[1] = "Rtsd39h1DjNUt9rd7OM3RjcgvmtBKqBR";
        String prefix2 = String.format(locale, str, objArr);
        return prefix2;
    }

    public static String A07(C7N c7n, String str) {
        String str2 = A03.get();
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String urlOverride = A00(94, 26, 52);
        return A08(A06(c7n, urlOverride), str);
    }

    public static String A08(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str.replace(A00(120, 3, 124), str2);
    }
}
