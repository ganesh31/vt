package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02767x {
    public static byte[] A00;
    public static String[] A01 = {"a6IxlCkVmcf1QOD6ZYjDV7INHBfwC5pE", "pjHGmgbtiOqji60ouNqSwKm8iDwdL2il", "jT1wBn6CKnjHaXeX1", "64rNhN6ZFhDWGxpIQ", "ze8vByysvbBiliYVuotBM6Di85tpEUzv", "oRRmyqjSmqskFAvbDRZ10d57ZrKFDjEI", "44vbl6FfanMIMy7ytQNCDD1eXfOrnFTF", "rkbwsxy0OcV7GrP7ELmdkRDeQR2uGuGh"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = bArrCopyOfRange[i4] - i3;
            if (A01[1].charAt(1) == 'a') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "1M2Y98BwTvEPUGLlCwxj254fliWahs1n";
            strArr[0] = "azYACSqPfJkxfvivKERNz1YXvsYHtm8K";
            bArrCopyOfRange[i4] = (byte) (i5 - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ev3Constants.Opcode.COM_READDATA, -12, -20, -20, -18, -13, -20, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.COM_GET, -22, -7, -4, -12, -9, -16, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.READ32, -5, -22, -13, -7, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_REMOVE, 28, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR16, -9, 3, 3, -1, -18, 2, 3, -16, 3, 4, 2, -18, -14, -2, -13, -12, 22, 13, 28, 31, 23, 26, 19, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READF, -29, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_GET, -28, Ev3Constants.Opcode.WRITEF, 15, 16, -3, 14, 16, -5, 16, 5, 9, 1, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_APPEND, -57, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.READ8};
    }

    static {
        A02();
    }

    public static JSONObject A01(C7N c7n, long j, long j2, long j3, long j4, int i, @Nullable Exception exc) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put(A00(69, 10, 88), j);
                try {
                    jSONObject.put(A00(21, 8, 36), j2 / 1000.0d);
                    try {
                        jSONObject.put(A00(57, 12, 38), j3);
                        try {
                            jSONObject.put(A00(79, 11, 31), j4);
                            try {
                                jSONObject.put(A00(34, 16, 75), i);
                                if (exc != null) {
                                    jSONObject.put(A00(29, 5, 115), exc.getMessage());
                                }
                            } catch (JSONException e) {
                                e = e;
                                c7n.A07().A3S(e);
                                return jSONObject;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                        }
                    } catch (JSONException e3) {
                        e = e3;
                    }
                } catch (JSONException e4) {
                    e = e4;
                }
            } catch (JSONException e5) {
                e = e5;
            }
        } catch (JSONException e6) {
            e = e6;
        }
        return jSONObject;
    }

    public static void A03(C7N c7n, long j, long j2, long j3, long j4, int i, @Nullable Exception exc) {
        C02727t c02727t = new C02727t(A00(0, 21, 65));
        c02727t.A03(1);
        c02727t.A05(A01(c7n, j, j2, j3, j4, i, exc));
        c7n.A07().A9c(A00(50, 7, 100), C02717s.A1z, c02727t);
    }
}
