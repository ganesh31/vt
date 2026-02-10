package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.6P, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6P {
    public static int A00;
    public static int A01;
    public static int A02;
    public static int A03;
    public static int A04;
    public static int A05;
    public static int A06;
    public static int A07;
    public static byte[] A08;
    public static final String A09;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A08 = new byte[]{Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -72, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -70, -73, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.ARRAY, -33, -31, -26, -29, -98, -30, -25, -15, -23, -98, -15, -13, -31, -31, -29, -15, -15, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.ARRAY, -33, -31, -26, -29, -98, -30, -19, -11, -20, -22, -19, -33, -30, -98, -28, -33, -25, -22, -13, -16, -29, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -127, -97, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_EQ8, -72, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, -107, -30, -34, -24, -24, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -66, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.FILE, -75, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_POSITION, -65, -75, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -65, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, -57, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, -34, Ev3Constants.Opcode.WRITE16, -57, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POWER, -97, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -97, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -71, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SPEED, 21, 24, 19, Ev3Constants.Opcode.AND32, 25, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR16, 25, 39, Ev3Constants.Opcode.XOR8, 19, 29, 24, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_APPEND, -75, -67, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, 24, 22, 24, 29, 26, 20, 24, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.XOR16, 26, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE16, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_REMOVE, 22, 26, 14, 20, 18, 11, 14, 0, 3, -2, 19, 8, 12, 4, 5, 2, -4};
    }

    static {
        A01();
        A09 = C6P.class.getSimpleName();
        A05 = C02717s.A0o;
        A06 = C02717s.A0s;
        A02 = C02717s.A0l;
        A01 = C02717s.A0k;
        A03 = C02717s.A0m;
        A00 = C02717s.A0i;
        A04 = C02717s.A0n;
        A07 = C02717s.A0t;
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A02(C7N c7n, C6F c6f, int i, String str, long j) {
        if (!A06(c7n)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), c6f.A00);
            jSONObject.put(A00(134, 13, 118), c6f.A01);
            if (j > 0) {
                jSONObject.put(A00(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY, 9, 97), LC.A06(System.currentTimeMillis() - j));
            }
            C02727t c02727t = new C02727t(str);
            c02727t.A05(jSONObject);
            c02727t.A03(1);
            c7n.A07().A9D(A00(154, 5, 17), i, c02727t);
        } catch (Throwable deLogException) {
            c7n.A07().A3S(deLogException);
        }
    }

    public static void A03(C7N c7n, C6K c6k, String str, int i, @Nullable String str2, @Nullable Long l, @Nullable Long l2) {
        if (A06(c7n)) {
            A05(c7n, c6k.A05, c6k.A06, c6k.A07, A00(186, 5, 111), str, i, str2, l, l2, null);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A04(C7N c7n, C6O c6o, boolean z) {
        if (!A06(c7n)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), c6o.A01);
            jSONObject.put(A00(134, 13, 118), c6o.A03);
            jSONObject.put(A00(104, 16, 42), c6o.A02);
            jSONObject.put(A00(159, 13, 119), c6o.A00);
            if (IK.A1o(c7n)) {
                jSONObject.put(A00(200, 3, 82), c6o.A04);
            }
            String strA00 = z ? A00(61, 10, 0) : A00(71, 11, 55);
            int i = z ? A05 : A06;
            C02727t c02727t = new C02727t(strA00);
            c02727t.A05(jSONObject);
            c02727t.A03(1);
            c7n.A07().A9D(A00(154, 5, 17), i, c02727t);
        } catch (Throwable th) {
            c7n.A07().A3S(th);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A05(C7N c7n, String str, String str2, String str3, String str4, String str5, int i, @Nullable String str6, @Nullable Long l, @Nullable Long l2, @Nullable Integer num) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A00(120, 14, 2), str);
            jSONObject.put(A00(134, 13, 118), str2);
            jSONObject.put(A00(104, 16, 42), str4);
            if (str6 != null) {
                jSONObject.put(A00(172, 14, 42), str6);
            }
            if (l != null) {
                jSONObject.put(A00(82, 22, 14), String.valueOf(l));
            }
            if (l2 != null) {
                jSONObject.put(A00(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY, 9, 97), String.valueOf(l2));
            }
            if (num != null) {
                jSONObject.put(A00(147, 7, 18), String.valueOf(num));
            }
            jSONObject.put(A00(159, 13, 119), str5);
            if (IK.A1o(c7n)) {
                jSONObject.put(A00(200, 3, 82), str3);
            }
            String message = A00(19, 19, 64);
            if (i == A03) {
                message = A00(38, 23, 64);
            } else if (i == A01) {
                message = A00(0, 19, 7);
            }
            C02727t c02727t = new C02727t(message);
            c02727t.A05(jSONObject);
            c02727t.A03(1);
            c7n.A07().A9D(A00(154, 5, 17), i, c02727t);
        } catch (Throwable th) {
            c7n.A07().A3S(th);
        }
    }

    public static boolean A06(C7N c7n) {
        int iA06;
        if (c7n.A04().A8f()) {
            iA06 = 1;
        } else {
            iA06 = IM.A06(c7n);
        }
        if (iA06 == 0) {
            return false;
        }
        return iA06 <= 0 || c7n.A08().A00() <= 1.0d / ((double) iA06);
    }
}
