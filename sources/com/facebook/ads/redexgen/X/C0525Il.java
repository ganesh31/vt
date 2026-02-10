package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Il, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0525Il {
    public static byte[] A00;
    public static String[] A01 = {"8rCQ87LDNJC1DhxZ6fCr2sl9z", "5Hodpo98FOR", "IALBcgKUANLjYRQ96HtZ7fzkbeR9jBcx", "zTQAh3vDqOojvZYlgAqVeqBvFcLoF4J3", "z7HIEgV6NC3", "WxYOl0mgWg7jzfrY8MiYRxzCEbOVsE5E", "Fx", "GTrmlcJrnfi84XLQulxC5fcTBIr6OicG"};
    public static final String A02;
    public static final Map<String, Integer> A03;
    public static final AtomicInteger A04;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE32_16, 43, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.UI_WRITE, 43, -127, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQF, -128, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_LT16, 43, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.INFO, -127, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE8_F, 127, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.BP0, -127, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_GTEQ32, -97, -108, Ev3Constants.Opcode.OUTPUT_STOP, -106, -98, -106, -97, Ev3Constants.Opcode.OUTPUT_SPEED, -102, -97, -104, Ev3Constants.Opcode.CP_NEQ16, -108, -96, Ev3Constants.Opcode.OUTPUT_START, -97, Ev3Constants.Opcode.OUTPUT_SPEED, -106, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.READ8, -21, -33, Ev3Constants.Opcode.MAILBOX_CLOSE, -24, -65, -21, -15, -22, -16, -31, -18, -17, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.UI_WRITE, -127, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.INFO, -127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.COM_TEST, -24, -24, Ev3Constants.Opcode.MAILBOX_WRITE, -31, -28, -24, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_STOP, -107, -106, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.MATH, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.COM_READ, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -98, Ev3Constants.Opcode.OUTPUT_RESET, -105, -99, -100, Ev3Constants.Opcode.COM_WRITEDATA, -34, Ev3Constants.Opcode.MAILBOX_READY, -99, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, -34, -34, Ev3Constants.Opcode.MAILBOX_READ, -99, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, -30, -99, -69, -66, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -69, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -66, Ev3Constants.Opcode.ARRAY_APPEND, -67, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, -103, -106, Ev3Constants.Opcode.OUTPUT_TEST, -106, Ev3Constants.Opcode.COM_REMOVE, -25, Ev3Constants.Opcode.COM_REMOVE, -33, -27, -28, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READ, -103, Ev3Constants.Opcode.OUTPUT_RESET, -96, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READ, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP2, -127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE16, -57, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE16};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A06(C7N c7n, QG qg, Map<String, ?> map) throws JSONException {
        HashMap map2 = new HashMap();
        map2.put(A01(93, 7, 109), A01(13, 1, 41));
        A09(c7n, map2);
        HashMap map3 = new HashMap();
        map3.put(A01(188, 7, 10), A01(157, 14, 92));
        map3.put(A01(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_FULLSCREEN, 12, 97), String.valueOf(ErrorMessages.ERROR_NO_CALL_PERMISSION));
        map3.put(A01(100, 16, 39), A01(14, 1, 55));
        map3.put(A01(178, 10, 39), A01(65, 13, 117));
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        if (c7n.A04().A8f()) {
            String str = A01(15, 28, 12) + jSONObject.toString(2);
        }
        map3.put(A01(78, 15, 12), jSONObject.toString());
        A09(c7n, map3);
        C8I c8iA08 = c7n.A08();
        JSONObject jSONObjectA05 = C02737u.A05(new C02757w(c8iA08.A01(), c8iA08.A02(), map3));
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObjectA05);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(A01(147, 4, 46), new JSONObject(map2));
        jSONObject2.put(A01(151, 6, 106), jSONArray);
        QU qu = new QU();
        qu.put(A01(171, 7, 16), jSONObject2.toString());
        qg.ADU(c7n.A04().A6l(), qu.A08(), new U8(c7n));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A09(C7N c7n, Map<String, String> map) {
        map.putAll(c7n.A03().A4W());
    }

    static {
        A04();
        A02 = C0525Il.class.getSimpleName();
        A04 = new AtomicInteger(0);
        A03 = new HashMap();
    }

    public static /* synthetic */ String A00() {
        String str = A02;
        if (A01[0].length() != 25) {
            throw new RuntimeException();
        }
        A01[5] = "AE0Gj58Mw00GT5T1b1OvPEW6lBfcUrG3";
        return str;
    }

    public static /* synthetic */ Map A02() {
        Map<String, Integer> map = A03;
        if (A01[2].charAt(23) == '7') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[1] = "kE3yWNDHHw7";
        strArr[4] = "pIXzG0En7nL";
        return map;
    }

    public static void A05(C7N c7n) {
        if (A0B(c7n)) {
            return;
        }
        synchronized (C0525Il.class) {
            if (A04.get() != 0) {
                return;
            }
            A04.set(1);
            LQ.A06.execute(new U9(c7n));
        }
    }

    public static void A08(C7N c7n, String str) {
        int value;
        if (A0B(c7n)) {
            return;
        }
        synchronized (C0525Il.class) {
            if (A04.get() != 2) {
                value = (A03.containsKey(str) ? A03.get(str).intValue() : 0) + 1;
                A03.put(str, Integer.valueOf(value));
            } else {
                SharedPreferences sharedPreferences = c7n.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(116, 31, 104), c7n), 0);
                value = sharedPreferences.getInt(str, 0) + 1;
                sharedPreferences.edit().putInt(str, value).apply();
            }
            if (c7n.A04().A8f()) {
                String str2 = A01(43, 22, 42) + str + A01(0, 13, 4) + value;
            }
        }
    }

    @VisibleForTesting
    public static boolean A0A(double d, int i) {
        return i <= 0 || d >= 1.0d / ((double) i);
    }

    public static boolean A0B(C7N c7n) {
        if (c7n.A04().A8f()) {
            return false;
        }
        if (!IM.A0U(c7n)) {
            return true;
        }
        return A0A(c7n.A08().A00(), IM.A0C(c7n));
    }
}
