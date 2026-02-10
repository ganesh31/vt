package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* loaded from: assets/audience_network.dex */
public final class P0 {
    public static byte[] A00;
    public static String[] A01 = {"FlapraKYinr7Nj6zb2x", "Je7Oc75DeV26JYLGdoAYQBFZl5wXaWlc", "6eSxJX", "aEepWtzNMaW6JZj4waJ23HNf2aIS7LoC", "JwlyhY0m7wRpvvwBZvP15fqQyn91MpTE", "PlE1oLNOrYKtW3AWK6zlObYGaKJphnE8", "QTcNGp4T1DOVQL9", "izKSydL2onnSjNYNNJlTpUx2BXz"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 93);
            String[] strArr = A01;
            if (strArr[3].charAt(25) == strArr[4].charAt(25)) {
                throw new RuntimeException();
            }
            A01[7] = "ZkkNqMbSq2X5uLLX3N";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{18, 10, 13, 16, 10, 12, -6, 9, 9, -8, 7, -6, 6, -2, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR16, 39, Ev3Constants.Opcode.MOVE8_32, 43, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.OR32, 19, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND32, 32, 23, Ev3Constants.Opcode.AND8, 17, 23, 32, 22, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, 27, 32, Ev3Constants.Opcode.AND32, -14, -18, -29, -5, -29, -28, -18, -25, -31, -16, -29, -17, -25, 13, -3, 12, -1, -1, 8, -7, 2, -1, 3, 1, 2, 14, -22, Ev3Constants.Opcode.MAILBOX_READ, -23, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READY, -27, Ev3Constants.Opcode.COM_REMOVE, -18, -32, Ev3Constants.Opcode.MAILBOX_TEST, -21, -33, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ8, -68, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, 13, -1, 13, 13, 3, 9, 8, -7, 3, -2};
    }

    static {
        A02();
    }

    public static Map<String, String> A01(C7N c7n, String str, String str2) {
        HashMap map = new HashMap();
        AnonymousClass82 anonymousClass82 = new AnonymousClass82(c7n);
        int i = c7n.getResources().getDisplayMetrics().widthPixels;
        int i2 = c7n.getResources().getDisplayMetrics().heightPixels;
        map.put(A00(105, 10, 61), c7n.A08().A02());
        map.put(A00(56, 13, 37), str2);
        map.put(A00(40, 16, 85), str);
        map.put(A00(14, 12, 100), String.valueOf(anonymousClass82.A09()));
        map.put(A00(82, 12, 26), String.valueOf((int) (i / Kk.A02)));
        map.put(A00(69, 13, 61), String.valueOf((int) (i2 / Kk.A02)));
        map.put(A00(32, 2, 124), c7n.A04().A7z());
        map.put(A00(34, 6, 102), AnonymousClass82.A03);
        map.put(A00(26, 6, 105), Locale.getDefault().toString());
        map.put(A00(94, 11, 0), A00(0, 6, WorkQueueKt.MASK));
        map.put(A00(6, 8, 60), anonymousClass82.A05());
        return map;
    }
}
