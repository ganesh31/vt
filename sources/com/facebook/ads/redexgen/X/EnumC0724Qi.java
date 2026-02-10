package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Qi, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC0724Qi {
    A02,
    A03;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_READ_US, -107, -96, Ev3Constants.Opcode.KEEP_ALIVE, -104, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READ_US, -100, Ev3Constants.Opcode.BP_SET, -108, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_WRITE, -127};
    }

    static {
        A01();
    }
}
