package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Ud, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0822Ud extends C0471Gh {
    public static byte[] A01;
    public final String A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.JR_GTEQ8, -99, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.KEEP_ALIVE, -101, -104, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.CP_EQF, -110, -98, -99, Ev3Constants.Opcode.OUTPUT_STOP, -108, -99, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_READ, -97, -108, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_EQF};
    }

    public C0822Ud(String str, C0467Gb c0467Gb) {
        super(A00(0, 22, 24) + str, c0467Gb, 1);
        this.A00 = str;
    }
}
