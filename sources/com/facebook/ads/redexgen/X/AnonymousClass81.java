package com.facebook.ads.redexgen.X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.81, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass81 {
    public static Sensor A00;
    public static Sensor A01;
    public static SensorEventListener A02;
    public static SensorEventListener A03;
    public static SensorManager A04;
    public static Map<String, String> A05;
    public static byte[] A06;
    public static String[] A07;
    public static final AtomicReference<String> A08;
    public static volatile float[] A09;
    public static volatile float[] A0A;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{-97, -12, -16, -14, -14, -12, -5, -12, 1, -2, -4, -12, 3, -12, 1, -18, -67, -65, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL8, -10, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_8, -10, Ev3Constants.Opcode.XOR16, 43, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_32, -10, 10, 9, 28, 28, 13, 26, Ev3Constants.Opcode.OR16, 39, 11, 16, 9, 22, 15, 13, 12, 23, Ev3Constants.Opcode.RL8, 23, 31, Ev3Constants.Opcode.OR32, 23, 24, Ev3Constants.Opcode.OR32, 27, 21, 35, 27, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR16, 32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE32_8, -4, 1, -6, 11, 0, 2, 7, 0, 35, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR32, 28, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, 30, 32, Ev3Constants.Opcode.OR32, -18, -20, -11, -20, -7, -16, -22, 19, 12, 29, 12, 19, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILENAME, -69, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -67, -74, 4, -10, -1, 4, 0, 3, 8, 9, -10, 9, 10, 8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, 26, Ev3Constants.Opcode.AND16, 24, Ev3Constants.Opcode.AND32, 30, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR8, 43, Ev3Constants.Opcode.MOVE8_32, 16, 17, Ev3Constants.Opcode.WRITEF};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A08(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        String strValueOf = String.valueOf(statFs.getAvailableBlocks() * statFs.getBlockSize());
        A08.set(strValueOf);
        A05.put(A01(92, 10, 111), strValueOf);
    }

    static {
        A03();
        A04 = null;
        A00 = null;
        A01 = null;
        A05 = new ConcurrentHashMap();
        A07 = new String[]{A01(152, 1, 74), A01(153, 1, 74), A01(154, 1, 7)};
        A08 = new AtomicReference<>();
    }

    @Nullable
    public static String A00() {
        return A08.get();
    }

    public static Map<String, String> A02() {
        HashMap map = new HashMap();
        Map<String, String> currentAnalogInfo = A05;
        map.putAll(currentAnalogInfo);
        A0C(map);
        return map;
    }

    public static synchronized void A06() {
        if (A04 != null) {
            A04.unregisterListener(A02);
        }
        A02 = null;
    }

    public static synchronized void A07() {
        if (A04 != null) {
            A04.unregisterListener(A03);
        }
        A03 = null;
    }

    public static void A09(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(A01(16, 8, 14))).getMemoryInfo(memoryInfo);
        A05.put(A01(61, 16, 104), String.valueOf(memoryInfo.availMem));
        if (Build.VERSION.SDK_INT >= 16) {
            A05.put(A01(140, 12, 107), String.valueOf(memoryInfo.totalMem));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.facebook.ads.redexgen.X.7N] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.facebook.ads.redexgen.X.7N] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Intent] */
    public static void A0A(C7N c7n) {
        try {
            c7n = c7n.registerReceiver(null, new IntentFilter(A01(24, 37, 122)));
            if (c7n == 0) {
                return;
            }
            int intExtra = c7n.getIntExtra(A01(109, 5, 89), -1);
            int scale = c7n.getIntExtra(A01(123, 5, 3), -1);
            int status = c7n.getIntExtra(A01(134, 6, 71), -1);
            boolean z = status == 2 || status == 5;
            float f = 0.0f;
            if (scale > 0) {
                f = (intExtra / scale) * 100.0f;
            }
            A05.put(A01(77, 7, 113), String.valueOf(f));
            A05.put(A01(84, 8, 75), z ? A01(1, 1, 117) : A01(0, 1, 33));
        } catch (IllegalArgumentException e) {
            c7n.A07().A9C(A01(102, 7, 57), C02717s.A1T, new C02727t(e));
        }
    }

    public static synchronized void A0B(C7N c7n) {
        A09(c7n);
        A0A(c7n);
        if (A04 == null) {
            A04 = (SensorManager) c7n.getSystemService(A01(128, 6, 67));
            if (A04 == null) {
                return;
            }
        }
        if (A00 == null) {
            A00 = A04.getDefaultSensor(1);
        }
        if (A01 == null) {
            A01 = A04.getDefaultSensor(4);
        }
        C02777y c02777y = null;
        if (A02 == null) {
            A02 = new C02787z();
            if (A00 != null) {
                A04.registerListener(A02, A00, 3);
            }
        }
        if (A03 == null) {
            A03 = new AnonymousClass80();
            if (A01 != null) {
                A04.registerListener(A03, A01, 3);
            }
        }
    }

    public static void A0C(Map<String, String> map) {
        float[] fArr = A09;
        float[] fArr2 = A0A;
        if (fArr != null) {
            int iMin = Math.min(A07.length, fArr.length);
            for (int i = 0; i < iMin; i++) {
                map.put(A01(2, 14, 65) + A07[i], String.valueOf(fArr[i]));
            }
        }
        if (fArr2 != null) {
            int iMin2 = Math.min(A07.length, fArr2.length);
            for (int i2 = 0; i2 < iMin2; i2++) {
                map.put(A01(114, 9, 4) + A07[i2], String.valueOf(fArr2[i2]));
            }
        }
    }
}
