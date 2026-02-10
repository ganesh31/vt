package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Dl, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0401Dl implements Runnable {
    public static byte[] A02;
    public final /* synthetic */ C0409Dt A00;
    public final /* synthetic */ DownloadAction[] A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{30, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_32, 23, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT32, 25, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, 25, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, 23};
    }

    public RunnableC0401Dl(C0409Dt c0409Dt, DownloadAction[] downloadActionArr) {
        this.A00 = c0409Dt;
        this.A01 = downloadActionArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            try {
                this.A00.A09.A02(this.A01);
            } catch (IOException e) {
                Log.e(A00(0, 15, 36), A00(15, 26, 71), e);
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
