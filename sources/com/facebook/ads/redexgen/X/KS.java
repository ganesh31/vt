package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import gnu.expr.Declaration;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: assets/audience_network.dex */
public final class KS {
    public static byte[] A00;
    public static String[] A01 = {"HfGv3264Bq2TQ34NqRtE4P30TXR", "AZVpgJ8fi5FDz5AiC", "FCmmf0GU", "NGZF99o8OEHjBvmOxlLxN", "MEp80XUn5zKurDhCJ73", "hVp2plT6ulDLwck", "CErebgOhZelO8plRL7vU3", "v0a34uu5Y8rm3tpqkSr554RtUBdvL4ru"};

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Ev3Constants.Opcode.COM_READDATA, -17, -4, -75, 2, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 1, 2, -17, 0, 2, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.WRITEF, 3, -14, -9, -13, -4, -15, -13, Ev3Constants.Opcode.MAILBOX_READY, -13, 2, 5, -3, 0, -7, Ev3Constants.Opcode.WRITEF, -15, 2, -9, 4, -9, 2, 7, -68, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.MAILBOX_TEST, -17, -7, -13, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 1, 3, 0, -13, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 2, -10, -17, 2, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -9, 2, -75, 1, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -9, -4, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 7, -3, 3, 0, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.WRITEF, -4, -14, 0, -3, -9, -14, Ev3Constants.Opcode.MAILBOX_TEST, -17, -4, -9, -12, -13, 1, 2, -68, 6, -5, -6, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -12, -9, -6, -13, -68, -15, -19, -20, 32, 15, 20, 16, 25, 14, 16, -7, 16, 31, Ev3Constants.Opcode.OR32, 26, 29, 22, -26, -13, -28, -26, -24, -7, -18, -5, -18, -7, -2, 24, Ev3Constants.Opcode.AND16, 27, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, 32, 27, -27, 32, Ev3Constants.Opcode.AND16, 43, 28, Ev3Constants.Opcode.AND16, 43, -27, 24, 26, 43, 32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND16, -27, 13, 0, -4, 14, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, -57, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE8, -57, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_SPEED, -75, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -70, -74, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_READ, -32, -16, -19, -11, -15, -29, -16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ32, -23, -25, -14, -14, -21, -8, Ev3Constants.Opcode.WRITEF, -22, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -71, -65, -97, -70, -74, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -71, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -57, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_TEST, -100, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_WRITEDATA, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEDATA, -100, -28, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_TEST, -30, -18, -20, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -27, -32, -30, -28, -31, -18, -18, -22, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -22, -32, -13, -32, -19, -32, Ev3Constants.Opcode.OUTPUT_POLARITY, -74, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_SPEED, -72, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TEST, -69, Ev3Constants.Opcode.OUTPUT_STOP, -72, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_START, -13, -17, -70, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, -74, -66, -73, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_START, -69, -65, -73, -73, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_READ, -65, -34, -22, -22, -26, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_SPEED, -26, -30, Ev3Constants.Opcode.COM_WRITEFILE, -17, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.MAILBOX_CLOSE, -27, -27, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.MAILBOX_WRITE, -27, -29, Ev3Constants.Opcode.OUTPUT_SPEED, -23, -22, -27, -24, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.COM_WRITEFILE, -26, -26, -23, Ev3Constants.Opcode.OUTPUT_SPEED, -67, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READ8, -67, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, -69, -75, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE16, -57, -68, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR16, 22, Ev3Constants.Opcode.RL32, -29, 28, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND8, 28, Ev3Constants.Opcode.OR16, 26, -29, 24, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, 12, -1, -5, 13, -22, 15, 6, -5};
    }

    static {
        A04();
    }

    public static Intent A00(Uri uri) {
        Intent intent = new Intent(A03(118, 26, 123), uri);
        intent.setComponent(null);
        if (Build.VERSION.SDK_INT >= 15) {
            intent.setSelector(null);
        }
        return intent;
    }

    @VisibleForTesting
    public static Intent A01(C0896Xc c0896Xc, Uri uri) {
        Intent intentA00 = A00(uri);
        intentA00.addCategory(A03(144, 33, 39));
        intentA00.addFlags(Declaration.IS_DYNAMIC);
        intentA00.putExtra(A03(206, 34, 41), c0896Xc.getPackageName());
        intentA00.putExtra(A03(278, 14, 8), false);
        if (IK.A1U(c0896Xc)) {
            if (A03(292, 2, 81).equals(uri.getScheme())) {
                intentA00.setPackage(A03(259, 19, 67));
            }
        }
        return intentA00;
    }

    public static Intent A02(C0896Xc c0896Xc, Uri uri) {
        Intent intentA00 = A00(uri);
        intentA00.setPackage(A03(240, 19, 50));
        intentA00.putExtra(A03(187, 8, 74), c0896Xc.getPackageName());
        intentA00.putExtra(A03(354, 7, 31), true);
        return intentA00;
    }

    private void A05(C0896Xc c0896Xc, Uri uri) throws KE {
        KG.A0B(c0896Xc, A01(c0896Xc, uri));
    }

    private final void A06(C0896Xc c0896Xc, Uri uri) throws KQ, KE {
        if (A0C(c0896Xc)) {
            if (IK.A1n(c0896Xc)) {
                Intent intent = A02(c0896Xc, uri);
                if (KG.A0C(c0896Xc, intent)) {
                    return;
                }
            }
            Intent intentA01 = A01(c0896Xc, uri);
            intentA01.setPackage(A03(240, 19, 50));
            KG.A0B(c0896Xc, intentA01);
            return;
        }
        throw new KQ();
    }

    private void A07(C0896Xc c0896Xc, Uri uri, String str) {
        AdActivityIntent adActivityIntentA04 = KG.A04(c0896Xc);
        adActivityIntentA04.addFlags(Declaration.IS_DYNAMIC);
        adActivityIntentA04.putExtra(A03(376, 8, 90), EnumC0548Jj.A02);
        adActivityIntentA04.putExtra(A03(177, 10, 66), uri.toString());
        adActivityIntentA04.putExtra(A03(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 11, 15), str);
        adActivityIntentA04.putExtra(A03(294, 11, 22), System.currentTimeMillis());
        try {
            KG.A09(c0896Xc, adActivityIntentA04);
        } catch (KE e) {
            Throwable cause = e.getCause();
            Throwable cause2 = e;
            if (cause != null) {
                cause2 = e.getCause();
            }
            c0896Xc.A07().A9C(A03(107, 11, 73), C02717s.A0D, new C02727t(cause2));
            Log.e(A03(90, 17, 111), A03(0, 90, 82), cause2);
        }
    }

    private final void A08(C0896Xc c0896Xc, Uri uri, String str) throws KE {
        boolean zA05 = IL.A05(c0896Xc);
        boolean isInAppBrowserEnabled = A0B(uri);
        if (isInAppBrowserEnabled && zA05) {
            A07(c0896Xc, uri, str);
        } else {
            c0896Xc.A0E().A8M(zA05);
            A05(c0896Xc, uri);
        }
    }

    public static void A09(KS ks, C0896Xc c0896Xc, Uri uri, String str) {
        ks.A0D(c0896Xc, uri, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void A0A(com.facebook.ads.redexgen.X.KS r5, com.facebook.ads.redexgen.X.C0896Xc r6, android.net.Uri r7, java.lang.String r8) throws com.facebook.ads.redexgen.X.KE {
        /*
            boolean r0 = A0B(r7)
            if (r0 == 0) goto L31
            java.lang.String r3 = r7.getHost()
            r2 = 361(0x169, float:5.06E-43)
            r1 = 15
            r0 = 121(0x79, float:1.7E-43)
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L31
            r4 = 1
        L1b:
            java.lang.String r3 = r7.getScheme()
            r2 = 348(0x15c, float:4.88E-43)
            r1 = 6
            r0 = 20
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L33
            if (r4 == 0) goto L3b
            goto L33
        L31:
            r4 = 0
            goto L1b
        L33:
            r5.A06(r6, r7)     // Catch: com.facebook.ads.redexgen.X.KQ -> L37
            goto L3e
        L37:
            r5.A08(r6, r7, r8)
            goto L3e
        L3b:
            r5.A08(r6, r7, r8)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.KS.A0A(com.facebook.ads.redexgen.X.KS, com.facebook.ads.redexgen.X.Xc, android.net.Uri, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean A0B(android.net.Uri r5) {
        /*
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            r0 = 24
            if (r1 < r0) goto L38
            android.security.NetworkSecurityPolicy r0 = android.security.NetworkSecurityPolicy.getInstance()
            boolean r3 = r0.isCleartextTrafficPermitted()
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.KS.A01
            r0 = 1
            r1 = r2[r0]
            r0 = 4
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L61
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.KS.A01
            java.lang.String r1 = "9DaYNTGnU6m41BFJKxw5hEDOoLHVmNBK"
            r0 = 7
            r2[r0] = r1
            if (r3 != 0) goto L38
            android.security.NetworkSecurityPolicy r1 = android.security.NetworkSecurityPolicy.getInstance()
            java.lang.String r0 = r5.getHost()
            boolean r0 = r1.isCleartextTrafficPermitted(r0)
            if (r0 == 0) goto L5f
        L38:
            r0 = 1
        L39:
            java.lang.String r3 = r5.getScheme()
            if (r0 == 0) goto L4e
            r2 = 305(0x131, float:4.27E-43)
            r1 = 4
            r0 = 19
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L5d
        L4e:
            r2 = 343(0x157, float:4.8E-43)
            r1 = 5
            r0 = 25
            java.lang.String r0 = A03(r2, r1, r0)
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 == 0) goto L5e
        L5d:
            r4 = 1
        L5e:
            return r4
        L5f:
            r0 = 0
            goto L39
        L61:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.KS.A0B(android.net.Uri):boolean");
    }

    private boolean A0C(C0896Xc c0896Xc) throws SecurityException {
        Intent playStoreIntent = new Intent(A03(118, 26, 123), KT.A00(A03(309, 34, 58)));
        Iterator<ResolveInfo> it = c0896Xc.getPackageManager().queryIntentActivities(playStoreIntent, 0).iterator();
        while (it.hasNext()) {
            if (it.next().activityInfo.applicationInfo.packageName.equals(A03(240, 19, 50))) {
                return true;
            }
        }
        return false;
    }

    private final boolean A0D(C0896Xc c0896Xc, Uri uri, String str) {
        return KG.A0E(c0896Xc, uri, str);
    }

    public static boolean A0E(KS ks, C0896Xc c0896Xc, Uri uri, String str) {
        try {
            A0A(ks, c0896Xc, uri, str);
            return true;
        } catch (KE e) {
            Throwable cause = e.getCause();
            Throwable cause2 = e;
            if (cause != null) {
                cause2 = e.getCause();
            }
            c0896Xc.A07().A9C(A03(107, 11, 73), C02717s.A05, new C02727t(cause2));
            return false;
        }
    }
}
