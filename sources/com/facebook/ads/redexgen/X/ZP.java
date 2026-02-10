package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class ZP extends K1 {
    public static byte[] A01;
    public final /* synthetic */ ZO A00;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.RANDOM, -100, -99, -101, -104, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.CP_GT16, -96, Ev3Constants.Opcode.BP2, -100, Ev3Constants.Opcode.CP_GT16, -105, -104, -99, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP2, -107, -107, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE16, 1, -16, -11, -15, -6, -17, -15, Ev3Constants.Opcode.MAILBOX_READ, -15, 0, 3, -5, -2, -9, -22, 0, 6, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -11, -6, -11, -1, -72, 5, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -12, -14, -3, -3, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -11, -10, 4, 5, 3, 0, 10, -71, -70, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -9, 0, 3, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.COM_WRITEDATA, -11, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -32, -13, -5, -10, -12, 5, -65, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -27, -7, -6, 4, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -2, -14, 10, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -3, -10, -14, -11, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 5, 0, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -3, -10, -14, -4, -6, -1, -8, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -2, -10, -2, 0, 3, 10, -65, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -31, -3, -10, -14, 4, -10, -67, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -14, -3, 8, -14, 10, 4, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -12, -14, -3, -3, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -11, -10, 4, 5, 3, 0, 10, -71, -70, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 8, -7, -10, -1, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 10, 0, 6, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -11, 0, -1, -72, 5, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -1, -10, -10, -11, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 5, -7, -6, 4, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.COM_WRITEDATA, -11, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -32, -13, -5, -10, -12, 5, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -14, -1, 10, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -2, 0, 3, -10, -65, -34, -19, -26};
    }

    public ZP(ZO zo) {
        this.A00 = zo;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A00.A01.A0E().A2j();
        if (this.A00.A00.A5f() == EnumC01301u.A04) {
            return;
        }
        if (!BuildConfigApi.isDebug()) {
            this.A00.A01.A07().A9V(A00(188, 3, 106), C02717s.A0Y, new C02727t(A00(0, 23, 22)));
        }
        Log.e(A00(23, 17, 121), A00(40, 148, 126));
        this.A00.A05();
    }
}
