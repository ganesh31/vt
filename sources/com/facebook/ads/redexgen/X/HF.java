package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class HF {
    public static byte[] A02;
    public static String[] A03 = {"2vgHHNtNZJ1WxKEppolEPc2", "lbKWiHT2HnrPSBgBgZVZVrC", "p1pYryRxBg", "rCxtm6vkNG2bWoXoJdxxjskqKNDN5Kge", "TYZf9lv9x0UgNtEZZHxlgSmQBCbGmWlY", "u6IPLEv9xOnB74aoRklm7WE", "Z30lic3Fqe0VAj0ya9IGor1hnYGgG8mG", "b3mjScNRx4zKwX8xn0Ix2ECglBIx2QhY"};
    public final File A00;
    public final File A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{Ev3Constants.Opcode.ARRAY, 21, 16, Ev3Constants.Opcode.ARRAY, 3, 2, 4, 12, 22, 17, Ev3Constants.Opcode.ARRAY, 7, 10, 13, 6, Ev3Constants.Opcode.ARRAY, -72, -20, -21, -11, -31, 20, 15, 13, 9, 3, -26, 9, 12, 5, -20, 24, 30, 21, 13, 23, Ev3Constants.Opcode.COM_READY, 29, Ev3Constants.Opcode.READ16, 12, 27, 14, 10, 29, 14, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READY, -107, -30, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_READDATA, -32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITEF, -30, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, -32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READDATA, -30, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, -25, Ev3Constants.Opcode.RANDOM, -1, 43, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.XOR8, 32, Ev3Constants.Opcode.XOR32, -29, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.XOR32, 29, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MAILBOX_READY};
    }

    static {
        A02();
    }

    public HF(File file) {
        this.A01 = file;
        this.A00 = new File(file.getPath() + A00(16, 4, 42));
    }

    private void A01() {
        if (this.A00.exists()) {
            this.A01.delete();
            this.A00.renameTo(this.A01);
        }
    }

    public final InputStream A03() throws FileNotFoundException {
        A01();
        return new FileInputStream(this.A01);
    }

    public final OutputStream A04() throws IOException {
        if (this.A01.exists()) {
            File file = this.A00;
            String[] strArr = A03;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "FxkW6SFFrcCWH5cdSep84Lf";
            strArr2[1] = "8vd3vxxvKqQnEXmGYAGwZYW";
            if (!file.exists()) {
                if (!this.A01.renameTo(this.A00)) {
                    Log.w(A00(20, 10, 64), A00(72, 21, 92) + this.A01 + A00(0, 16, 65) + this.A00);
                }
            } else {
                this.A01.delete();
            }
        }
        try {
            OutputStream str = new HE(this.A01);
            return str;
        } catch (FileNotFoundException e) {
            if (this.A01.getParentFile().mkdirs()) {
                try {
                    File parent = this.A01;
                    OutputStream str2 = new HE(parent);
                    return str2;
                } catch (FileNotFoundException e2) {
                    throw new IOException(A00(30, 16, 73) + this.A01, e2);
                }
            }
            throw new IOException(A00(46, 26, 14) + this.A01, e);
        }
    }

    public final void A05() {
        this.A01.delete();
        this.A00.delete();
    }

    public final void A06(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.A00.delete();
    }
}
