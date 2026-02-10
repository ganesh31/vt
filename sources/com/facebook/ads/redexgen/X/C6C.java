package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.6C, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6C {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_F, 16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_8, 43, 39, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, 39, 39, 35, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE32_F};
    }

    public static SharedPreferences A00(C7N c7n) {
        return c7n.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(9, 34, 105), c7n), 0);
    }

    @Nullable
    public final String A03(C7N c7n) {
        return A00(c7n).getString(A01(0, 9, 110), null);
    }

    public final void A04(C7N c7n, String str) {
        SharedPreferences btSP = A00(c7n);
        btSP.edit().putString(A01(0, 9, 110), str).apply();
    }
}
