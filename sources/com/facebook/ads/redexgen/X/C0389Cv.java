package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Cv, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0389Cv extends Exception {
    public static byte[] A04;
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    static {
        A03();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{5, -7, -8, 25, 23, 35, 24, 25, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.COM_SET, 29, Ev3Constants.Opcode.OR32, 29, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.COM_SET, 26, 21, 29, 32, 25, 24, -18, Ev3Constants.Opcode.COM_SET, -21, 12, 10, 22, 11, 12, 25, -57, 16, 21, 16, 27, -57, 13, 8, 16, 19, 12, 11, -31, -57, 2, -22, -71, Ev3Constants.Opcode.OUTPUT_TIME_POWER, 35, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL16, -18, 39, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.INIT_BYTES, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND16, -18, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND8, -18, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_32, -18, 13, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, 3, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, 35, 20, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.OR16, 35, 43, 18, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_32, 31, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQ16};
    }

    public C0389Cv(Format format, Throwable th, boolean z, int i) {
        super(A01(23, 22, 54) + i + A01(45, 3, 28) + format, th);
        this.A02 = format.A0O;
        this.A03 = z;
        this.A00 = null;
        this.A01 = A00(i);
    }

    public C0389Cv(Format format, Throwable th, boolean z, String str) {
        super(A01(2, 21, 67) + str + A01(0, 2, 104) + format, th);
        this.A02 = format.A0O;
        this.A03 = z;
        this.A00 = str;
        this.A01 = C0508Hs.A02 >= 21 ? A02(th) : null;
    }

    public static String A00(int i) {
        String strA01 = i < 0 ? A01(101, 4, 125) : A01(0, 0, 80);
        StringBuilder sb = new StringBuilder();
        String sign = A01(48, 53, 79);
        sb.append(sign);
        sb.append(strA01);
        sb.append(Math.abs(i));
        String sign2 = sb.toString();
        return sign2;
    }

    @TargetApi(21)
    public static String A02(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
