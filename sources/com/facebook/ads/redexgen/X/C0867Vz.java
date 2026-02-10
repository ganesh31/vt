package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Vz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0867Vz extends CR {
    public static byte[] A01;
    public static String[] A02 = {"sf1snlIsJ6W0T2FnClxHrZdECoWprGfm", "N", "", "r2HEyqcTBk5ynLpIwHNeKGT5pvsr0hUz", "VJBF4MChRorpvGWaO0TH3IkbIinT6ci", "gVX", "V2gxFGplaBAwDTpDKBzIrO8nmlXbG3Ru", "XRqJkaMKHgiwUJro7qWKl9bCL3sckU6K"};
    public static final int A03;
    public static final byte[] A04;
    public boolean A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{Ev3Constants.Opcode.XOR32, 21, 16, 22, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_FALSE, 1, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT16};
    }

    static {
        A02();
        A03 = C0508Hs.A08(A01(0, 4, 111));
        A04 = new byte[]{Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8};
    }

    private long A00(byte[] bArr) {
        int i;
        int frames;
        int i2 = bArr[0] & 255;
        int i3 = i2 & 3;
        if (i3 == 0) {
            i = 1;
        } else if (i3 != 1 && i3 != 2) {
            byte b = bArr[1];
            if (A02[5].length() != 3) {
                throw new RuntimeException();
            }
            A02[5] = "Fg3";
            i = b & Ev3Constants.Opcode.MOVEF_F;
        } else {
            i = 2;
        }
        int i4 = i2 >> 3;
        int i5 = i4 & 3;
        if (i4 >= 16) {
            frames = 2500 << i5;
        } else {
            int frames2 = A02[2].length();
            if (frames2 == 12) {
                throw new RuntimeException();
            }
            A02[2] = "pnsJXiCpejNcXc3iNsNdzofu9hZ";
            if (i4 >= 12) {
                int toc = i5 & 1;
                frames = 10000 << toc;
            } else if (i5 == 3) {
                frames = 60000;
            } else {
                frames = 10000 << i5;
            }
        }
        return i * frames;
    }

    private void A03(List<byte[]> initializationData, int i) {
        initializationData.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong((i * 1000000000) / 48000).array());
    }

    public static boolean A04(C0492Hc c0492Hc) {
        int iA04 = c0492Hc.A04();
        byte[] bArr = A04;
        if (iA04 < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c0492Hc.A0c(bArr2, 0, bArr.length);
        byte[] header = A04;
        return Arrays.equals(bArr2, header);
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final long A07(C0492Hc c0492Hc) {
        return A04(A00(c0492Hc.A00));
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final void A09(boolean z) {
        super.A09(z);
        if (z) {
            this.A00 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.CR
    public final boolean A0A(C0492Hc c0492Hc, long j, CQ cq) throws InterruptedException, IOException {
        if (!this.A00) {
            byte[] bArrCopyOf = Arrays.copyOf(c0492Hc.A00, c0492Hc.A07());
            int i = bArrCopyOf[9] & 255;
            int i2 = ((bArrCopyOf[11] & 255) << 8) | (bArrCopyOf[10] & 255);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(bArrCopyOf);
            A03(arrayList, i2);
            A03(arrayList, 3840);
            cq.A00 = Format.A07(null, A01(4, 10, 36), null, -1, -1, i, 48000, arrayList, null, 0, null);
            this.A00 = true;
            return true;
        }
        boolean z = c0492Hc.A08() == A03;
        c0492Hc.A0Y(0);
        return z;
    }
}
