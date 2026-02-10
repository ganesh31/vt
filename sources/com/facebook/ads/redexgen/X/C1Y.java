package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A05' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: com.facebook.ads.redexgen.X.1Y, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C1Y {
    public static byte[] A01;
    public static final /* synthetic */ C1Y[] A02;
    public static final C1Y A03;
    public static final C1Y A04;
    public static final C1Y A05;
    public final String A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{24, 23, 18, 27, 1, 14, 12, 27, 29, 31, 29, 22, 27, 3, 1, 28, 11, 10, 12, 3, 1, 22, 16, 18, 16, 27, 22, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQF, 127, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT16};
    }

    static {
        A02();
        String strA01 = A01(27, 16, 0);
        A05 = new C1Y(strA01, 0, strA01);
        String strA012 = A01(13, 14, 115);
        A04 = new C1Y(strA012, 1, strA012);
        String strA013 = A01(0, 13, 126);
        A03 = new C1Y(strA013, 2, strA013);
        A02 = new C1Y[]{A05, A04, A03};
    }

    public C1Y(String str, int i, String str2) {
        this.A00 = str2;
    }

    public static C1Y A00(String str) {
        for (C1Y c1y : values()) {
            if (c1y.A00.equalsIgnoreCase(str)) {
                return c1y;
            }
        }
        return A03;
    }

    public static C1Y valueOf(String str) {
        return (C1Y) Enum.valueOf(C1Y.class, str);
    }

    public static C1Y[] values() {
        return (C1Y[]) A02.clone();
    }
}
