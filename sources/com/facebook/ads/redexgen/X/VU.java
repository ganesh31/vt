package com.facebook.ads.redexgen.X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class VU implements D3 {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 89);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_APPEND, -65, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.BP2, -68, Ev3Constants.Opcode.COM_READDATA, -66};
    }

    public VU() {
    }

    @Override // com.facebook.ads.redexgen.X.D3
    public final int A6C() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.facebook.ads.redexgen.X.D3
    public final MediaCodecInfo A6D(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // com.facebook.ads.redexgen.X.D3
    public final boolean A8u(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return A00(0, 9, 2).equals(str);
    }

    @Override // com.facebook.ads.redexgen.X.D3
    public final boolean AEa() {
        return false;
    }
}
