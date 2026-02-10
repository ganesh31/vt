package com.facebook.ads.redexgen.X;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: assets/audience_network.dex */
public final class L3 {
    public static byte[] A00;
    public static final Pattern A01;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A00 = new byte[]{Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.RL16, 2, Ev3Constants.Opcode.CP_GTEQ32, 16, 5, Ev3Constants.Opcode.RL16, 2, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.XOR32, 16, Ev3Constants.Opcode.SELECT8, 11, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.SELECT8, 43, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, 27, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ8, 27, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.OR16, 39, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_EQ8, 35, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16};
    }

    static {
        A07();
        A01 = Pattern.compile(A02(0, 24, 13));
    }

    public static String A00() {
        return A06(new Exception(A02(24, 19, 71)), -1, -1, false);
    }

    public static String A01(int i) {
        if (i <= 0) {
            return null;
        }
        float rate = new Random().nextFloat();
        if (rate >= 1.0f / i) {
            return null;
        }
        return A00();
    }

    public static String A03(Context context, @Nullable Throwable th) {
        int iA0H = IK.A0H(context);
        int maxStacktraceLines = IK.A02(context);
        return A06(th, iA0H, maxStacktraceLines, IK.A1A(context));
    }

    public static String A04(String str) {
        Matcher matcher = A01.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return str;
    }

    public static String A06(@Nullable Throwable th, int i, int i2, boolean z) {
        String strA02 = A02(0, 0, 122);
        if (th == null) {
            return strA02;
        }
        try {
            TU tu = new TU();
            L1 result = tu;
            if (i2 >= 0) {
                result = new TS(result, i2);
            }
            if (i >= 0) {
                result = new TR(result, i, i);
            }
            if (z) {
                result = new TT(result);
            }
            L1 input = new TV(tu, 1, result);
            th.printStackTrace(new PrintWriter(new L2(input)));
            input.flush();
            return tu.toString();
        } catch (Exception unused) {
            return strA02;
        }
    }

    public static boolean A08(L0 l0) {
        String middle = l0.A02();
        if (middle == null) {
            return false;
        }
        if (A0A(middle)) {
            return true;
        }
        Iterator<String> it = l0.A01().iterator();
        while (it.hasNext()) {
            if (A0A(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = l0.A00().iterator();
        while (it2.hasNext()) {
            if (A0A(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0A(String str) {
        return str.contains(A02(43, 16, 62));
    }
}
