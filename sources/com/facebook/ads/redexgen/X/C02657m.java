package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02657m {

    @VisibleForTesting
    public static SparseIntArray A00;

    @VisibleForTesting
    public static Executor A01;
    public static boolean A02;
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05 = {"lfqbOpCQc8eNVWWSF0ti", "aQ5ZOD0I", "7f7up0GBGRCd1p0enpCjG4lcj76", "dHBYXWbpLBdqteinvxBO5bOixoP3oT04", "DPNUUQYEctncegz3shse9IBb8Vdl47", "4q0rwT09y0cbatV7Yp", "6l64E9SK9p5G", "edaEIeRSccYYgTnyelVwcwdzoe4C2sfO"};
    public static final List<Integer> A06;
    public static final List<C02667n> A07;
    public static final AtomicBoolean A08;
    public static final AtomicInteger A09;
    public static final AtomicReference<C7k> A0A;
    public static final AtomicReference<InterfaceC02647l> A0B;
    public static final AtomicReference<Boolean> A0C;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 39);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A04 = new byte[]{Ev3Constants.Opcode.OUTPUT_STOP, -105, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, -32, -21, -32, -26, -27, Ev3Constants.Opcode.MAILBOX_OPEN, -29, Ev3Constants.Opcode.FILE, -27, Ev3Constants.Opcode.MAILBOX_CLOSE, -26, -105, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -105, -110, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, -57, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_READ, -97, -108, Ev3Constants.Opcode.JR_NEQ32, -98, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -108, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_LTEQ8, -66, Ev3Constants.Opcode.MAILBOX_READY, -23, Ev3Constants.Opcode.OUTPUT_RESET, -17, -101, -25, -22, -30, -101, -65, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, -16, -30, -101, Ev3Constants.Opcode.FILE, -15, -32, -23, -17, Ev3Constants.Opcode.OUTPUT_TEST, -101, -66, -22, -23, -17, -32, -13, -17, -101, -28, -18, -101, -23, -16, -25, -25, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_READ, -103, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITEF, -30, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_READY, -33, Ev3Constants.Opcode.WRITE32, -32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE32, -30, -32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_WRITEDATA, -29, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_TEST, -31, Ev3Constants.Opcode.MATH, -28, Ev3Constants.Opcode.COM_REMOVE, -31, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MATH, -32, -30, Ev3Constants.Opcode.WRITEF, -31, -26, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.JR_EQ8, -97, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.KEEP_ALIVE, -107, Ev3Constants.Opcode.CP_LTEQ8, -108, Ev3Constants.Opcode.BP_SET, -108, -106, -103, -96, Ev3Constants.Opcode.CP_LTF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -106, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.CP_LTF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.KEEP_ALIVE, -108, Ev3Constants.Opcode.KEEP_ALIVE, -101, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.BP0, -102, -101, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.BP_SET, -99, Ev3Constants.Opcode.BP_SET, -107, -101, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LTF, -108, -57, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -65, Ev3Constants.Opcode.ARRAY_READ, -72, -66, -67, Ev3Constants.Opcode.JR_EQF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_APPEND, -74, Ev3Constants.Opcode.JR_EQF, -108, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -67, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.FILENAME, -72, Ev3Constants.Opcode.ARRAY_READ, -73, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ8, -65, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.JR_EQF, -97, Ev3Constants.Opcode.COM_WRITEDATA, -67, -65, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.JR_GTEQ32, -66, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.JR_GTEQ32, -66, -65, -68, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.JR_GTEQ32, -65, Ev3Constants.Opcode.COM_READY, -65, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.BP0, -27, 24, 3, 5, 16, 20, 9, 15, 14, Ev3Constants.Opcode.FILE, 19, 8, 15, 21, 12, 4, Ev3Constants.Opcode.FILE, 14, 15, 20, Ev3Constants.Opcode.FILE, 8, 1, 16, 16, 5, 14, Ev3Constants.Opcode.FILE, 8, 5, 18, 5, Ev3Constants.Opcode.WRITE32, -101, -105, -106, Ev3Constants.Opcode.READ32, -71, -66, -70, Ev3Constants.Opcode.ARRAY_READ, -72, -70, Ev3Constants.Opcode.OUTPUT_STOP, -70, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_APPEND, -57, Ev3Constants.Opcode.FILE, -28, 9, 1, 10, -69, -33, 0, -3, 16, 2, -69, -32, 17, 0, 9, 15, -69, 18, 4, 15, 3, -69, 14, 16, -3, 15, 20, 11, 0, -69, Ev3Constants.Opcode.MAILBOX_OPEN, -69, Ev3Constants.Opcode.READF, -26, -26, -105, -28, Ev3Constants.Opcode.MAILBOX_OPEN, -27, -16, -105, Ev3Constants.Opcode.MAILBOX_READY, -19, Ev3Constants.Opcode.MAILBOX_READY, -27, -21, -22, -105, -26, Ev3Constants.Opcode.MAILBOX_CLOSE, -105, -22, -20, Ev3Constants.Opcode.MAILBOX_WRITE, -21, -16, -25, Ev3Constants.Opcode.MAILBOX_READY, -105, Ev3Constants.Opcode.MAILBOX_READ, -26, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -105, -101, -99, -104, -99, -102, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -102, -104, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READ, -96, -96, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POLARITY, -96, -21, -8, -3, -24, -19, -18, -3, -18, -20, -3, -14, -8, -9, -24, 0, -8, -24, -4, -14, -16, -9, -22, -11, -24, -19, -22, -3, -22, -24, -11, -8, -16, -16, -14, -9, -16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_WRITE, -57, Ev3Constants.Opcode.ARRAY_APPEND, -57, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ32, -2, 13, 6, 6, -3, 4, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_READY, -57, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ32, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_GET, -30, -27, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, Ev3Constants.Opcode.MAILBOX_WRITE};
    }

    static {
        A04();
        A00 = new SparseIntArray();
        A03 = false;
        A0B = new AtomicReference<>();
        A0A = new AtomicReference<>();
        A01 = Executors.newSingleThreadExecutor();
        A06 = Arrays.asList(10, 50, 100, 1000);
        A07 = Collections.synchronizedList(new ArrayList());
        A09 = new AtomicInteger();
        A08 = new AtomicBoolean();
        A0C = new AtomicReference<>();
        A02 = false;
    }

    public static int A00(String str, int i, C7N c7n) {
        if ((A01(457, 7, 71).equals(str) && C02717s.A1z == i) || A01(422, 5, 56).equals(str) || A01(437, 6, 113).equals(str)) {
            return 200;
        }
        if (A01(386, 36, 98).equals(str)) {
            return 50;
        }
        if (A01(371, 15, 18).equals(str)) {
            return IM.A05(c7n);
        }
        if (A05[3].charAt(3) != 'Y') {
            throw new RuntimeException();
        }
        A05[7] = "MSKlPe4okWTggpeViHGlBF3nlCraGBz9";
        return -1;
    }

    public static /* synthetic */ List A02() {
        List<C02667n> list = A07;
        String[] strArr = A05;
        if (strArr[4].length() == strArr[0].length()) {
            throw new RuntimeException();
        }
        A05[1] = "TV2BvPAOYvnRV0R5I88rwwfNZOOU8";
        return list;
    }

    public static void A05(C7N c7n, int i, int i2) {
        c7n.A07().A9C(A01(427, 10, 60), C02717s.A2W, new C02727t(A01(338, 33, 80) + i, A01(87, 9, 13) + i2));
    }

    @Deprecated
    public static void A06(@Nullable C7N c7n, String str, int i, C02727t c02727t) {
        if (c7n == null) {
            A0F(new RuntimeException(A01(48, 39, 84)));
            return;
        }
        C7M.A01(c7n.A01());
        if (A02 && c02727t.A00() == 0) {
            A0D(new RuntimeException(A01(96, 44, 70) + str + A01(31, 16, 8) + i, c02727t));
        }
        try {
            if (A0I(c7n, str, i, Math.random(), c02727t)) {
                A09(c7n, str, i, c02727t);
            }
        } catch (Throwable t) {
            A0F(t);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    @Deprecated
    public static void A07(C7N c7n, String str, int i, C02727t c02727t) {
        try {
            c02727t.A03(2);
            c02727t.A08(false);
            c02727t.A04(1);
            if (IM.A0Q(c7n)) {
                c02727t.A06(true);
            } else {
                c02727t.A06(false);
            }
            A06(c7n, str, i, c02727t);
        } catch (Throwable t) {
            A0F(t);
        }
    }

    @Deprecated
    public static void A08(C7N c7n, String str, int i, C02727t c02727t) {
        try {
            c02727t.A03(2);
            c02727t.A06(false);
            A06(c7n, str, i, c02727t);
        } catch (Throwable t) {
            A0F(t);
        }
    }

    public static void A09(C7N c7n, String str, int i, C02727t c02727t) {
        synchronized (C02657m.class) {
            if (!A03) {
                int iA01 = IM.A01(c7n);
                int threshold = A09.getAndIncrement();
                if (threshold < iA01 - 1) {
                    A07.add(new C02667n(str, i, c02727t));
                } else if (A09.get() == iA01) {
                    A07.add(new C02667n(A01(427, 10, 60), C02717s.A2T, new C02727t(A01(140, 42, 0) + str + A01(47, 1, 19) + i)));
                }
            } else {
                A0A(c7n, str, i, c02727t, true);
            }
        }
    }

    public static void A0A(C7N c7n, String str, int i, C02727t c02727t, boolean z) throws Throwable {
        InterfaceC02647l interfaceC02647l = A0B.get();
        boolean z2 = interfaceC02647l != null && interfaceC02647l.A8t();
        if (A08.get() || z2) {
            int iA00 = c02727t.A00();
            String strA01 = A01(289, 17, 46);
            String strA012 = A01(31, 16, 8);
            if (iA00 == 0) {
                Log.e(strA01, A01(182, 37, 40) + str + strA012 + i, c02727t);
            } else {
                Log.i(strA01, A01(306, 32, 116) + str + strA012 + i + A01(19, 12, 63) + c02727t.getMessage() + A01(0, 19, 80) + c02727t.A02());
            }
        }
        XT xt = new XT(c7n, str, i, c02727t, interfaceC02647l);
        if (z) {
            A01.execute(xt);
        } else {
            xt.run();
        }
    }

    public static void A0C(C0895Xb c0895Xb, InterfaceC02647l interfaceC02647l, C7k c7k, boolean z) {
        A0A.set(c7k);
        A0B.set(interfaceC02647l);
        A08.set(z);
        synchronized (C02657m.class) {
            if (!A03) {
                A03 = true;
                A01.execute(new XU(c0895Xb));
            }
        }
    }

    public static void A0D(final RuntimeException runtimeException) {
        if (A02) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.facebook.ads.redexgen.X.7j
                @Override // java.lang.Runnable
                public final void run() {
                    throw runtimeException;
                }
            });
        }
    }

    @Deprecated
    public static void A0E(Throwable th) {
        if (A02) {
            A0D(new RuntimeException(A01(256, 33, 121), th));
        }
    }

    public static void A0F(Throwable th) {
        Log.e(A01(289, 17, 46), A01(219, 37, 51), th);
        if (A02) {
            A0D(new RuntimeException(th));
        }
    }

    public static boolean A0H(C7N c7n) {
        Boolean shouldLogFunnelEvents = A0C.get();
        if (shouldLogFunnelEvents != null) {
            return shouldLogFunnelEvents.booleanValue();
        }
        return IM.A0A(c7n) != 0;
    }

    @SuppressLint({"CatchGeneralException"})
    @VisibleForTesting
    public static boolean A0I(C7N c7n, String str, int i, double d, C02727t c02727t) {
        double d2;
        int additionalDebugLoggingSamplingPercentage;
        try {
            int iA04 = IM.A04(c7n);
            if (iA04 < 1) {
                return false;
            }
            HashMap<String, Integer> blackListEventsHashMap = IM.A0M(c7n);
            Set<String> additionalDebugLoggingBlackList = blackListEventsHashMap.keySet();
            String str2 = str + A01(47, 1, 19) + i;
            boolean zContains = additionalDebugLoggingBlackList.contains(str2);
            if (zContains) {
                Integer num = blackListEventsHashMap.get(str2);
                int additionalDebugLoggingSamplingPercentage2 = num != null ? num.intValue() : -1;
                if (additionalDebugLoggingSamplingPercentage2 == 0) {
                    return false;
                }
                if (additionalDebugLoggingSamplingPercentage2 > 0) {
                    return d <= 1.0d / ((double) additionalDebugLoggingSamplingPercentage2);
                }
                if (IM.A03(c7n) < 1) {
                    return false;
                }
                d2 = (iA04 * r0) / 10000.0d;
            } else if (!c02727t.A09()) {
                d2 = 0.0d;
            } else {
                d2 = iA04 / 100.0d;
            }
            double dA00 = c7n.A08().A00();
            if (A01(422, 5, 56).equals(str)) {
                if (c7n.A04().A8f()) {
                    return true;
                }
                int additionalDebugLoggingSamplingPercentage3 = IM.A06(c7n);
                if (additionalDebugLoggingSamplingPercentage3 == 0) {
                    return false;
                }
                if (additionalDebugLoggingSamplingPercentage3 > 0) {
                    double d3 = 1.0d / additionalDebugLoggingSamplingPercentage3;
                    return zContains ? dA00 <= d3 * d2 : dA00 <= d3;
                }
            }
            if (A01(457, 7, 71).equals(str) && C02717s.A1z == i) {
                if (!A08.get()) {
                    additionalDebugLoggingSamplingPercentage = IM.A0E(c7n);
                } else {
                    additionalDebugLoggingSamplingPercentage = 1;
                }
                if (additionalDebugLoggingSamplingPercentage == 0) {
                    return false;
                }
                if (additionalDebugLoggingSamplingPercentage > 0) {
                    double d4 = 1.0d / additionalDebugLoggingSamplingPercentage;
                    if (zContains) {
                        return dA00 <= d4 * d2;
                    }
                    String[] strArr = A05;
                    if (strArr[4].length() == strArr[0].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A05;
                    strArr2[4] = "UCVKOFALDBGOqUDhQrKLO3Bmgt3EZK";
                    strArr2[0] = "0av5HRm0swjvR429TUKJ";
                    return dA00 <= d4;
                }
            }
            if (A01(437, 6, 113).equals(str)) {
                if (IM.A0S(c7n) && c02727t.A0A()) {
                    return !zContains || d >= 1.0d - d2;
                }
                Boolean bool = A0C.get();
                if (bool != null) {
                    return bool.booleanValue();
                }
                int additionalDebugLoggingSamplingPercentage4 = IM.A0A(c7n);
                if (additionalDebugLoggingSamplingPercentage4 == 0) {
                    A0C.set(false);
                    return false;
                }
                if (additionalDebugLoggingSamplingPercentage4 > 0) {
                    double d5 = 1.0d / additionalDebugLoggingSamplingPercentage4;
                    return zContains ? dA00 <= d5 * d2 : dA00 <= d5;
                }
            }
            if (A01(443, 14, 63).equals(str)) {
                if (c7n.A04().A8f()) {
                    return true;
                }
                int additionalDebugLoggingSamplingPercentage5 = IM.A0B(c7n);
                if (additionalDebugLoggingSamplingPercentage5 == 0) {
                    return false;
                }
                if (additionalDebugLoggingSamplingPercentage5 > 0) {
                    double d6 = 1.0d / additionalDebugLoggingSamplingPercentage5;
                    return zContains ? dA00 <= d6 * d2 : dA00 <= d6;
                }
            }
            return d >= 1.0d - d2;
        } catch (Throwable t) {
            A0F(t);
            return false;
        }
    }

    @VisibleForTesting
    public static boolean A0J(C7N c7n, String str, int i, C02727t c02727t) {
        if (!IM.A0P(c7n)) {
            return true;
        }
        int customLimit = A00.get(i);
        int eventsLimit = IM.A00(c7n);
        if (c02727t.A01() != -1) {
            eventsLimit = c02727t.A01();
        } else {
            int currentCounter = A00(str, i, c7n);
            if (eventsLimit < currentCounter) {
                eventsLimit = currentCounter;
            }
        }
        if (customLimit >= eventsLimit) {
            if (A06.contains(Integer.valueOf(customLimit))) {
                boolean zA0B = c02727t.A0B();
                if (A05[3].charAt(3) != 'Y') {
                    throw new RuntimeException();
                }
                String[] strArr = A05;
                strArr[5] = "DtDXz8TrFQQZw1pkgy";
                strArr[2] = "wKGFu6BM2pQR03pr0dyvmA98nTz";
                if (zA0B) {
                    A05(c7n, i, customLimit);
                }
            }
            A00.put(i, customLimit + 1);
            return true;
        }
        A00.put(i, customLimit + 1);
        return false;
    }
}
