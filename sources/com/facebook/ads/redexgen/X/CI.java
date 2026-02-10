package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class CI {
    public static byte[] A05;
    public final int A00;
    public final C0359Bg A01;

    @Nullable
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.BP0, -70, -70, -68, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -75, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP_SET, -102, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.BP2, -101, -103, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OUTPUT_READY, -71, Ev3Constants.Opcode.FILE, -73, -69, -74, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -74, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_LTEQ16, -102, -72, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, -72, -65, -74, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.BP0, -75, -66, -103, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -73, -71, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -74, -72, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -74, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -72, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, -72, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_LT8, -73, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_LT8, -72, -67, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READ};
    }

    public CI(boolean z, @Nullable String str, int i, byte[] bArr, int i2, int i3, @Nullable byte[] bArr2) {
        HD.A03((bArr2 == null) ^ (i == 0));
        this.A03 = z;
        this.A02 = str;
        this.A00 = i;
        this.A04 = bArr2;
        this.A01 = new C0359Bg(A00(str), bArr, i2, i3);
    }

    public static int A00(@Nullable String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals(A01(86, 4, 37))) {
                    c = 2;
                    break;
                }
                break;
            case 3046671:
                if (str.equals(A01(90, 4, 79))) {
                    c = 3;
                    break;
                }
                break;
            case 3049879:
                if (str.equals(A01(94, 4, 91))) {
                    c = 0;
                    break;
                }
                break;
            case 3049895:
                if (str.equals(A01(98, 4, 101))) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c == 0 || c == 1) {
            return 1;
        }
        if (c == 2 || c == 3) {
            return 2;
        }
        Log.w(A01(32, 18, 68), A01(50, 36, 66) + str + A01(0, 32, 69));
        return 1;
    }
}
