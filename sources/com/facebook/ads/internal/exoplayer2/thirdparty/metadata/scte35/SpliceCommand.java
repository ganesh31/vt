package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public abstract class SpliceCommand implements Metadata.Entry {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE16_8};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return A02(0, 29, 66) + getClass().getSimpleName();
    }
}
