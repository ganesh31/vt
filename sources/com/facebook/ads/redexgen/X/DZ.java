package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class DZ {
    public static byte[] A02;
    public final HF A00;
    public final File A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-101, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -71, -69, -74, -74, -75, -72, -70, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_LT32, -68, Ev3Constants.Opcode.OUTPUT_POSITION, -72, -71, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -128, Ev3Constants.Opcode.JR_LT32};
    }

    public DZ(File file) {
        this.A01 = file;
        this.A00 = new HF(file);
    }

    public final void A02(DownloadAction... downloadActionArr) throws IOException {
        DataOutputStream dataOutputStream = null;
        try {
            dataOutputStream = new DataOutputStream(this.A00.A04());
            dataOutputStream.writeInt(0);
            dataOutputStream.writeInt(downloadActionArr.length);
            for (DownloadAction downloadAction : downloadActionArr) {
                DownloadAction.A03(downloadAction, dataOutputStream);
            }
            this.A00.A06(dataOutputStream);
            C0508Hs.A0X(null);
        } catch (Throwable th) {
            C0508Hs.A0X(dataOutputStream);
            throw th;
        }
    }

    public final DownloadAction[] A03(DownloadAction.Deserializer... deserializerArr) throws IOException {
        if (!this.A01.exists()) {
            return new DownloadAction[0];
        }
        try {
            InputStream inputStreamA03 = this.A00.A03();
            DataInputStream dataInputStream = new DataInputStream(inputStreamA03);
            int i = dataInputStream.readInt();
            if (i <= 0) {
                int actionCount = dataInputStream.readInt();
                DownloadAction[] downloadActionArr = new DownloadAction[actionCount];
                for (int i2 = 0; i2 < actionCount; i2++) {
                    downloadActionArr[i2] = DownloadAction.A00(deserializerArr, dataInputStream);
                }
                C0508Hs.A0X(inputStreamA03);
                return downloadActionArr;
            }
            throw new IOException(A00(0, 33, 26) + i);
        } catch (Throwable th) {
            C0508Hs.A0X(null);
            throw th;
        }
    }
}
