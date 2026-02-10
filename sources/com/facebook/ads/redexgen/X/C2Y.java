package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.2Y, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C2Y {
    public static byte[] A04;
    public static String[] A05 = {"XC94AwcgSvjgVkKSrw6USa9yjPBs64Er", "sEOY3yVdzVjZYc5fCydQIWNRtoI3Ep8p", "tsp8L53mE941fUp", "tfJ", "WI5YCVlpnY9sS2vUV4hGrlGwgmIaf2Io", "oZjWXXS8g7ghKD4scwMqufEnh", "pMetx8l337qhdnOFVjsjKuwa37", "eWa41C8ZyjQQf2L"};
    public boolean A00;
    public boolean A01;
    public final BroadcastReceiver A02;
    public final IntentFilter A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.JR_EQ16, 9, 8, 12, 9, Ev3Constants.Opcode.PORT_CNV_OUTPUT, 39, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.INFO, 127, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_TRUE};
    }

    static {
        A01();
    }

    public C2Y(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.A03 = intentFilter;
        this.A02 = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(A00(13, 9, 62));
        sb.append(this.A02);
        sb.append(A00(5, 8, 82));
        sb.append(this.A03);
        if (this.A01) {
            sb.append(A00(0, 5, 94));
        }
        String strA00 = A00(22, 1, 44);
        String[] strArr = A05;
        if (strArr[7].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        A05[5] = "FUdb7WkfGlB";
        sb.append(strA00);
        return sb.toString();
    }
}
