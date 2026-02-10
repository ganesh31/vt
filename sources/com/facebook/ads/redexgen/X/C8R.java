package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.8R, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C8R {
    public static String A00;
    public static byte[] A01;
    public static String[] A02 = {"Qr1EFu0kx1tI01867m6ODqfSZ9SwtWDI", "3TYgkAWbIjP9kMvunjr7VwfmqgOZ7ZQ4", "kyx9q1x7DLL5BxK3faNs604Sw4dxbCMr", "cJW9lkVABx2P1Kp63XktrUnlRFV2zQAL", "nhxLXaLaMxGTsXNVJcvnwyCHZZV2RS3H", "y9xLyKazRl3zNBUnfIZmAOMjGK0AXhl4", "DTEqb4TbXnNBCaxA5atVnYK0pSb9DMUi", "fZvghiN"};
    public static final AtomicBoolean A03;
    public static final AtomicReference<String> A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.RL16, 25, 8, 5, 9, 2, 15, 9, Ev3Constants.Opcode.OR32, 9, 24, 27, 3, 30, 7, Ev3Constants.Opcode.XOR32, 3, 30, Ev3Constants.Opcode.RL16, 2, 8, 30, 3, 5, 8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_LT16, 24, 28, 18, 29, Ev3Constants.Opcode.JR_NEQ16, 30, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQF, 10, 32, Ev3Constants.Opcode.AND8, 39, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.CP_GT16, 16, 20, 0, 5, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, 20, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.INIT_BYTES, 1, 24, 20, 22, Ev3Constants.Opcode.CP_LTEQ16, 29, 26, 24, 30, 25, 20, 20, 16, Ev3Constants.Opcode.CP_LTEQ16, 26, 31, 8, Ev3Constants.Opcode.CP_LTEQ16, 18, 21, 15, 30, 9, 21, 26, 23, Ev3Constants.Opcode.CP_LTEQ16, 14, 26, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, 32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, 32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, 12, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_16, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, 22, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, 39, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_16, 22, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, 24, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_8};
    }

    static {
        A08();
        A00 = A00(80, 7, 82);
        A03 = new AtomicBoolean();
        A04 = new AtomicReference<>();
    }

    @TargetApi(17)
    @VisibleForTesting
    public static String A01(C7N c7n) {
        return WebSettings.getDefaultUserAgent(c7n);
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A02(final C7N c7n) {
        FutureTask futureTask = new FutureTask(new Callable<String>() { // from class: com.facebook.ads.redexgen.X.8Q
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final String call() {
                String browserUserAgent = (String) C8R.A04.get();
                if (browserUserAgent != null) {
                    return browserUserAgent;
                }
                WebView webView = new WebView(c7n.getApplicationContext());
                webView.setWebViewClient(new WebViewClient() { // from class: com.facebook.ads.redexgen.X.8P
                    @Override // android.webkit.WebViewClient
                    @RequiresApi(api = 26)
                    public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                        N0.A02(C02717s.A2g);
                        return true;
                    }
                });
                String userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                if (userAgentString != null) {
                    C8R.A04.set(userAgentString);
                }
                return userAgentString;
            }
        });
        for (int i = 0; i < 3; i++) {
            LF.A00(futureTask);
            try {
                return (String) futureTask.get();
            } catch (Throwable th) {
                A09(c7n, th);
                SystemClock.sleep(500L);
            }
        }
        return null;
    }

    public static String A03(C7N c7n, AnonymousClass82 anonymousClass82) {
        String strA07 = anonymousClass82.A07();
        if (TextUtils.isEmpty(strA07)) {
            boolean andSet = A03.getAndSet(true);
            String[] strArr = A02;
            if (strArr[4].charAt(26) != strArr[3].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "SlGltdwaGCQXXY2U2bjZ1NfeES9SOW6r";
            strArr2[0] = "AnJMWH4pc3dV3Xqon1tLsffrk7nZCcYt";
            if (!andSet) {
                InterfaceC02707r interfaceC02707rA07 = c7n.A07();
                int i = C02717s.A1Z;
                String bundle = A00(73, 7, 29);
                C02727t c02727t = new C02727t(bundle);
                String bundle2 = A00(116, 7, 65);
                interfaceC02707rA07.A9C(bundle2, i, c02727t);
            }
        }
        return strA07;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A04(C7N c7n, boolean z) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        if (c7n == null) {
            return A00;
        }
        if (z) {
            return System.getProperty(A00(123, 10, 74));
        }
        String str = A04.get();
        if (str != null) {
            return str;
        }
        long spUserAgentRefresh = IJ.A01(c7n);
        String strA00 = A00(143, 23, 90);
        String strA002 = A00(133, 10, 64);
        String strA003 = A00(88, 28, 104);
        if (spUserAgentRefresh > 0) {
            String browserUserAgent = ProcessUtils.getProcessSpecificName(strA003, c7n);
            SharedPreferences sharedPreferences = c7n.getSharedPreferences(browserUserAgent, 0);
            String string = sharedPreferences.getString(strA002, null);
            long j = sharedPreferences.getLong(strA00, 0L);
            if (!TextUtils.isEmpty(string) && System.currentTimeMillis() - j < spUserAgentRefresh) {
                A04.set(string);
                return string;
            }
        }
        String strA01 = null;
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                strA01 = A01(c7n);
                A04.set(strA01);
            } catch (Throwable th) {
                A09(c7n, th);
            }
        }
        if (strA01 == null) {
            strA01 = A02(c7n);
        }
        if (strA01 == null) {
            return A00;
        }
        String[] strArr = A02;
        String str2 = strArr[4];
        String browserUserAgent2 = strArr[3];
        if (str2.charAt(26) != browserUserAgent2.charAt(26)) {
            throw new RuntimeException();
        }
        A02[7] = "Kvz6zSF";
        if (spUserAgentRefresh > 0) {
            SharedPreferences sharedPreferences2 = c7n.getSharedPreferences(ProcessUtils.getProcessSpecificName(strA003, c7n), 0);
            sharedPreferences2.edit().putString(strA002, A04.get()).apply();
            sharedPreferences2.edit().putLong(strA00, System.currentTimeMillis()).apply();
        }
        return strA01;
    }

    public static String A05(AnonymousClass82 anonymousClass82, C7N c7n) {
        if (IJ.A04(c7n)) {
            return A00(63, 5, 117) + A03(c7n, anonymousClass82) + A00(39, 6, WorkQueueKt.MASK) + anonymousClass82.A06() + A00(45, 6, 121) + anonymousClass82.A04() + A00(38, 1, 111);
        }
        return A00(0, 0, 40);
    }

    public static String A06(AnonymousClass82 anonymousClass82, C7N c7n, boolean z) {
        return A04(c7n, z) + A00(0, 38, WorkQueueKt.MASK) + c7n.A04().A7z() + A00(57, 6, 54) + AnonymousClass82.A03 + A00(38, 1, 111) + A05(anonymousClass82, c7n) + A00(68, 5, 69) + c7n.A04().A80() + A00(51, 6, 77) + Locale.getDefault().toString() + A00(87, 1, 79);
    }

    public static void A09(C7N c7n, Throwable th) {
        c7n.A07().A9C(A00(166, 8, 84), C02717s.A2f, new C02727t(th));
    }
}
