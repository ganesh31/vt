package com.facebook.ads.redexgen.X;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.reflect.Method;
import java.util.Arrays;

@Deprecated
/* renamed from: com.facebook.ads.redexgen.X.3F, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C3F {
    public static Method A00;
    public static byte[] A01;
    public static String[] A02 = {"AQLjxK2FjJRwwoaJIN65VrZWNOsgzmXU", "Ge4igKMki", "nbNH2vhK9", "Sw9TLHolawUN9KVNZQEO3EMAiDKtc0hD", "dGfRjiYjSJpbyPiyGtO7b0cAlrZw4Mrv", "qM6uisHAC1V1e", "EjRY7zjKRQHhcQeKklTfg54KjcLoHLDU", "3qjUfSEuwtGBq6iLvq5s4uOmi"};

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = bArrCopyOfRange[i4];
            if (A02[7].length() != 25) {
                throw new RuntimeException();
            }
            A02[5] = "REfXy77BkkgR1";
            bArrCopyOfRange[i4] = (byte) ((b ^ i3) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A01 = new byte[]{Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQ32, 30, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, 30, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ32, 30, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, 30, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQ8, 22, 23, 30, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, 30, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, 127, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16};
    }

    static {
        A04();
        if (Build.VERSION.SDK_INT == 25) {
            try {
                A00 = ViewConfiguration.class.getDeclaredMethod(A03(82, 21, 45), new Class[0]);
            } catch (Exception unused) {
                Log.i(A03(66, 16, 1), A03(0, 66, 8));
            }
        }
    }

    public static float A00(@NonNull ViewConfiguration viewConfiguration, @NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }
        return A02(viewConfiguration, context);
    }

    public static float A01(@NonNull ViewConfiguration viewConfiguration, @NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
        return A02(viewConfiguration, context);
    }

    public static float A02(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = A00) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, new Object[0])).intValue();
            } catch (Exception unused) {
                Log.i(A03(66, 16, 1), A03(0, 66, 8));
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }
}
