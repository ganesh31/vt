package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.10, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public enum AnonymousClass10 {
    A04(A00(37, 9, 87)),
    A06(A00(65, 9, 105)),
    A05(A00(46, 19, 116));

    public static byte[] A01;
    public static String[] A02 = {"YotGzB", "vsIS7NXYgiAbF4rLaahac", "Gskj2bStDtfNdzDdRe0hP24NDR2IpNEh", "oK8ItqR6UoxvIOFM7x85SOaiyNHULhPY", "o1G33SUpx5mnfpgWjDd1nYNG2RlEgzpj", "XWwbNlOGXItiEE2sGKxxfB9q5lH48KSv", "87nuLIKIZqBBcXVSFSOV", "vURZxB8V7SUFjdRy9aiCBcJV1"};
    public final String A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 54);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQ8, 127, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ16, 0, 23, 0, 8, 13, 0, 3, 13, 4, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, 29, Ev3Constants.Opcode.RL8, 35, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE16_8, 39, 29, 35, Ev3Constants.Opcode.AND32, 29, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, 0, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_F};
        if (A02[3].charAt(28) != 'L') {
            throw new RuntimeException();
        }
        A02[6] = "yw";
    }

    static {
        A01();
    }

    AnonymousClass10(String str) {
        this.A00 = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }
}
