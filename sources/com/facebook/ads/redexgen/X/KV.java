package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class KV {
    public static boolean A00;
    public static boolean A01;
    public static byte[] A02;
    public static final Map<String, String> A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.OUTPUT_POWER, -24, -21, -28, -28, -33, -28, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_TEST, -15, -17, -14, -30};
    }

    static {
        A03();
        A01 = false;
        A00 = false;
        A03 = Collections.synchronizedMap(new HashMap());
    }

    @Nullable
    public static synchronized String A01(String str) {
        if (!A04()) {
            return null;
        }
        return System.getProperty(A00(0, 7, 50) + str);
    }

    public static Map<String, String> A02() {
        if (!A04()) {
            return Collections.emptyMap();
        }
        return A03;
    }

    public static synchronized boolean A04() {
        if (!A00) {
            A01 = A00(21, 4, 100).equals(System.getProperty(A00(7, 14, 93)));
            A00 = true;
        }
        return A01;
    }

    public static synchronized boolean A05(String str) {
        return !TextUtils.isEmpty(A01(str));
    }
}
