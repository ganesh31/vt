package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class HE extends OutputStream {
    public static byte[] A02;
    public boolean A00 = false;
    public final FileOutputStream A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 56);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE16_8};
    }

    public HE(File file) throws FileNotFoundException {
        this.A01 = new FileOutputStream(file);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        flush();
        try {
            this.A01.getFD().sync();
        } catch (IOException e) {
            Log.w(A00(0, 10, 22), A00(10, 31, 54), e);
        }
        this.A01.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.A01.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        this.A01.write(i);
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr) throws IOException {
        this.A01.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
        this.A01.write(bArr, i, i2);
    }
}
