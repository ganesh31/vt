package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: assets/audience_network.dex */
public final class JO {
    public static byte[] A00;
    public static final DateFormat A01;
    public static final AtomicBoolean A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-128, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_GTEQF, -128, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 0, -71, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -24, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 0, -22, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, 0, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, -22, -13, -5, -32, -31, -34, -15, -29, -5, -24, -21, -29, -29, -31, -18, -2, -2, -16, 35, 35, -16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, -28, 9, 9, 9};
    }

    static {
        A03();
        A01 = new SimpleDateFormat(A01(34, 12, 118), Locale.US);
        A02 = new AtomicBoolean();
    }

    public static String A00() {
        return A01.format(Calendar.getInstance().getTime());
    }

    public static void A02() {
        A02.set(true);
    }

    public static void A04(String str, String str2) {
        if (!A02.get()) {
            return;
        }
        Log.i(A01(17, 17, 92), String.format(Locale.US, A01(0, 6, 27), A00(), str2));
    }

    public static void A05(String str, String str2, String str3) {
        if (!A02.get()) {
            return;
        }
        Log.i(A01(17, 17, 92), String.format(Locale.US, A01(6, 11, 77), A00(), str3, str2));
    }
}
