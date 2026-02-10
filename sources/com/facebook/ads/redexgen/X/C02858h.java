package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.facebook.ads.redexgen.X.8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02858h {
    public static byte[] A01;
    public final File A00;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.UI_BUTTON, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.JR_LT8, -72, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.OUTPUT_POLARITY, -74, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_SPEED, -72, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -74, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, -72, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -74, -67, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT16, -73, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READF, -65, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITEF, -57};
    }

    public C02858h(File file) {
        this.A00 = file;
    }

    public static C02858h A00(String str, Context context) throws IOException {
        File filesDir = new File(context.getFilesDir(), A01(64, 9, 55));
        A03(filesDir);
        File fbsdklogDir = new File(filesDir, str);
        A03(fbsdklogDir);
        return new C02858h(fbsdklogDir);
    }

    public static void A03(File file) throws IOException {
        if (file.exists() || file.mkdir()) {
            if (file.isDirectory()) {
                return;
            }
            final String str = String.format(Locale.US, A01(0, 33, 58), file.getCanonicalPath());
            throw new RuntimeException(str) { // from class: com.facebook.ads.redexgen.X.8i
            };
        }
        final String str2 = String.format(Locale.US, A01(33, 31, 27), file.getCanonicalPath());
        throw new RuntimeException(str2) { // from class: com.facebook.ads.redexgen.X.8i
        };
    }

    public final C02858h A04(String str) throws IOException {
        File file = new File(this.A00, str);
        A03(file);
        return new C02858h(file);
    }

    public final File A05() {
        return this.A00;
    }
}
