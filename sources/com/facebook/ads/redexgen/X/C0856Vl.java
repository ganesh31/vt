package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.Vl, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0856Vl implements InterfaceC0373Cb {
    public static byte[] A0E;
    public static String[] A0F = {"NvpEV7R7ZS5uNQ5TFb57EvhjwIZCTQku", "DdUDSiCrGQUoEviiVingxcQFfwNbDa", "hetlnsRY2wqGSQpiRITV", "h6jp2Z", "H3YUjFwBN5I", "HDGGogJPAHFPfOUxVzLcmHcfpTDLo", "fvYnB4Gz7ZvwaQ8Y4EtF6ZMgsdzNJKEV", "DcduA0DmY9P8nwkm6XpLf73k0ckt"};
    public long A00;
    public long A01;
    public InterfaceC0360Bh A02;
    public Cg A03;
    public String A04;
    public boolean A05;
    public final C0380Ck A0B;
    public final boolean[] A0D = new boolean[3];
    public final C0377Ch A0A = new C0377Ch(32, 128);
    public final C0377Ch A08 = new C0377Ch(33, 128);
    public final C0377Ch A06 = new C0377Ch(34, 128);
    public final C0377Ch A07 = new C0377Ch(39, 128);
    public final C0377Ch A09 = new C0377Ch(40, 128);
    public final C0492Hc A0C = new C0492Hc();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        String[] strArr = A0F;
        if (strArr[4].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        A0F[3] = "YNSDJ1";
        A0E = new byte[]{Ev3Constants.Opcode.JR_GTEQ16, 3, 7, 4, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQF, 11, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT8, 11, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_EQ32, 17, 11, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQF, 23, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQF};
    }

    static {
        A02();
    }

    public C0856Vl(C0380Ck c0380Ck) {
        this.A0B = c0380Ck;
    }

    public static Format A00(String str, C0377Ch c0377Ch, C0377Ch c0377Ch2, C0377Ch c0377Ch3) {
        byte[] bArr = new byte[c0377Ch.A00 + c0377Ch2.A00 + c0377Ch3.A00];
        System.arraycopy(c0377Ch.A01, 0, bArr, 0, c0377Ch.A00);
        System.arraycopy(c0377Ch2.A01, 0, bArr, c0377Ch.A00, c0377Ch2.A00);
        System.arraycopy(c0377Ch3.A01, 0, bArr, c0377Ch.A00 + c0377Ch2.A00, c0377Ch3.A00);
        C0493Hd c0493Hd = new C0493Hd(c0377Ch2.A01, 0, c0377Ch2.A00);
        c0493Hd.A07(44);
        int i = c0493Hd.A05(3);
        c0493Hd.A06();
        c0493Hd.A07(88);
        c0493Hd.A07(8);
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (c0493Hd.A0A()) {
                i2 += 89;
            }
            if (c0493Hd.A0A()) {
                i2 += 8;
            }
        }
        c0493Hd.A07(i2);
        if (i > 0) {
            c0493Hd.A07((8 - i) * 2);
        }
        c0493Hd.A04();
        int chromaFormatIdc = c0493Hd.A04();
        if (chromaFormatIdc == 3) {
            c0493Hd.A06();
        }
        int picHeightInLumaSamples = c0493Hd.A04();
        int confWinLeftOffset = c0493Hd.A04();
        if (A0F[1].length() == 12) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[4] = "a8PzOvYW3xW";
        strArr[2] = "i4yWj6LgSPQERWLdQfta";
        if (c0493Hd.A0A()) {
            int toSkip = c0493Hd.A04();
            int iA04 = c0493Hd.A04();
            int subHeightC = c0493Hd.A04();
            int iA042 = c0493Hd.A04();
            picHeightInLumaSamples -= (toSkip + iA04) * ((chromaFormatIdc == 1 || chromaFormatIdc == 2) ? 2 : 1);
            confWinLeftOffset -= (subHeightC + iA042) * (chromaFormatIdc == 1 ? 2 : 1);
        }
        c0493Hd.A04();
        c0493Hd.A04();
        int iA043 = c0493Hd.A04();
        for (int i4 = c0493Hd.A0A() ? 0 : i; i4 <= i; i4++) {
            c0493Hd.A04();
            c0493Hd.A04();
            c0493Hd.A04();
        }
        c0493Hd.A04();
        c0493Hd.A04();
        c0493Hd.A04();
        c0493Hd.A04();
        c0493Hd.A04();
        c0493Hd.A04();
        if (c0493Hd.A0A() && c0493Hd.A0A()) {
            A05(c0493Hd);
        }
        c0493Hd.A07(2);
        if (c0493Hd.A0A()) {
            c0493Hd.A07(8);
            c0493Hd.A04();
            c0493Hd.A04();
            c0493Hd.A06();
        }
        A06(c0493Hd);
        if (c0493Hd.A0A()) {
            for (int i5 = 0; i5 < c0493Hd.A04(); i5++) {
                c0493Hd.A07(iA043 + 4 + 1);
            }
        }
        c0493Hd.A07(2);
        float f = 1.0f;
        if (c0493Hd.A0A() && c0493Hd.A0A()) {
            int log2MaxPicOrderCntLsbMinus4 = c0493Hd.A05(8);
            if (log2MaxPicOrderCntLsbMinus4 == 255) {
                int iA05 = c0493Hd.A05(16);
                int iA052 = c0493Hd.A05(16);
                if (iA05 != 0 && iA052 != 0) {
                    f = iA05 / iA052;
                }
            } else {
                float[] fArr = HY.A04;
                String[] strArr2 = A0F;
                if (strArr2[4].length() == strArr2[2].length()) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0F;
                strArr3[4] = "Mq8kmMTSiz0";
                strArr3[2] = "TBAE07oWZ5Khy7farxDr";
                if (log2MaxPicOrderCntLsbMinus4 < fArr.length) {
                    f = HY.A04[log2MaxPicOrderCntLsbMinus4];
                } else {
                    Log.w(A01(0, 10, 24), A01(10, 35, 2) + log2MaxPicOrderCntLsbMinus4);
                }
            }
        }
        List listSingletonList = Collections.singletonList(bArr);
        if (A0F[3].length() != 6) {
            String[] strArr4 = A0F;
            strArr4[7] = "REKIidOCsv4ptzsgivtfnGOww6JG";
            strArr4[5] = "T94vPaWVm7jdMSWQElc8luWGTOlSo";
            return Format.A03(str, A01(45, 10, 17), null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, listSingletonList, -1, f, null);
        }
        String[] strArr5 = A0F;
        strArr5[7] = "W2GdBlThEFkhmpYhDIzNH9YY1BaI";
        strArr5[5] = "0yDCfDeoWht2juYgXJKTHBbNY9ana";
        return Format.A03(str, A01(45, 10, 17), null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, listSingletonList, -1, f, null);
    }

    private void A03(long j, int i, int i2, long j2) {
        if (this.A05) {
            this.A03.A02(j, i);
        } else {
            this.A0A.A04(i2);
            this.A08.A04(i2);
            this.A06.A04(i2);
            if (this.A0A.A03() && this.A08.A03() && this.A06.A03()) {
                this.A02.A5X(A00(this.A04, this.A0A, this.A08, this.A06));
                this.A05 = true;
            }
        }
        if (this.A07.A04(i2)) {
            C0377Ch c0377Ch = this.A07;
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            A0F[3] = "Yba7mj";
            this.A0C.A0b(this.A07.A01, HY.A02(c0377Ch.A01, this.A07.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j2, this.A0C);
        }
        if (this.A09.A04(i2)) {
            this.A0C.A0b(this.A09.A01, HY.A02(this.A09.A01, this.A09.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j2, this.A0C);
        }
    }

    private void A04(long j, int i, int i2, long j2) {
        if (this.A05) {
            this.A03.A03(j, i, i2, j2);
        } else {
            this.A0A.A01(i2);
            this.A08.A01(i2);
            this.A06.A01(i2);
        }
        this.A07.A01(i2);
        this.A09.A01(i2);
    }

    public static void A05(C0493Hd c0493Hd) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                if (!c0493Hd.A0A()) {
                    c0493Hd.A04();
                } else {
                    int sizeId = i << 1;
                    int iMin = Math.min(64, 1 << (sizeId + 4));
                    if (i > 1) {
                        c0493Hd.A03();
                    }
                    for (int sizeId2 = 0; sizeId2 < iMin; sizeId2++) {
                        c0493Hd.A03();
                    }
                }
                int sizeId3 = 3;
                if (i != 3) {
                    sizeId3 = 1;
                }
                i2 += sizeId3;
            }
        }
    }

    public static void A06(C0493Hd c0493Hd) {
        int iA04 = c0493Hd.A04();
        boolean zA0A = false;
        int numNegativePics = 0;
        for (int stRpsIdx = 0; stRpsIdx < iA04; stRpsIdx++) {
            if (stRpsIdx != 0) {
                zA0A = c0493Hd.A0A();
            }
            if (zA0A) {
                c0493Hd.A06();
                c0493Hd.A04();
                for (int i = 0; i <= numNegativePics; i++) {
                    if (c0493Hd.A0A()) {
                        c0493Hd.A06();
                    }
                }
            } else {
                int previousNumDeltaPocs = c0493Hd.A04();
                int iA042 = c0493Hd.A04();
                numNegativePics = previousNumDeltaPocs + iA042;
                for (int numShortTermRefPicSets = 0; numShortTermRefPicSets < previousNumDeltaPocs; numShortTermRefPicSets++) {
                    c0493Hd.A04();
                    c0493Hd.A06();
                }
                for (int numShortTermRefPicSets2 = 0; numShortTermRefPicSets2 < iA042; numShortTermRefPicSets2++) {
                    c0493Hd.A04();
                    c0493Hd.A06();
                }
            }
        }
    }

    private void A07(byte[] bArr, int i, int i2) {
        if (this.A05) {
            this.A03.A04(bArr, i, i2);
        } else {
            this.A0A.A02(bArr, i, i2);
            this.A08.A02(bArr, i, i2);
            this.A06.A02(bArr, i, i2);
        }
        this.A07.A02(bArr, i, i2);
        this.A09.A02(bArr, i, i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4B(C0492Hc c0492Hc) {
        while (true) {
            int iA04 = c0492Hc.A04();
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[0] = "AvzYB124iDQiX3hdxqfkLksaQ25q0Ga1";
            strArr[6] = "Nv2bR4D3VQ28suo5ivBlL2099SuCEJEb";
            if (iA04 > 0) {
                int iA06 = c0492Hc.A06();
                int iA07 = c0492Hc.A07();
                byte[] bArr = c0492Hc.A00;
                long j = this.A01;
                int offset = c0492Hc.A04();
                this.A01 = j + offset;
                InterfaceC0360Bh interfaceC0360Bh = this.A02;
                int offset2 = c0492Hc.A04();
                interfaceC0360Bh.AEX(c0492Hc, offset2);
                while (iA06 < iA07) {
                    int iA042 = HY.A04(bArr, iA06, iA07, this.A0D);
                    if (iA042 == iA07) {
                        A07(bArr, iA06, iA07);
                        return;
                    }
                    int bytesWrittenPastPosition = HY.A00(bArr, iA042);
                    int i = iA042 - iA06;
                    if (i > 0) {
                        A07(bArr, iA06, iA042);
                    }
                    int i2 = iA07 - iA042;
                    long j2 = this.A01 - i2;
                    int offset3 = i < 0 ? -i : 0;
                    A03(j2, i2, offset3, this.A00);
                    long absolutePosition = this.A00;
                    A04(j2, i2, bytesWrittenPastPosition, absolutePosition);
                    iA06 = iA042 + 3;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4Y(BX bx, C0384Cp c0384Cp) {
        c0384Cp.A05();
        this.A04 = c0384Cp.A04();
        this.A02 = bx.AFc(c0384Cp.A03(), 2);
        this.A03 = new Cg(this.A02);
        this.A0B.A03(bx, c0384Cp);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADM() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADN(long j, boolean z) {
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void AEb() {
        HY.A0B(this.A0D);
        this.A0A.A00();
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A09.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
