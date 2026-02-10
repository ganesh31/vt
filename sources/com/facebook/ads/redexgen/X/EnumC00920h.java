package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC00920h {
    A03,
    A02,
    A04;

    public static byte[] A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, 32, 32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT8, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_EQF};
    }

    static {
        A02();
    }

    public static EnumC00920h A00(String str) {
        if (TextUtils.isEmpty(str)) {
            return A03;
        }
        try {
            return valueOf(str.toUpperCase(Locale.US));
        } catch (IllegalArgumentException unused) {
            return A03;
        }
    }
}
