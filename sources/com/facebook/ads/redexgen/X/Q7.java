package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum Q7 {
    A04,
    A08,
    A07,
    A0A,
    A05,
    A02,
    A06,
    A03,
    A09;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 3);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-68, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.FILE, -65, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY, -65, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GT32, -74, Ev3Constants.Opcode.OUTPUT_POLARITY, -69, -71, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -99, -110, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -110, -108, -100, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -108, -96, -98, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -99, -106, Ev3Constants.Opcode.OUTPUT_SPEED, -106, -107, -107, -105, Ev3Constants.Opcode.BP2, -107, Ev3Constants.Opcode.TIMER_READY, -105, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, -73, -71, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -73, Ev3Constants.Opcode.OUTPUT_READ, -71, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -75, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTEQ32, -127, -127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16};
    }

    static {
        A01();
    }
}
