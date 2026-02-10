package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.Oz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0689Oz {
    public static byte[] A09;
    public static String[] A0A = {"wShQC8dEdCdDsonD9ckCi5w9U", "b5c2oWnzHv5UWiyt71KIAMilmtcSqC1N", "4oZvc6d7ZwR5AqDgCDxuZ3", "CpRmP5RSNkzg3ZlMUDzKwsVogZKCCIfv", "sNKw3geGf4TvnRH7EsTwjKTQ1PVdzKbr", "vkOXVJfFXuiRjckYDq31YMz3bRLaI4ty", "WCP05eFM3owSSVORqqhL5dWCzqIHotme", "3PgjMBtjqMKuKf4b6dM3cFumw"};
    public String A00;
    public String A01;
    public final C7N A02;
    public final InterfaceC0514Ia A03;
    public final C0522Ii A04;
    public final C0688Oy A05;
    public final String A06;
    public final Map<String, String> A07;
    public final boolean A08;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 9);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-110, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_POWER, -97, -98, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -100, -103, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -101, -128, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -110, -110, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP_SET, 127, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.KEEP_ALIVE, -103, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, -99, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP2, -98, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -102, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.BP2, -96, -101, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_SET, -65, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITEF, -110, Ev3Constants.Opcode.BP3, -100, Ev3Constants.Opcode.BP3, -110, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP1, -107, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -106, -110, Ev3Constants.Opcode.BP3, -102, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.TIMER_READY, 127, Ev3Constants.Opcode.KEEP_ALIVE, 127, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.TIMER_READ, 127, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.ARRAY};
    }

    static {
        A04();
    }

    public C0689Oz(C7N c7n, C0688Oy c0688Oy, InterfaceC0514Ia interfaceC0514Ia, Map<String, String> metricsData, String str) {
        this.A02 = c7n;
        this.A05 = c0688Oy;
        this.A03 = interfaceC0514Ia;
        this.A07 = metricsData;
        this.A06 = str;
        this.A04 = new C0522Ii(this.A06, this.A03);
        this.A08 = IK.A1b(c0688Oy.getContext());
    }

    private void A01() {
        HashMap map = new HashMap();
        map.put(A00(50, 10, 13), A00(60, 9, 98));
        A07(map);
    }

    private void A02() {
        this.A04.A04(EnumC0521Ih.A0Z, null);
    }

    private void A03() {
        HashMap map = new HashMap();
        map.put(A00(50, 10, 13), A00(23, 16, 34));
        A07(map);
    }

    private void A05(String str) throws JSONException {
        HashMap map = new HashMap();
        map.put(A00(83, 10, 17), String.valueOf(str));
        HashMap map2 = new HashMap();
        map2.put(A00(50, 10, 13), A00(69, 14, 29));
        map2.put(A00(39, 11, 87), C0577Kq.A01(map));
        A07(map2);
    }

    private void A06(String str, float f, float f2) throws JSONException {
        HashMap map = new HashMap();
        map.put(A00(12, 11, 21), str);
        map.put(A00(93, 1, 87), String.valueOf(f));
        map.put(A00(94, 1, 63), String.valueOf(f2));
        HashMap map2 = new HashMap();
        map2.put(A00(50, 10, 13), A00(0, 12, 39));
        map2.put(A00(39, 11, 87), C0577Kq.A01(map));
        A07(map2);
    }

    private void A07(Map<String, String> data) {
        if (TextUtils.isEmpty(this.A06)) {
            return;
        }
        data.putAll(this.A07);
        data.putAll(P0.A01(this.A02, this.A00, this.A01));
        this.A03.A9P(this.A06, data);
        if (A0A[2].length() != 22) {
            throw new RuntimeException();
        }
        String[] strArr = A0A;
        strArr[0] = "HxovkwELrWr5bBRZF5CQfpfOo";
        strArr[7] = "TU6dTWUJiKZlmHYRZZZtjyCrH";
    }

    @JavascriptInterface
    public void initializeLogging(String str, String str2) {
        if (!this.A08) {
            return;
        }
        this.A00 = str;
        this.A01 = str2;
    }

    @JavascriptInterface
    public void logButtonClick(String str, float f, float f2) throws JSONException {
        if (!this.A08) {
            return;
        }
        A06(str, f, f2);
    }

    @JavascriptInterface
    public void logEndCardShowUp() {
        if (!this.A08) {
            return;
        }
        A03();
    }

    @JavascriptInterface
    public void logGameLoad() {
        if (!this.A08) {
            return;
        }
        A01();
    }

    @JavascriptInterface
    public void logLevelComplete(String str) throws JSONException {
        if (!this.A08) {
            return;
        }
        A05(str);
    }

    @JavascriptInterface
    public void onCTAClick() {
        A02();
        this.A05.A0A();
    }
}
