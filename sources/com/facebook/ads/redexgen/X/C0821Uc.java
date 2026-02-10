package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Uc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0821Uc extends C0471Gh {
    public static byte[] A02;
    public final int A00;
    public final Map<String, List<String>> A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 27);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.MOVE8_8, 7, 17, 18, 13, 12, 17, 7, Ev3Constants.Opcode.JR_TRUE, 1, 13, 6, 7, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.JR_TRUE};
    }

    public C0821Uc(int i, Map<String, List<String>> map, C0467Gb c0467Gb) {
        super(A00(0, 15, 121) + i, c0467Gb, 1);
        this.A00 = i;
        this.A01 = map;
    }
}
