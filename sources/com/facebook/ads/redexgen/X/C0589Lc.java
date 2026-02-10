package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Lc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0589Lc {
    public static byte[] A00;
    public static final String A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{Ev3Constants.Opcode.JR_LT8, -105, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MOVEF_F, -110, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MATH, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.COM_READ, -128, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP0, -107, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.MOVEF_F, -128, -110, -110, -108, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MATH, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.COM_READ, -128, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP0, -107, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.CP_EQ16, -103, -104, -96, Ev3Constants.Opcode.RANDOM, -101, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_WRITE};
    }

    static {
        A01();
        A01 = C0589Lc.class.getSimpleName();
    }

    public static boolean A02(C0896Xc c0896Xc) {
        return A03(c0896Xc) && C0590Ld.A03(c0896Xc);
    }

    public static boolean A03(C0896Xc c0896Xc) {
        if (c0896Xc == null) {
            return true;
        }
        try {
            PowerManager powerManager = (PowerManager) c0896Xc.getSystemService(A00(60, 5, 18));
            if (Build.VERSION.SDK_INT >= 20) {
                return powerManager.isInteractive();
            }
            return powerManager.isScreenOn();
        } catch (Exception e) {
            Log.e(A01, A00(0, 60, 8), e);
            c0896Xc.A07().A9C(A00(65, 5, 73), C02717s.A2R, new C02727t(e));
            return true;
        }
    }
}
