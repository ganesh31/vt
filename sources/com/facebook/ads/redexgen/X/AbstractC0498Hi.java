package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Hi, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC0498Hi implements QV {
    public static byte[] A01;
    public static String[] A02 = {"rzjVC70O4bd9DzHjbWZgWXgUSmVLYSU4", "d5zo8W4K", "Hv98ROwnq0amXTKQof8zpMynpU6nXYzw", "m02wtPmJvn7xvEVIhgILVdsvYaekd1y1", "NwXA6aDXoJPzKJxJycW", "lujFiBBwg3lGF", "5iNla1hEs57TMoL8Mlh58N0Q757SBHKY", "iek06qmxI9TIJY"};
    public final QW A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 14);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQF, -128, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP_SET, -98, -67, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MEMORY_USAGE, -65, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.OUTPUT_POWER, -67, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE32, -102, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READF, -68, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.COM_READY, -57, -68, -71, -72, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.COM_READ, -100};
    }

    static {
        A01();
    }

    public AbstractC0498Hi(QW qw) {
        this.A00 = qw;
    }

    @Override // com.facebook.ads.redexgen.X.QV
    public final boolean AAy(QT qt) {
        QF qfA00 = qt.A00();
        if (this.A00.A8o()) {
            Log.e(AbstractC0498Hi.class.getSimpleName(), A00(14, 27, 78), qt);
        }
        if (qfA00 != null && qfA00.A7m() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.QV
    public final HttpURLConnection ADI(String str, @Nullable Proxy proxy) throws IOException {
        URL url = new URL(str);
        if (proxy == null) {
            return (HttpURLConnection) url.openConnection();
        }
        return (HttpURLConnection) url.openConnection(proxy);
    }

    @Override // com.facebook.ads.redexgen.X.QV
    public final InputStream ADJ(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getInputStream();
    }

    @Override // com.facebook.ads.redexgen.X.QV
    public final OutputStream ADK(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getOutputStream();
    }

    @Override // com.facebook.ads.redexgen.X.QV
    public final void ADa(HttpURLConnection httpURLConnection, QR qr, String str) throws IOException {
        httpURLConnection.setRequestMethod(qr.A02());
        httpURLConnection.setDoOutput(qr.A04());
        httpURLConnection.setDoInput(qr.A03());
        if (str != null) {
            httpURLConnection.setRequestProperty(A00(41, 12, 73), str);
        }
        httpURLConnection.setRequestProperty(A00(0, 14, 10), A00(53, 5, 86));
    }

    @Override // com.facebook.ads.redexgen.X.QV
    public final byte[] ADw(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[16384];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                byteArrayOutputStream.flush();
                byte[] data = byteArrayOutputStream.toByteArray();
                return data;
            }
            if (A02[4].length() != 19) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[2] = "eO7qbggyddGiOQuVn8N8jDULGwym82oB";
            strArr[6] = "iN6CFd4LV6hdOWp44ZZbGtT2nODAuDvC";
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QV
    public final void AGA(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(bArr);
    }
}
