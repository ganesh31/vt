package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum NB {
    A06(0),
    A05(1),
    A04(2);

    public static byte[] A01;
    public static String[] A02 = {"rZGvvZMI6I", "wpdicw5jfWUP9Cs9nncu65zzvPXSjTXh", "qXEMgnv7Ct425l7In8PWxhOPFYVbEYpB", "dTodKdBY68fO6HNBSU3LN7qZJ4nOCEpk", "Hkjhu", "mY7TKQYFYXm3BBS2pDypGTbdY20sKsEk", "u0FGaDIimXxXG0l3UqPLAtx16Sc8Y059", "GEphX9PDUn8ir5euMIdeMTZrm9gVIFzw"};
    public int A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR16, 35, Ev3Constants.Opcode.MOVE8_32, 39, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF};
    }

    static {
        A02();
    }

    NB(int i) {
        this.A00 = i;
    }

    public static NB A00(int i) throws CloneNotSupportedException {
        for (NB nb : valuesCustom()) {
            if (nb.A00 == i) {
                return nb;
            }
        }
        return A05;
    }

    public final int A03() {
        return this.A00;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static NB[] valuesCustom() throws CloneNotSupportedException {
        Object objClone = values().clone();
        if (A02[4].length() == 18) {
            throw new RuntimeException();
        }
        A02[4] = "9YF3oPenjmVnddjujEMQmJq4m";
        return (NB[]) objClone;
    }
}
