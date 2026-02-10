package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public class ZX extends K1 {
    public static byte[] A05;
    public static String[] A06 = {"Gpv8eHHTEOtePQmo1OD6muRo415gTvmp", "m8VLVbL9uinkegCEMoYL3DBV4Qd", "9DesmfPYImwpHbFMCkN8D4N2A0eEtTnA", "p6qK7niiHhY9MGJ6cPP69YBKuDETC8Y4", "5iURk91XNbuPvrJWt8OL2zSUhjl2Moa0", "44pBDqZwGccZEwpE1ClPCXXxeIB", "3LUdHIp1lrC6CN8jsqyi77AXm4NZ0z", "iLxtTrJV"};
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0976a7 A01;
    public final /* synthetic */ C01261q A02;
    public final /* synthetic */ C0433Er A03;
    public final /* synthetic */ AnonymousClass88 A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A06;
            if (strArr[1].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            A06[2] = "zvIoaGxek6NRisBEUIKkM8UdU9N5bmYn";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 50);
            i4++;
        }
    }

    public static void A02() {
        A05 = new byte[]{Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_16, 19, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE16_F, 32, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_16, 39, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF};
        if (A06[4].charAt(21) == 'x') {
            throw new RuntimeException();
        }
        A06[2] = "OuAVUMSSWbttlxL4z5HkeS5T535dgvDy";
    }

    static {
        A02();
    }

    public ZX(C0433Er c0433Er, C01261q c01261q, C0976a7 c0976a7, long j, AnonymousClass88 anonymousClass88) {
        this.A03 = c0433Er;
        this.A02 = c01261q;
        this.A01 = c0976a7;
        this.A00 = j;
        this.A04 = anonymousClass88;
    }

    @Override // com.facebook.ads.redexgen.X.K1
    public final void A06() {
        this.A03.A0P(this.A02);
        this.A03.A0M(this.A01);
        Map mapA01 = this.A03.A01(this.A00);
        mapA01.put(A00(18, 5, 13), A00(0, 2, 62));
        mapA01.put(A00(23, 3, 123), A00(26, 7, 49));
        this.A03.A05(this.A04.A03(C8C.A05), mapA01);
        this.A03.AAv(new JA(AdErrorType.NETWORK_ERROR, A00(2, 16, 96)));
    }
}
