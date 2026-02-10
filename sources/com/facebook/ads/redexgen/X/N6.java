package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: assets/audience_network.dex */
public final class N6 {
    public static byte[] A00;
    public static String[] A01 = {"y0bG", "5JZfgaaWSogkW6CLjfjWUpC4SZDBnyft", "n2Gy4uoDZ6R42oJOJFciNGvUDpuCFsrY", "5ngtkuzSlt3rkDwwAmiTxWGxDtSc3Osy", "THEbbJWzjj3eFDlXZnSzsYrmSmbq8w3u", "z1FkhoLSx5iYuLnsFM", "3teRnM8c4jgHocWnqrQSqB4Xqv7CtSGf", "kWJrKkGk49E8x2kcQZmrso6J6ECpLyYL"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[2].charAt(11) == strArr[3].charAt(11)) {
                throw new RuntimeException();
            }
            A01[0] = "y3Jx6HlNhV60F8H6sy5VNq1urpo6ww";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 46);
            i4++;
        }
    }

    public static void A02() {
        A00 = new byte[]{-4, -3, 10, 16, 15, Ev3Constants.Opcode.COM_TEST, -3, 7, -4, 9, 6, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -69, -69, -73, -70, -127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQ32, -66, -66, -66, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_EQ8, -70, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TEST, -74, -74, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.OUTPUT_READY, -74, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -70, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.BP_SET, -127, -127, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ16, -128, -72, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -75, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, -67, -128, -75, Ev3Constants.Opcode.ARRAY, -65, -127, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY, -96, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE};
    }

    static {
        A02();
    }

    public static String A01(@Nullable String str) {
        return TextUtils.isEmpty(str) ? A00(38, 25, 36) : String.format(Locale.US, A00(11, 27, 25), str);
    }

    public static void A03(WebView webView) {
        webView.loadUrl(A00(0, 11, 109));
        webView.clearCache(true);
    }

    @TargetApi(21)
    public static void A04(WebView webView) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WebSettings settings = webView.getSettings();
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        } else {
            try {
                WebSettings.class.getMethod(A00(63, 19, 47), new Class[0]).invoke(settings, 0);
            } catch (Exception unused) {
            }
        }
    }
}
