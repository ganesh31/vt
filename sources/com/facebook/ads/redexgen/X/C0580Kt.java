package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Kt, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0580Kt {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_GTF, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, 32, 39, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND8, 43, Ev3Constants.Opcode.AND8};
    }

    @Nullable
    public static PackageInfo A00(C7N c7n) {
        return A01(c7n, A02(0, 19, 59));
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static PackageInfo A01(C7N c7n, String str) {
        PackageManager packageManager;
        if (TextUtils.isEmpty(str) || (packageManager = c7n.getPackageManager()) == null) {
            return null;
        }
        try {
            return packageManager.getPackageInfo(str, 1);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        } catch (RuntimeException unused2) {
            return null;
        }
    }

    public static boolean A04(C7N c7n, String str) {
        PackageInfo packageInfo = A01(c7n, str);
        return packageInfo != null;
    }
}
