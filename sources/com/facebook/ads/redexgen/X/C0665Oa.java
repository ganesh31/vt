package com.facebook.ads.redexgen.X;

import android.webkit.WebResourceResponse;
import androidx.annotation.RequiresApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Oa, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0665Oa {
    public static byte[] A00;
    public static String[] A01 = {"qzld4Qy39Azn7KYrj1sXbPZPr2qv6GgB", "1yyYiWnNu", "Zg1voNH89a01plQdKkVOTIE3hJJ00If9", "AO", "oO", "LhD7lTYtuMCYkgD1PnemOg5ERT23PX0", "YB3LukNHUN2DaV56yaS9yy46zwl6QYin", "pfYbPlfLNAe5pcAyURRpn9lPUi7k7Z7a"};
    public static final String A02;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {21, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, -14, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LT16, -14, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, -14, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, -14, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVEF_32, 12, -14, Ev3Constants.Opcode.ARRAY_READ, -31, -29, -24, -27, -96, -19, -23, -13, -13, -96, -26, -17, -14, -96, -23, -19, -31, -25, -27, -96, -11, -14, -20, -70, -96, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.COM_WRITEDATA, -1, -1, -4, -1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -4, -3, -14, -5, -10, -5, -12, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -16, -18, -16, -11, -14, -15, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -13, -10, -7, -14, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -13, -4, -1, Ev3Constants.Opcode.OUTPUT_TIME_POWER, 2, -1, -7, -57, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -26, -30, -31, 21, 4, 9, 5, 14, 3, 5, -18, 5, 20, 23, 15, 18, 11, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.READ8, -22, -25, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, -21, -21, -31, -26, -33, -104, -34, -31, -28, Ev3Constants.Opcode.MAILBOX_CLOSE, -104, -19, -22, -28, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -104, -2, 32, 29, 17, 19, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR16, 23, 28, 21, Ev3Constants.Opcode.WRITE32, 23, 27, 15, 21, 19, Ev3Constants.Opcode.WRITE32, 35, 32, 26, -24, Ev3Constants.Opcode.WRITE32, -7, 27, 24, 12, 14, 28, 28, 18, 23, 16, Ev3Constants.Opcode.READ16, 31, 18, 13, 14, 24, Ev3Constants.Opcode.READ16, 30, 27, 21, -29, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ16, -16, -5, -6, -9, -15};
        String[] strArr = A01;
        if (strArr[7].charAt(12) != strArr[2].charAt(12)) {
            throw new RuntimeException();
        }
        A01[1] = "7l6kM9ADseoG9RLfCJpKjz7J";
        A00 = bArr;
    }

    static {
        A04();
        A02 = C0665Oa.class.getSimpleName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r5.equals(r0) != false) goto L14;
     */
    @androidx.annotation.Nullable
    @androidx.annotation.RequiresApi(api = 21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.webkit.WebResourceResponse A00(com.facebook.ads.redexgen.X.C0896Xc r8, com.facebook.ads.redexgen.X.C6M r9, android.webkit.WebResourceRequest r10, com.facebook.ads.redexgen.X.OY r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0665Oa.A00(com.facebook.ads.redexgen.X.Xc, com.facebook.ads.redexgen.X.6M, android.webkit.WebResourceRequest, com.facebook.ads.redexgen.X.OY, boolean):android.webkit.WebResourceResponse");
    }

    @RequiresApi(api = 21)
    public static WebResourceResponse A01(HashMap<String, String> responseHeaders, String str, File file) throws FileNotFoundException {
        return A02(responseHeaders, str, new FileInputStream(file));
    }

    @RequiresApi(api = 21)
    public static WebResourceResponse A02(HashMap<String, String> responseHeaders, String str, InputStream inputStream) {
        return new WebResourceResponse(str, null, 200, A03(106, 2, 11), responseHeaders, inputStream);
    }

    public static void A05(C7N c7n, String str, String str2) throws JSONException {
        C02727t c02727t = new C02727t(A03(51, 3, 116));
        c02727t.A03(1);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(A03(176, 2, 31), str);
            jSONObject.put(A03(178, 3, 28), str2);
            c02727t.A05(jSONObject);
        } catch (JSONException unused) {
        }
        c7n.A07().A9D(A03(173, 3, 124), C02717s.A12, c02727t);
    }
}
