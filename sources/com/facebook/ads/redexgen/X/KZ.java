package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class KZ {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITE8, 8, 13, 23, 20, 16, 5, 29, 9, 8, Ev3Constants.Opcode.ARRAY_APPEND, 10, 19, 22, Ev3Constants.Opcode.ARRAY_APPEND, 24, 9, 23, 24, Ev3Constants.Opcode.ARRAY_APPEND, 5, 8, 23, Ev3Constants.Opcode.ARRAY_APPEND, 19, 18, 16, 29, Ev3Constants.Opcode.WRITE16};
    }

    public static void A02(Context context, String str) {
        if (AdInternalSettings.isTestMode(context)) {
            String str2 = str + A00(0, 30, 46);
        }
    }
}
