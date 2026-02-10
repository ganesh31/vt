package com.facebook.ads.redexgen.X;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class KF {
    public static byte[] A00;
    public static String[] A01 = {"xZfMamQuDxA6bTypucZ197RYNE4mvlcN", "WM0zVtm2JGvaa9vSTXp0h2YRnQYxQrEK", "zqBzoL42qzu0Qf2lHCAA6YBTmmWkuand", "YX", "FDV889hBrMc5nJiB7wS69W2fLt8zA89o", "6y0uOKezMm2TBG2XREAais4zy5M1tLxd", "BNfVr0yjl5IIjo2JSDZlUi53002WU8UZ", "l8KF2ZVrYmK9QbzsZWlXvJRb7XPAUhEH"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Activity A01() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = Class.forName(A02(8, 26, 42));
        Object objInvoke = cls.getMethod(A02(34, 21, 81), new Class[0]).invoke(null, new Object[0]);
        String[] strArr = A01;
        if (strArr[5].charAt(1) == strArr[0].charAt(1)) {
            throw new RuntimeException();
        }
        A01[3] = "txwguCj";
        Field declaredField = cls.getDeclaredField(A02(55, 11, 68));
        declaredField.setAccessible(true);
        Map map = (Map) declaredField.get(objInvoke);
        if (map == null) {
            return null;
        }
        for (Object obj : map.values()) {
            Class<?> cls2 = obj.getClass();
            Field declaredField2 = cls2.getDeclaredField(A02(66, 6, 124));
            declaredField2.setAccessible(true);
            if (!declaredField2.getBoolean(obj)) {
                Field declaredField3 = cls2.getDeclaredField(A02(0, 8, 94));
                declaredField3.setAccessible(true);
                return (Activity) declaredField3.get(obj);
            }
        }
        return null;
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 27);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READY, -19, -30, -17, -30, -19, -14, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TEST, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.OUTPUT_START, -75, -75, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_READ, -71, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -69, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -71, -66, -103, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -73, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.WRITEF, -31, -34, -34, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READ, -32, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.WRITEF, -32, Ev3Constants.Opcode.COM_TEST, -30, Ev3Constants.Opcode.COM_TEST, -32, -27, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_SET, -34, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE8, -96, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEDATA, 7, -8, 12, 10, -4, -5};
    }

    static {
        A03();
    }

    @Nullable
    public static Activity A00() {
        try {
            return A01();
        } catch (Exception unused) {
            return null;
        }
    }
}
