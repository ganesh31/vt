package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.8H, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C8H {
    public static byte[] A00;
    public static String[] A01 = {"Zl9Gy", "71kQi3IibsstuH4HIc9NqplK3KKhyeB5", "mg3crekamZV3aPoxR2E4kv0bqU3kjrTA", "tDWcsuqYwEAdFujtzhVkOh2ka7NI4A0", "PNHzgcYnRnalJ1JX3eWvzB80MfZWvl", "qlQSSPcQAlkQmsVxSKI5q3x7hOoP3mTT", "zrCnzE5ZwKYUMsAQc774FEfNlTnoEqKy", "Bh9hDulTgnsRRUxUYqeR6BXC7"};
    public static final String A02;
    public static final AtomicBoolean A03;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{19, 39, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTF, 7, Ev3Constants.Opcode.MOVE32_32, 43, Ev3Constants.Opcode.MOVE8_32, 7, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, 7, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, 7, Ev3Constants.Opcode.SELECTF, 31, 29, 14, Ev3Constants.Opcode.OR16, 21, 24, 16, 43, 32, Ev3Constants.Opcode.AND16, 28, 17, -34, 10, 16, 7, -1, -69, 9, 10, 15, -69, -4, -1, -1, -69, 11, -4, 13, -4, 8, 0, 15, 0, 13, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -65, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ32, -3, 27, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.INIT_BYTES, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR32, 31, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, 7, -24, -6, -2, 13, 8, -4, 16, 6, 23, 2, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GT8, 43, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL32, 10, 11, 8, 27, 13, 5, 28, 7, 18, 27, 11, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.AND32, 27, 31, 23, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, 32, 23, 17, Ev3Constants.Opcode.OR16, 24, 24, Ev3Constants.Opcode.AND16, 23, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_8};
    }

    static {
        A06();
        A02 = C8H.class.getSimpleName();
        A03 = new AtomicBoolean();
    }

    public static int A00() {
        return TimeZone.getDefault().getRawOffset();
    }

    public static long A01(C7N c7n) {
        try {
            PackageManager packageManager = c7n.getPackageManager();
            if (packageManager == null) {
                return -1L;
            }
            return new File(packageManager.getApplicationInfo(c7n.getPackageName(), 0).publicSourceDir).length();
        } catch (Exception e) {
            if (A03.compareAndSet(false, true)) {
                c7n.A07().A9C(A02(144, 7, 117), C02717s.A1E, new C02727t(e));
            }
            return -1L;
        }
    }

    @Nullable
    public static String A03(Context context) throws NoSuchFieldException {
        try {
            Field buildType = Class.forName(context.getPackageName() + A02(0, 12, 124)).getDeclaredField(A02(37, 10, 99));
            return (String) buildType.get(null);
        } catch (Exception unused) {
            return A02(94, 3, 80);
        }
    }

    public static String A04(Context context) throws NoSuchFieldException {
        try {
            Field buildType = Class.forName(context.getPackageName() + A02(0, 12, 124)).getDeclaredField(A02(71, 5, 1));
            return String.valueOf(buildType.getBoolean(null));
        } catch (Exception unused) {
            return A02(94, 3, 80);
        }
    }

    public static String A05(C7N c7n) throws JSONException, NoSuchFieldException {
        JSONObject jSONObject = new JSONObject();
        A07(c7n, jSONObject, A02(174, 6, WorkQueueKt.MASK), String.valueOf(A08()));
        A07(c7n, jSONObject, A02(97, 8, 52), String.valueOf(A01(c7n)));
        A07(c7n, jSONObject, A02(180, 15, 73), String.valueOf(A00()));
        A07(c7n, jSONObject, A02(105, 18, 113), String.valueOf(KB.A01(c7n)));
        A07(c7n, jSONObject, A02(161, 13, 111), String.valueOf(A09(c7n)));
        A07(c7n, jSONObject, A02(133, 11, 61), A04(c7n));
        A07(c7n, jSONObject, A02(123, 10, 96), A03(c7n));
        return jSONObject.toString();
    }

    public static void A07(C7N c7n, JSONObject jSONObject, String str, @Nullable String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            if (c7n.A04().A8f()) {
                Log.e(A02, A02(47, 24, 50), e);
            }
        }
    }

    public static boolean A08() {
        String str = Build.FINGERPRINT;
        String strA02 = A02(144, 7, 117);
        if (!str.contains(strA02) && !Build.FINGERPRINT.startsWith(A02(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 7, 93))) {
            String str2 = Build.MODEL;
            String strA022 = A02(151, 10, 100);
            boolean zContains = str2.contains(strA022);
            String[] strArr = A01;
            if (strArr[2].charAt(18) != strArr[1].charAt(18)) {
                String[] strArr2 = A01;
                strArr2[2] = "pyp5tHHiNqtWEHhOUDcaxWXpzbT8klnO";
                strArr2[1] = "oLUMgMxReJrH8Y2AxnJ9tXY49GWGMSpB";
                if (!zContains) {
                    String str3 = Build.MODEL;
                    if (A01[3].length() == 31) {
                        A01[3] = "kPRAmUopJCVKL3kgnj9rN6E7NTwJXhY";
                        if (!str3.contains(A02(76, 8, 123)) && !Build.MODEL.contains(A02(12, 25, 126)) && !Build.MANUFACTURER.contains(A02(84, 10, 77)) && ((!Build.BRAND.startsWith(strA02) || !Build.DEVICE.startsWith(strA02)) && !strA022.equals(Build.PRODUCT))) {
                            return false;
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    public static boolean A09(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }
}
