package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.Thread;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.8G, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C8G {
    public static boolean A00;
    public static boolean A01;
    public static byte[] A02;
    public static String[] A03 = {"qrNp1wG", "4f9SKAEMWw8LBpPH9ClfYFaSVVluVAOE", "62aVnpwn360RV3u8SEcmxFYidJmBvefX", "Gce9ySP9MgoEln4cNVrEo5sJO8CSkBrv", "GAv6eBsy68sSiadtgyjEU9blJSusD372", "OMedkGV5dbFzDsS0dZcen", "wlEAAxVLaYYUt0VSnPi", "2B4l1t7rFez9Iyb0KdS6JKEUq9HBo8Fu"};
    public static final AtomicBoolean A04;
    public static final AtomicBoolean A05;
    public static final AtomicBoolean A06;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[1].charAt(3) == 'A') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[4] = "IDfTBPjSyvL4biEe7dLkbKSavqcQmadb";
            strArr[2] = "Oy3yacq1X2KDRnpIDSUXWs28RTZJmhMt";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 60);
            i4++;
        }
    }

    public static void A03() {
        A02 = new byte[]{Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ16, -12, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ8, -12, Ev3Constants.Opcode.READ16, -66, -70, -71, -19, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MAILBOX_CLOSE, -26, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_CLOSE, -20, -17, -25, -22, -29, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -70, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_OPEN, -29, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, -23, Ev3Constants.Opcode.COM_READY, -29, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.TIMER_READ_US, -30, -29, Ev3Constants.Opcode.COM_READY, -31, -29, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READ, -24, Ev3Constants.Opcode.COM_WRITEDATA, -28, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, -22, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MAILBOX_READ, -33, Ev3Constants.Opcode.MAILBOX_READ, -27, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, -21, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, -110, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, -31, -31, Ev3Constants.Opcode.MAILBOX_READ, -33, Ev3Constants.Opcode.MAILBOX_OPEN, -97, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_READY, -34, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE32, -73, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READY, -105, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, -29, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READ, -110, -105, Ev3Constants.Opcode.BP1, -68, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.WRITEF, -34, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ32, -30, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.BP1, -32, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_TEST, -30, -105, -66, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.FILENAME, -31, -33, -24, -33, -20, -29, Ev3Constants.Opcode.MAILBOX_CLOSE, -9, -4, -9, 2, -9, -17, -6, -9, 8, -13, 5, 10, 5, 16, 5, -3, 8, 5, 22, 1, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, -68, 10, 11, 16, -68, -1, -3, 8, 8, 1, 0, Ev3Constants.Opcode.READ32};
    }

    static {
        A03();
        A06 = new AtomicBoolean();
        A04 = new AtomicBoolean();
        A05 = new AtomicBoolean();
    }

    public static InterfaceC0555Jr A00() {
        return new XM();
    }

    public static K7 A01(C0895Xb c0895Xb) {
        return new XL(c0895Xb);
    }

    public static void A04(AudienceNetworkAds.InitListener initListener, AudienceNetworkAds.InitResult initResult) {
        LF.A01.execute(new XN(initListener, initResult));
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A06(C0895Xb c0895Xb) {
        if (IM.A0P(c0895Xb) && !A05.getAndSet(true)) {
            try {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = new C02627i(Thread.getDefaultUncaughtExceptionHandler(), c0895Xb, new XJ());
                Thread.setDefaultUncaughtExceptionHandler(defaultUncaughtExceptionHandler);
            } catch (Exception e) {
                c0895Xb.A07().A9C(A02(181, 7, 62), C02717s.A1X, new C02727t(e));
            }
        }
    }

    public static void A07(C0895Xb c0895Xb) {
        A0G(c0895Xb, null, null, 3);
    }

    public static void A08(C0895Xb c0895Xb) {
        A0G(c0895Xb, null, null, 3);
    }

    public static void A09(C0895Xb c0895Xb) {
        if (IK.A1j(c0895Xb)) {
            A0E(c0895Xb, 0);
        }
        if (IK.A1q(c0895Xb)) {
            A0B(c0895Xb);
        }
    }

    public static void A0A(C0895Xb c0895Xb) {
        if (IK.A1k(c0895Xb)) {
            A0F(c0895Xb, null, 3);
        }
    }

    public static void A0B(C0895Xb c0895Xb) {
        LQ.A06.execute(new XO(c0895Xb));
    }

    public static void A0C(C0895Xb c0895Xb) {
        C02657m.A0C(c0895Xb, new XI(c0895Xb), new XS(), BuildConfigApi.isDebug());
        c0895Xb.A09();
    }

    public static void A0E(C0895Xb c0895Xb, int i) {
        C7M.A01(c0895Xb);
        if (A04.getAndSet(true)) {
            return;
        }
        if (AdInternalSettings.isDebugBuild() || AdInternalSettings.isDebuggerOn()) {
            JO.A02();
        }
        A06(c0895Xb);
        K4.A00(IK.A0m(c0895Xb), BuildConfigApi.isDebug(), A00(), A01(c0895Xb));
        AnonymousClass67.A03(IK.A03(c0895Xb));
        QY.A09(new XK(c0895Xb));
        if (i == 3) {
            Log.e(A02(8, 17, 60), A02(89, 89, 45));
            c0895Xb.A07().A9V(A02(178, 3, 33), C02717s.A0R, new C02727t(A02(198, 24, 96)));
        }
        ActivityUtils.A04(c0895Xb, AudienceNetworkActivity.class);
        LQ.A05(c0895Xb);
        C0525Il.A05(c0895Xb);
        C01040u.A01(c0895Xb);
        if (IK.A0x(c0895Xb)) {
            AnonymousClass54.A00(c0895Xb);
        }
        if (IK.A1Q(c0895Xb)) {
            XA.A02().A7Z(c0895Xb);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A0F(C0895Xb c0895Xb, @Nullable AudienceNetworkAds.InitListener initListener, int i) {
        C7M.A01(c0895Xb);
        boolean z = false;
        synchronized (C8G.class) {
            boolean execute = A00;
            if (!execute) {
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        boolean execute2 = A01;
                        if (!execute2) {
                            A01 = true;
                            z = true;
                        }
                    }
                } else {
                    A00 = true;
                    z = true;
                }
            }
        }
        if (z) {
            A0E(c0895Xb, i);
            LQ.A08.execute(new XP(c0895Xb, initListener));
        } else {
            if (i != 1) {
                return;
            }
            String strA02 = A02(51, 38, 53);
            if (initListener != null) {
                A04(initListener, new C8F(true, strA02));
            } else {
                Log.w(A02(8, 17, 60), strA02);
            }
        }
    }

    public static void A0G(C0895Xb c0895Xb, @Nullable MultithreadedBundleWrapper multithreadedBundleWrapper, @Nullable AudienceNetworkAds.InitListener initListener, int i) {
        JO.A05(A02(188, 10, 82), A02(25, 26, 51), A02(0, 8, 87));
        QY.A06();
        A0F(c0895Xb, initListener, i);
    }

    public static synchronized boolean A0H() {
        return A00;
    }
}
