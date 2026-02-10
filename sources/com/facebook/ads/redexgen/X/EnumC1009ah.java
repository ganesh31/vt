package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/annotation/AnnotationTarget;", "", "(Ljava/lang/String;I)V", "CLASS", "ANNOTATION_CLASS", "TYPE_PARAMETER", "PROPERTY", "FIELD", "LOCAL_VARIABLE", "VALUE_PARAMETER", "CONSTRUCTOR", "FUNCTION", "PROPERTY_GETTER", "PROPERTY_SETTER", "TYPE", "EXPRESSION", "FILE", "TYPEALIAS", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* renamed from: com.facebook.ads.redexgen.X.ah, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC1009ah {
    A03,
    A02,
    A0F,
    A0A,
    A06,
    A09,
    A0G,
    A04,
    A08,
    A0B,
    A0C,
    A0D,
    A05,
    A07,
    A0E;

    public static byte[] A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-99, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -99, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READY, -69, -97, Ev3Constants.Opcode.OUTPUT_READ, -99, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ16, -66, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.TIMER_READ_US, -110, -107, Ev3Constants.Opcode.RANDOM, -69, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_READ, -72, Ev3Constants.Opcode.READ16, -66, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.BP1, -128, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQF, -57, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.FILENAME, -57, -68, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -71, -65, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, -30, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEFILE, -57, -31, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITEF, -57, Ev3Constants.Opcode.COM_REMOVE, -57, Ev3Constants.Opcode.COM_SET};
    }

    static {
        A01();
    }
}
