package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: assets/audience_network.dex */
public final class WR extends AbstractC0361Bj {
    public static byte[] A03;
    public static String[] A04 = {"NGxGYCc4p5LcUzQMJWyw5DiDSRjOQe9F", "UCFVtk8FFiQwlTHXhlKlMorjx3xQRwUs", "gTYsvz0mqVjOzoMK", "3KonftsBU2Jf7i08alR6FL8DBvSTG56H", "D2cphfoCJeCyY12qt8LourkPjJ4neP20", "nKjfLlw2BnKut4cvipNa", "Z1RdCfwuszFRU44UcECPMtJ2BxVCI0wR", ""};
    public static final int[] A05;
    public int A00;
    public boolean A01;
    public boolean A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[6].charAt(5) != 'f') {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[0] = "nNsRewLEUEMjLhcIGLcqJY6DWywwxHcp";
            strArr[3] = "fafmuFk897DEXRggqTinAcDDyPNFBZka";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 126);
            i4++;
        }
    }

    public static void A01() {
        A03 = new byte[]{39, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_LTEQ16, 6, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_GTEQ32, 6, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, 6, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, 32, 6, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, -2, Ev3Constants.Opcode.MOVE16_32, 6, 0, 0, -4, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.CP_LT32, -33, -13, -30, -25, -19, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -27, -75, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -21, -22, -33, -11, -24, -4, -21, -16, -10, -74, -12, -9, -69, -24, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -13, -24, -5, -12, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, -9, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.INIT_BYTES};
    }

    static {
        A01();
        A05 = new int[]{5512, 11025, 22050, 44100};
    }

    public WR(InterfaceC0360Bh interfaceC0360Bh) {
        super(interfaceC0360Bh);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0361Bj
    public final void A0B(C0492Hc c0492Hc, long j) throws C9Y {
        if (this.A00 == 2) {
            int iA04 = c0492Hc.A04();
            super.A00.AEX(c0492Hc, iA04);
            super.A00.AEY(j, 1, iA04, 0, null);
            return;
        }
        int iA0E = c0492Hc.A0E();
        int packetType = A04[2].length();
        if (packetType != 16) {
            throw new RuntimeException();
        }
        A04[7] = "";
        if (iA0E == 0 && !this.A01) {
            byte[] audioSpecificConfig = new byte[c0492Hc.A04()];
            c0492Hc.A0c(audioSpecificConfig, 0, audioSpecificConfig.length);
            Pair<Integer, Integer> pairA03 = HH.A03(audioSpecificConfig);
            super.A00.A5X(Format.A07(null, A00(58, 15, 9), null, -1, -1, ((Integer) pairA03.second).intValue(), ((Integer) pairA03.first).intValue(), Collections.singletonList(audioSpecificConfig), null, 0, null));
            this.A01 = true;
            return;
        }
        int packetType2 = this.A00;
        if (packetType2 == 10 && iA0E != 1) {
            return;
        }
        int iA042 = c0492Hc.A04();
        super.A00.AEX(c0492Hc, iA042);
        super.A00.AEY(j, 1, iA042, 0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    @Override // com.facebook.ads.redexgen.X.AbstractC0361Bj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A0C(com.facebook.ads.redexgen.X.C0492Hc r18) throws com.facebook.ads.redexgen.X.WN {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WR.A0C(com.facebook.ads.redexgen.X.Hc):boolean");
    }
}
