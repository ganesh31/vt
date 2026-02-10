package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class U8 implements QH {
    public static byte[] A01;
    public static String[] A02 = {"XEdsDf1ZbmPdObC9OTEW2z8", "P58GYLlTlw8ULSmid4", "Mge4MDnEmweXwYPX4YofvB", "Ml9Qgu3DLJEhAVMYvCD1k2vZQtwOfhBB", "E1ltw8QxIeAvk6pflmFLXm8YnaEq6i", "JKuYCHjaj2TXENBLxEiyXLq9QhlooG47", "FRLGU9mx00WiiljPewQioxO6UtPhxOrA", "0cr7cMD0TGsotYn7hqiGPP2awzQMRhBn"};
    public final /* synthetic */ C7N A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] - i3) - 117;
            String[] strArr = A02;
            if (strArr[3].charAt(0) == strArr[6].charAt(0)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[3] = "sKECfnlovjgTE3hUnC6hiyxfwSx6iZYU";
            strArr2[6] = "FWGh7KUlNSgjRKrBTTVWdRGVuB2lw617";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-12, 18, 31, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.COM_READDATA, 21, 26, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR16, 18, Ev3Constants.Opcode.AND16, 20, 25, Ev3Constants.Opcode.COM_READDATA, 20, 32, Ev3Constants.Opcode.AND32, 31, Ev3Constants.Opcode.AND16, 22, 35, Ev3Constants.Opcode.AND8, -33, 1, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, 30, Ev3Constants.Opcode.MOVE8_16, 32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MAILBOX_CLOSE, 32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_32, 43, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_8, -21, Ev3Constants.Opcode.MAILBOX_CLOSE, 15, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR32, -9, Ev3Constants.Opcode.MAILBOX_CLOSE};
    }

    static {
        A01();
    }

    public U8(C7N c7n) {
        this.A00 = c7n;
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAZ(QF qf) {
        if (this.A00.A04().A8f() && qf != null) {
            String str = A00(24, 31, 72) + qf.A5s();
        }
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAw(Exception exc) {
        if (this.A00.A04().A8f()) {
            Log.e(C0525Il.A00(), A00(0, 24, 60), exc);
        }
    }
}
