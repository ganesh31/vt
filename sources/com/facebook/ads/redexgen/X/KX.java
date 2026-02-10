package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONArray;

/* loaded from: assets/audience_network.dex */
public enum KX {
    A06(0),
    A0F(1),
    A07(2),
    A0G(3),
    A08(4),
    A05(5),
    A0D(6),
    A0E(7),
    A0J(8),
    A0C(9),
    A09(10),
    A0H(11),
    A0I(16),
    A0B(17),
    A0A(18);

    public static byte[] A01;
    public static final KX[] A02;
    public static final String A03;
    public final int A00;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 14);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_GET_COUNT, -74, Ev3Constants.Opcode.COM_READDATA, -75, -70, Ev3Constants.Opcode.ARRAY, -69, -75, -73, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MATH, -100, -100, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ16, -128, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LT16, -128, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.BP0, -105, -105, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.BP_SET, -107, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, -108, Ev3Constants.Opcode.BP_SET, -107, -101, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQF, -128, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.JR_NEQF, -128, -127, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ32, -68, Ev3Constants.Opcode.READ8, -69, -57, Ev3Constants.Opcode.READF, -69, Ev3Constants.Opcode.ARRAY_APPEND, -71, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_TEST, -71, -73, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILENAME, -65, Ev3Constants.Opcode.ARRAY_APPEND, -67, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.NOTE_TO_FREQ, -73, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY, -65, -74, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -65, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_READ_US, -101, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.UI_BUTTON, -127, Ev3Constants.Opcode.RANDOM, -101, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP3, -101, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.BP3, -101, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP_SET, -101, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_BUTTON, -110, Ev3Constants.Opcode.TIMER_READ_US, -108, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_SET, -24, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE16, -24, -33, -69, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ8, -30, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ8, -30, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READDATA, -72, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQF};
    }

    static {
        A03();
        A02 = new KX[]{A0G, A08, A05, A0E, A0H, A0I, A0B, A0A};
        JSONArray jSONArray = new JSONArray();
        for (KX kx : A02) {
            jSONArray.put(kx.A00());
        }
        A03 = jSONArray.toString();
    }

    KX(int i) {
        this.A00 = i;
    }

    private final int A00() {
        return this.A00;
    }

    public static String A01() {
        return A03;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return String.valueOf(this.A00);
    }
}
