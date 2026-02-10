package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C01994o {
    public static byte[] A0H;
    public int A01;
    public int A02;
    public int A06;
    public int A07;
    public long A08;
    public SparseArray<Object> A0G;
    public int A0F = -1;
    public int A05 = 0;
    public int A00 = 0;
    public int A04 = 1;
    public int A03 = 0;
    public boolean A0D = false;
    public boolean A09 = false;
    public boolean A0E = false;
    public boolean A0A = false;
    public boolean A0C = false;
    public boolean A0B = false;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0H = new byte[]{-75, -9, 10, 9, -75, -2, 9, -75, -2, 8, -75, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE32, 27, -14, 15, Ev3Constants.Opcode.OR32, 15, -21, -10, -22, Ev3Constants.Opcode.MOVE16_F, 14, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, 19, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.INIT_BYTES, 19, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_F, 13, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, 29, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, 26, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_16, 22, 43, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_32, 7, -2, -14, Ev3Constants.Opcode.MOVEF_F, 27, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE16_F, 30, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT32, 15, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_READ, 16, -20, 23, 8, 16, -26, 18, 24, 17, 23, -32, -27, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.AND32, 9, 43, 30, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, 5, 26, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, 2, Ev3Constants.Opcode.RL16, 30, Ev3Constants.Opcode.AND32, -4, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, 39, Ev3Constants.Opcode.RL16, -10, -73, Ev3Constants.Opcode.OUTPUT_POSITION, -8, Ev3Constants.Opcode.MAILBOX_CLOSE, 0, -7, Ev3Constants.Opcode.MAILBOX_TEST, -3, -16, -17, -12, -18, -1, -12, 1, -16, Ev3Constants.Opcode.WRITE8, -7, -12, -8, -20, -1, -12, -6, -7, -2, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.COM_WRITEDATA, -73, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_GET, -72, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.OUTPUT_RESET, -69, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -4, -30, 3, 1, 4, -14, 3, 4, 1, -12, Ev3Constants.Opcode.COM_WRITEDATA, -9, -16, -3, -10, -12, -13, Ev3Constants.Opcode.WRITE8, -16, 5, 29, 19, 25, 24, Ev3Constants.Opcode.ARRAY_APPEND, 23, 24, 5, 24, 9, Ev3Constants.Opcode.ARRAY_APPEND, 23, 12, 19, 25, 16, 8, Ev3Constants.Opcode.ARRAY_APPEND, 6, 9, Ev3Constants.Opcode.ARRAY_APPEND, 19, 18, 9, Ev3Constants.Opcode.ARRAY_APPEND, 19, 10, Ev3Constants.Opcode.ARRAY_APPEND, -31, 2, -17, 2, -13, 9, -5, -30, -17, 0, -11, -13, 2, -34, -3, 1, -9, 2, -9, -3, -4, Ev3Constants.Opcode.READF};
    }

    public final int A03() {
        if (this.A09) {
            return this.A05 - this.A00;
        }
        return this.A03;
    }

    public final void A04(int i) {
        if ((this.A04 & i) != 0) {
            return;
        }
        throw new IllegalStateException(A01(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE, 30, 67) + Integer.toBinaryString(i) + A01(0, 11, 52) + Integer.toBinaryString(this.A04));
    }

    public final void A05(C4N c4n) {
        this.A04 = 1;
        this.A03 = c4n.A0D();
        this.A09 = false;
        this.A0E = false;
        this.A0A = false;
    }

    public final boolean A06() {
        return this.A0F != -1;
    }

    public final boolean A07() {
        return this.A09;
    }

    public final boolean A08() {
        return this.A0B;
    }

    public final String toString() {
        return A01(222, 22, 45) + this.A0F + A01(11, 8, 77) + this.A0G + A01(82, 13, 66) + this.A03 + A01(95, 27, 88) + this.A05 + A01(19, 48, 105) + this.A00 + A01(172, 20, 46) + this.A0D + A01(67, 15, 113) + this.A09 + A01(149, 23, 4) + this.A0C + A01(122, 27, 42) + this.A0B + '}';
    }
}
