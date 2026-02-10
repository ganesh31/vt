package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Kl, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0572Kl {
    public static byte[] A00;
    public static final String A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, 8, Ev3Constants.Opcode.CP_GTEQF, 15, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT32, 15, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GT16, 15, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECTF, 15, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT8, 15, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, 1, 24, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_NEQ16, 4, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ8, 4, 8, 10, Ev3Constants.Opcode.CP_GT16, 18, 9, 14, 19, 30, Ev3Constants.Opcode.CP_LTEQ8, 3, Ev3Constants.Opcode.CP_GT16, 23, 11, 6, 30, 2, 21, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.MOVE8_32, 9, 14, 19, 30, Ev3Constants.Opcode.MOVE16_F, 11, 6, 30, 2, 21, Ev3Constants.Opcode.AND32, 4, 19, 14, 17, 14, 19, 30};
    }

    static {
        A01();
        A01 = C0572Kl.class.getSimpleName();
    }

    @SuppressLint({"CatchGeneralException"})
    public static boolean A02() {
        try {
            Class.forName(A00(46, 32, 76));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean A03() {
        try {
            Class.forName(A00(78, 38, 62));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean A04(int i, int i2) {
        return i >= 640 && i2 >= 640;
    }

    public static boolean A05(C7N c7n) {
        boolean z = false;
        try {
            PackageManager packageManager = c7n.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            boolean isUnity = true;
            ActivityInfo[] activityInfoArr = packageManager.getPackageInfo(c7n.getPackageName(), 1).activities;
            if (activityInfoArr != null) {
                int length = activityInfoArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    boolean activityDeclared = A00(78, 38, 62).equals(activityInfoArr[i].name);
                    if (!activityDeclared) {
                        i++;
                    } else {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                boolean activityDeclared2 = A03();
                if (!activityDeclared2) {
                    isUnity = false;
                }
            }
            boolean activityDeclared3 = c7n.A04().A8f();
            if (activityDeclared3) {
                String str = A00(32, 14, 8) + isUnity;
            }
            return isUnity;
        } catch (Throwable th) {
            if (c7n.A04().A8f()) {
                Log.e(A01, A00(0, 32, 118), th);
            }
            return false;
        }
    }
}
