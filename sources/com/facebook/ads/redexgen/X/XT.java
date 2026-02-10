package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class XT extends K1 {
    public static byte[] A05;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C7N A01;
    public final /* synthetic */ InterfaceC02647l A02;
    public final /* synthetic */ C02727t A03;
    public final /* synthetic */ String A04;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{Ev3Constants.Opcode.MAILBOX_TEST, -3, 30, 27, Ev3Constants.Opcode.RL32, 32, Ev3Constants.Opcode.MAILBOX_WRITE, 28, 43, 26, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MAILBOX_WRITE, 27, 30, 28, 26, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL8, 30, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.RL8, -2, 39, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, 43, Ev3Constants.Opcode.XOR8, 39, Ev3Constants.Opcode.AND32, 30, 39, Ev3Constants.Opcode.RL16, -3, 26, Ev3Constants.Opcode.RL16, 26, 9, 43, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.OR32, 29, 30, 43, Ev3Constants.Opcode.MAILBOX_WRITE, 39, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OR32, 39, 35, 30, 28, Ev3Constants.Opcode.RL16, 30, 29, Ev3Constants.Opcode.COM_WRITEDATA, -24, -19, -22, -97, -24, -14, -97, -19, -12, -21, -21, -96, 30, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL8, 43, 30, Ev3Constants.Opcode.XOR16, 28, Ev3Constants.Opcode.AND32, 43, 35, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE8_16, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_F, 43, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.CP_GTEQF, -18, -31, -19, -15, -31, -17, -16, Ev3Constants.Opcode.MAILBOX_TEST, -27, -32, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.RL32, 27, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.XOR16, 30, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_F, 32, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL32, 35, 29, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.OR32, 35};
    }

    public XT(C7N c7n, String str, int i, C02727t c02727t, InterfaceC02647l interfaceC02647l) {
        this.A01 = c7n;
        this.A04 = str;
        this.A00 = i;
        this.A03 = c02727t;
        this.A02 = interfaceC02647l;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b3 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:2:0x0000, B:5:0x000f, B:7:0x003e, B:8:0x0044, B:10:0x004c, B:11:0x0056, B:13:0x007f, B:14:0x0090, B:16:0x00a1, B:21:0x00cc, B:23:0x00d4, B:25:0x00da, B:26:0x00e6, B:28:0x00f2, B:40:0x015f, B:18:0x00b3, B:20:0x00bf, B:29:0x00f8, B:31:0x00fc, B:32:0x0104, B:34:0x0108, B:35:0x0122, B:36:0x012e, B:38:0x0136, B:39:0x0140), top: B:44:0x0000 }] */
    @Override // com.facebook.ads.redexgen.X.K1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A06() {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.XT.A06():void");
    }
}
