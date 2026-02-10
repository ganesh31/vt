package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Mw, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0635Mw extends WebChromeClient {
    public static byte[] A03;
    public static String[] A04 = {"YcV2lPdb1GD", "n5DgX5QSw4FQX59vcvxBmCs4C4mD4", "EksZFw55Ld98qazTViJtw6pSuONG6", "FQxvmp8vruM", "8OOSEuFQ7OrFhHkYKSo1UtYVyasxVGnA", "3ltH6wFp1GB97FT9l8RHOrWs4kHkX0iG", "Qgk2ZsNAH7VHvpqjGWkwA7olVBMIpezg", "lYuGhUBeP576iz9ihjd4qaMvDoX6gejl"};
    public final WeakReference<C0896Xc> A00;
    public final WeakReference<InterfaceC0633Mu> A01;
    public final WeakReference<C0630Mr> A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] - i3) - 79;
            if (A04[5].charAt(31) != 'G') {
                throw new RuntimeException();
            }
            A04[4] = "SJN5rebrF3WLAsOm1fkdotQMSgQRMUzH";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-108, -103, -108, 5, Ev3Constants.Opcode.XOR8, 43, Ev3Constants.Opcode.AND8, -33, 2, 39, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_16, -21, -8, -18, -4, -7, -13, -18, -72, -13, -8, -2, -17, -8, -2, -72, -21, -19, -2, -13, -7, -8, -72, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, -34, -23, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE32, -104, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_OPEN, -34, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_OPEN, -34, -104, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READF, -34, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READY, -29, -104, -71, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -74, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, 12, -6, -9, -12, 11, -2, -6, 12};
    }

    static {
        A01();
    }

    public C0635Mw(WeakReference<C0896Xc> weakReference, WeakReference<InterfaceC0633Mu> weakReference2, WeakReference<C0630Mr> weakReference3) {
        this.A00 = weakReference;
        this.A01 = weakReference2;
        this.A02 = weakReference3;
    }

    @SuppressLint({"CatchGeneralException"})
    private boolean A02(ValueCallback valueCallback) {
        C0896Xc c0896Xc = this.A00.get();
        if (c0896Xc == null || c0896Xc.A0D() == null || !C0784Sq.A09) {
            return false;
        }
        if (C0784Sq.A08 != null) {
            C0784Sq.A08.onReceiveValue(null);
            ValueCallback unused = C0784Sq.A08 = null;
        }
        ValueCallback unused2 = C0784Sq.A08 = valueCallback;
        try {
            Intent intent = new Intent(A00(15, 33, 59));
            intent.addCategory(A00(48, 32, 27));
            intent.setType(A00(0, 3, 27));
            c0896Xc.A0D().startActivityForResult(Intent.createChooser(intent, A00(3, 12, 112)), 1001);
            return true;
        } catch (Exception e) {
            c0896Xc.A07().A9D(A00(80, 8, 70), C02717s.A2a, new C02727t(e));
            ValueCallback unused3 = C0784Sq.A08 = null;
            return false;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strMessage = consoleMessage.message();
        C0630Mr c0630Mr = this.A02.get();
        if (!TextUtils.isEmpty(strMessage) && consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.LOG && c0630Mr != null) {
            c0630Mr.A04(strMessage);
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        C0630Mr timingLogger = this.A02.get();
        if (timingLogger != null) {
            timingLogger.A03();
        }
        InterfaceC0633Mu interfaceC0633Mu = this.A01.get();
        if (interfaceC0633Mu != null) {
            interfaceC0633Mu.ACD(i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        InterfaceC0633Mu listener = this.A01.get();
        if (listener != null) {
            listener.ACI(str);
        }
    }

    @Override // android.webkit.WebChromeClient
    @RequiresApi(api = 21)
    public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return A02(filePathCallback);
    }
}
