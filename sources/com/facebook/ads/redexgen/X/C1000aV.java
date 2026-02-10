package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.aV, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1000aV implements C0K {
    public static String A07;
    public static byte[] A08;
    public static String[] A09 = {"0sQYFfkZHHeVMKUBSEw8nV", "OMjsYZjecgzBPFsO2qu9DXSbxh5JXpo7", "UT2rHb55ERwVxNOqpRWPVvfe1UkWVyPP", "dnZnJ0uYb7k8tLcQy7f3QyFDUQrwjEiR", "oxpcdWRNT0kUjhHWpmvIkR5l", "M5dLDfrAE2TxcxVuZGCd0hZ7u7RiqVG3", "YVmAwTI", "30bRwIya64cDsyZ9K4ZP4bQrXzvqCneG"};
    public int A00;
    public InputStream A01;
    public HttpURLConnection A02;
    public final String A03;
    public volatile int A04;
    public volatile int A05;

    @Nullable
    public volatile String A06;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 93);
            if (A09[7].charAt(10) == 'N') {
                throw new RuntimeException();
            }
            A09[3] = "xmylGJpTyqy6yVXTtCE3KaogQJsBWdto";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-65, 8, 18, -65, 8, 13, 19, 4, 17, 17, 20, 15, 19, 4, 3, -65, 19, 14, -65, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.XOR32, 28, 39, 27, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OR32, 25, 25, Ev3Constants.Opcode.AND32, 24, 39, Ev3Constants.Opcode.COM_GET, -19, -31, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE16_16, -18, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR16, -5, -31, -100, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -110, Ev3Constants.Opcode.COM_TEST, -31, -32, -32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_TEST, -26, Ev3Constants.Opcode.MAILBOX_TEST, -31, -32, -110, Ev3Constants.Opcode.MAILBOX_TEST, -27, -110, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_SET, -27, Ev3Constants.Opcode.COM_WRITEFILE, -32, -26, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, 8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_16, -27, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, 43, Ev3Constants.Opcode.MOVE16_8, -27, 43, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, -27, Ev3Constants.Opcode.AND16, -1, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MAILBOX_READ, 30, 35, Ev3Constants.Opcode.RL16, 29, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, 31, 29, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MAILBOX_READ, 2, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.XOR32, 15, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.AND32, -3, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, 31, 29, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR8, -17, 28, 28, 25, 28, Ev3Constants.Opcode.READ32, 16, 15, 30, 13, 18, 19, 24, 17, Ev3Constants.Opcode.READ32, 19, 24, 16, 25, Ev3Constants.Opcode.READ32, 16, 28, 25, 23, Ev3Constants.Opcode.READ32, -31, 14, 14, 11, 14, -68, 11, 12, 1, 10, 5, 10, 3, -68, -1, 11, 10, 10, 1, -1, 16, 5, 11, 10, -68, 2, 11, 14, -68, 10, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, -27, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, -27, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.AND32, -27, 43, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE8_32, -27, Ev3Constants.Opcode.WRITE32, -6, -6, -10, Ev3Constants.Opcode.MAILBOX_TEST, -8, -14, Ev3Constants.Opcode.MAILBOX_WRITE, -11, -5, -8, -23, -21, 1, -5, -8, -14, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.MAILBOX_READ, -3, -15, -17, 2, -9, -3, -4, 18, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_16, -29, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE8_16, -29, -21, -6, 7, 0, -2, Ev3Constants.Opcode.READF, -34, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -103, Ev3Constants.Opcode.MAILBOX_READY, -24, -25, -19, -34, -25, -19, -103, -30, -25, -33, -24, -103, -33, -21, -24, -26, -103, 15, Ev3Constants.Opcode.OR32, 30, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 43, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MAILBOX_CLOSE, 27, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, -25, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR, -25, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, 1, -25, -9, Ev3Constants.Opcode.COM_READDATA, -73, 4, 0, 4, -4, Ev3Constants.Opcode.COM_READDATA, -73, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQF, 25, Ev3Constants.Opcode.MOVE8_16};
    }

    static {
        A04();
        A07 = C1000aV.class.getSimpleName();
    }

    public C1000aV(String str) {
        this(str, C0I.A01(str));
    }

    public C1000aV(String str, int i) {
        this(str);
        this.A00 = i;
    }

    public C1000aV(String str, @Nullable String str2) {
        this.A05 = Integer.MIN_VALUE;
        this.A00 = -1;
        this.A03 = (String) C0J.A00(str);
        this.A06 = str2;
    }

    private int A00(HttpURLConnection httpURLConnection, int i, int i2) throws IOException {
        int contentLength = httpURLConnection.getContentLength();
        return i2 == 200 ? contentLength : i2 == 206 ? contentLength + i : this.A05;
    }

    private HttpURLConnection A02(int i, int i2) throws C1002aX, IOException {
        String strA01;
        HttpURLConnection httpURLConnection;
        int code;
        int i3 = 0;
        String headerField = this.A03;
        do {
            StringBuilder sb = new StringBuilder();
            sb.append(A01(234, 16, 102));
            if (i > 0) {
                strA01 = A01(19, 13, 86) + i;
            } else {
                strA01 = A01(0, 0, 78);
            }
            sb.append(strA01);
            sb.append(A01(15, 4, 66));
            sb.append(headerField);
            sb.toString();
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            if (i > 0) {
                httpURLConnection.setRequestProperty(A01(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 5, 60), A01(322, 6, WorkQueueKt.MASK) + i + A01(50, 1, 18));
            }
            if (i2 > 0) {
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
            }
            int code2 = httpURLConnection.getResponseCode();
            this.A04 = code2;
            String[] strArr = A09;
            String url = strArr[1];
            String str = strArr[5];
            int iCharAt = url.charAt(4);
            int redirectCount = str.charAt(4);
            if (iCharAt == redirectCount) {
                throw new RuntimeException();
            }
            String[] strArr2 = A09;
            strArr2[2] = "PLgwygtF0FJvu0SiSas8utQP577qcxnM";
            strArr2[0] = "YPLv6eSsZkmOoYsRk43xhT";
            code = (code2 == 301 || code2 == 302 || code2 == 303) ? 1 : 0;
            if (code != 0) {
                headerField = httpURLConnection.getHeaderField(A01(226, 8, 49));
                i3++;
                httpURLConnection.disconnect();
            }
            if (i3 > 5) {
                String url2 = A01(293, 20, 106) + i3;
                throw new C1002aX(url2);
            }
        } while (code != 0);
        return httpURLConnection;
    }

    private void A03() throws C1002aX, IOException {
        String str = A01(255, 23, 28) + this.A03;
        HttpURLConnection httpURLConnectionA02 = null;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnectionA02 = A02(0, 10000);
                this.A05 = httpURLConnectionA02.getContentLength();
                this.A06 = httpURLConnectionA02.getContentType();
                inputStream = httpURLConnectionA02.getInputStream();
                Log.i(A07, A01(74, 18, 104) + this.A03 + A01(313, 9, 58) + this.A06 + A01(32, 18, 100) + this.A05);
                C0I.A05(inputStream);
            } catch (IOException e) {
                Log.e(A07, A01(129, 25, 77) + this.A03, e);
                C0I.A05(inputStream);
                if (httpURLConnectionA02 == null) {
                    return;
                }
            }
            httpURLConnectionA02.disconnect();
        } catch (Throwable th) {
            C0I.A05(inputStream);
            if (httpURLConnectionA02 != null) {
                httpURLConnectionA02.disconnect();
            }
            throw th;
        }
    }

    private final void A05(int i, int i2) throws C1002aX {
        try {
            this.A02 = A02(i, i2);
            this.A06 = this.A02.getContentType();
            this.A01 = new BufferedInputStream(this.A02.getInputStream(), 8192);
            this.A05 = A00(this.A02, i, this.A02.getResponseCode());
        } catch (IOException e) {
            throw new C1002aX(A01(154, 29, 63) + this.A03 + A01(19, 13, 86) + i, e);
        }
    }

    public final int A06() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final void ADG(int i) throws C1002aX {
        A05(i, this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final void close() throws C1002aX {
        HttpURLConnection httpURLConnection = this.A02;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (NullPointerException e) {
                throw new C1002aX(A01(92, 37, 93), e);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final synchronized int length() throws C1002aX {
        if (this.A05 == Integer.MIN_VALUE) {
            A03();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final int read(byte[] bArr) throws C1002aX {
        InputStream inputStream = this.A01;
        String strA01 = A01(183, 24, 104);
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new FP(A01(278, 15, 96) + this.A03 + A01(0, 15, 66), e);
            } catch (IOException e2) {
                throw new C1002aX(strA01 + this.A03, e2);
            }
        }
        throw new C1002aX(strA01 + this.A03 + A01(51, 23, 21));
    }

    public final String toString() {
        return A01(207, 19, 41) + this.A03 + A01(328, 1, 87);
    }
}
