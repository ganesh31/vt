package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Build;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class IL {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_EQ32, 127, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, 127, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GT8, 127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, 127, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GT16, 127, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, 127, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.PORT_CNV_INPUT, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_EQF};
    }

    public static boolean A02(Context context) {
        return IK.A0P(context).A2N(A00(0, 47, 108), true);
    }

    public static boolean A03(Context context) {
        return IK.A0P(context).A2N(A00(47, 47, 115), false);
    }

    public static boolean A04(Context context) {
        return IK.A0P(context).A2N(A00(139, 46, 114), false);
    }

    public static boolean A05(Context context) {
        return Build.VERSION.SDK_INT >= 19 && IK.A0P(context).A2N(A00(185, 15, 91), false);
    }

    public static boolean A06(Context context) {
        return IK.A0P(context).A2N(A00(94, 45, 96), false);
    }
}
