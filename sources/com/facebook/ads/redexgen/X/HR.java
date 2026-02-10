package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public final class HR implements QF {
    public static byte[] A04;
    public int A00;

    @Nullable
    public String A01;

    @Nullable
    public Map<String, List<String>> A02;

    @Nullable
    public byte[] A03;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST};
    }

    public HR(HttpURLConnection httpURLConnection, @Nullable byte[] bArr) {
        try {
            this.A00 = httpURLConnection.getResponseCode();
            this.A01 = httpURLConnection.getURL().toString();
        } catch (IOException e) {
            Log.e(getClass().getSimpleName(), A00(0, 13, 34), e);
        }
        this.A02 = httpURLConnection.getHeaderFields();
        this.A03 = bArr;
    }

    @Override // com.facebook.ads.redexgen.X.QF
    @Nullable
    public final byte[] A5r() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.QF
    @Nullable
    public final String A5s() {
        byte[] bArr = this.A03;
        if (bArr != null) {
            return new String(bArr);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.QF
    @Nullable
    public final Map<String, List<String>> A6r() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.QF
    public final int A7m() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.QF
    @Nullable
    public final String getUrl() {
        return this.A01;
    }
}
