package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01271r {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.OR16, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_32, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, 35, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_16};
    }

    public static AdSettings.IntegrationErrorMode A00(C0896Xc c0896Xc) {
        AdSettings.IntegrationErrorMode integrationErrorMode = (AdSettings.IntegrationErrorMode) AdInternalSettings.sSettingsBundle.getSerializable(A01(0, 30, 95));
        if (integrationErrorMode == null) {
            integrationErrorMode = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
        }
        AdSettings.IntegrationErrorMode integrationErrorMode2 = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
        if (integrationErrorMode == integrationErrorMode2 && !A03(c0896Xc)) {
            return AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CALLBACK_MODE;
        }
        return integrationErrorMode;
    }

    public static boolean A03(C0896Xc c0896Xc) {
        return (c0896Xc.getApplicationInfo().flags & 2) != 0;
    }
}
