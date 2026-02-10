package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public final class W2 extends CR {
    public static byte[] A02;
    public static String[] A03 = {"8dTWvXK8tch0WiEnFvHb8QUOTjgSOqY9", "GP5XsFGUIcP3F8wb7eo6", "CqCUMDrIKsNfOt03xA9INRdZ8", "ntm6pkiJXJn0b4vYMFRbAtYqalurqDmt", "MKNWZ4ceQqyXKZHhShlPBWdiS", "qmQfSGtBK4Bh2Swsb", "DS4", "jEA"};
    public W3 A00;
    public HP A01;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 12);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{-97, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_READY, -97, Ev3Constants.Opcode.OUTPUT_SET_TYPE};
    }

    static {
        A03();
    }

    private int A00(C0492Hc c0492Hc) {
        int i = (c0492Hc.A00[2] & 255) >> 4;
        switch (i) {
            case 1:
                return FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PAUSE;
            case 2:
            case 3:
            case 4:
            case 5:
                int i2 = i - 2;
                String[] strArr = A03;
                String str = strArr[3];
                String str2 = strArr[0];
                int iCharAt = str.charAt(11);
                int blockSizeCode = str2.charAt(11);
                if (iCharAt != blockSizeCode) {
                    String[] strArr2 = A03;
                    strArr2[6] = "ZGd";
                    strArr2[7] = "V9k";
                    return 576 << i2;
                }
                A03[1] = "m7WV3F64xJdvTLT";
                return 576 << i2;
            case 6:
            case 7:
                c0492Hc.A0Z(4);
                c0492Hc.A0O();
                String[] strArr3 = A03;
                String str3 = strArr3[3];
                String str4 = strArr3[0];
                int iCharAt2 = str3.charAt(11);
                int blockSizeCode2 = str4.charAt(11);
                if (iCharAt2 != blockSizeCode2) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A03;
                strArr4[6] = "ycs";
                strArr4[7] = "AJV";
                int value = i == 6 ? c0492Hc.A0E() : c0492Hc.A0I();
                c0492Hc.A0Y(0);
                int blockSizeCode3 = value + 1;
                return blockSizeCode3;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                int blockSizeCode4 = i - 8;
                int value2 = 256 << blockSizeCode4;
                return value2;
            default:
                return -1;
        }
    }

    public static boolean A04(C0492Hc c0492Hc) {
        return c0492Hc.A04() >= 5 && c0492Hc.A0E() == 127 && c0492Hc.A0M() == 1179402563;
    }

    public static boolean A05(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final long A07(C0492Hc c0492Hc) {
        if (!A05(c0492Hc.A00)) {
            return -1L;
        }
        return A00(c0492Hc);
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final void A09(boolean z) {
        super.A09(z);
        if (z) {
            this.A01 = null;
            this.A00 = null;
        }
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final boolean A0A(C0492Hc c0492Hc, long j, CQ cq) throws InterruptedException, IOException {
        byte[] bArr = c0492Hc.A00;
        if (this.A01 == null) {
            this.A01 = new HP(bArr, 17);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 9, c0492Hc.A07());
            bArrCopyOfRange[4] = -128;
            List listSingletonList = Collections.singletonList(bArrCopyOfRange);
            cq.A00 = Format.A07(null, A02(0, 10, 50), null, -1, this.A01.A00(), this.A01.A01, this.A01.A06, listSingletonList, null, 0, null);
            return true;
        }
        if ((bArr[0] & 127) == 3) {
            this.A00 = new W3(this);
            this.A00.A01(c0492Hc);
            return true;
        }
        if (!A05(bArr)) {
            return true;
        }
        W3 w3 = this.A00;
        if (A03[5].length() != 17) {
            throw new RuntimeException();
        }
        A03[1] = "qWJSCS9yuHod5mMI2FbA5J9U";
        if (w3 != null) {
            w3.A00(j);
            cq.A01 = this.A00;
        }
        return false;
    }
}
