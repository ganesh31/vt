package com.facebook.ads.redexgen.X;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class N4 extends WebChromeClient {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE32, -57, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.WRITEF, -57, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ16, -57, -100, Ev3Constants.Opcode.UI_WRITE, -102, -67, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -73, -68, -75, Ev3Constants.Opcode.JR_EQ32, -66, Ev3Constants.Opcode.FILE, -67, -75, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_EQ32};
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (BuildConfigApi.isDebug()) {
            String str = A00(0, 17, 30) + consoleMessage.message();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        if (BuildConfigApi.isDebug()) {
            String str = A00(17, 18, 10) + i;
        }
    }
}
