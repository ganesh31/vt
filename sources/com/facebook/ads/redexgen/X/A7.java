package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

@TargetApi(21)
/* loaded from: assets/audience_network.dex */
public final class A7 {
    public static byte[] A02;
    public static final A7 A03;
    public final int A00;
    public final int[] A01;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, -104, -105, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -106, Ev3Constants.Opcode.OUTPUT_RESET, -105, -100, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -102, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.COM_READ, -106, -100, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.RANDOM, -99, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_READ_US, -106, -103, -106, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -106, -110, -96, Ev3Constants.Opcode.BP0, -102, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.JR_NEQ8, -107, Ev3Constants.Opcode.RANDOM, -101, -101, -110, -103, Ev3Constants.Opcode.JR_NEQ8, -100, Ev3Constants.Opcode.OUTPUT_RESET, -101, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP_SET, -103, Ev3Constants.Opcode.TIMER_READ_US, -99, -102, -108, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.CP_GTEQ16, -104, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.TIMER_READ_US, -108, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.RANDOM, -97, -108, -102, -103, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_EQ8, -128, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, -128, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.OUTPUT_POLARITY, -70, -74, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.UI_BUTTON, -105, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -110, Ev3Constants.Opcode.RANDOM, -105, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -107, -106, Ev3Constants.Opcode.UI_BUTTON, -106, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.BP3, -127, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.TIMER_READY, -127, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_WRITE, -127, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.UI_WRITE, -107, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ8, 127, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READ, 127, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.UI_BUTTON, -106, -110, Ev3Constants.Opcode.KEEP_ALIVE, 127, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ32};
    }

    static {
        A03();
        A03 = new A7(new int[]{2}, 2);
    }

    public A7(int[] iArr, int i) {
        if (iArr != null) {
            this.A01 = Arrays.copyOf(iArr, iArr.length);
            Arrays.sort(this.A01);
        } else {
            this.A01 = new int[0];
        }
        this.A00 = i;
    }

    public static A7 A00(Context context) {
        return A01(context.registerReceiver(null, new IntentFilter(A02(56, 36, 42))));
    }

    @SuppressLint({"InlinedApi"})
    public static A7 A01(Intent intent) {
        if (intent == null || intent.getIntExtra(A02(92, 36, 65), 0) == 0) {
            return A03;
        }
        return new A7(intent.getIntArrayExtra(A02(128, 29, 28)), intent.getIntExtra(A02(157, 37, 29), 0));
    }

    public final boolean A04(int i) {
        return Arrays.binarySearch(this.A01, i) >= 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A7)) {
            return false;
        }
        A7 a7 = (A7) obj;
        return Arrays.equals(this.A01, a7.A01) && this.A00 == a7.A00;
    }

    public final int hashCode() {
        return this.A00 + (Arrays.hashCode(this.A01) * 31);
    }

    public final String toString() {
        return A02(21, 34, 44) + this.A00 + A02(0, 21, 50) + Arrays.toString(this.A01) + A02(55, 1, 40);
    }
}
