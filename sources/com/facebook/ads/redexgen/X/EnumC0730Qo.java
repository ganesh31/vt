package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Qo, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC0730Qo {
    A05(A00(27, 7, 82)),
    A04(A00(17, 10, 36));

    public static byte[] A01;
    public static String[] A02 = {"eivXn7WqkaVyJ2amCalRVsu1nM81zzOL", "IY1PhTJan2YjTy3m27KNizUeB7qtWqJm", "bXOqwPMBCrH3s0bMCsL", "ZrI87R5JnQfkseZsVS85jpDDhrZappEb", "OQXnNqOlJnUzzklcWSYX2hAjXl5kV5w8", "Z35xfMoNmr9cRx2xWokc9BX7TfFFuzqW", "OPmwzWKlqSIpSWAXYRalqZxxZOaDZn32", "DtHbWGOE2Bmy5zeMr4BSgc5m3XVIvhqE"};
    public String A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTF, 19, 17, 12, 21, 10, 7, 6, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, 21, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE32_8, 39, Ev3Constants.Opcode.XOR32, 43};
    }

    static {
        A01();
    }

    EnumC0730Qo(String str) {
        this.A00 = str;
    }

    public final String A02() {
        return this.A00;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC0730Qo[] valuesCustom() throws CloneNotSupportedException {
        Object objClone = values().clone();
        if (A02[0].charAt(13) == 'T') {
            throw new RuntimeException();
        }
        A02[5] = "jZZ0FxASmyF6MQQ2nA29dubjFSBlMvOs";
        return (EnumC0730Qo[]) objClone;
    }
}
