package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class Vm implements InterfaceC0373Cb {
    public static byte[] A0E;
    public static String[] A0F = {"FmtBUqGmzQvxm47AtoGl5GE", "5iXLyJPyDLcaPMUjk1v5bxBpoPhfo", "hif1Xiw3z0OLVixA8K1yUZiszA96", "VzETX2BwbL5Y", "rXQDE7FzOjIY2cTlxG1EbFIaNFkq3NBz", "hyxBaGmEw9nsGl9VO3HFyZpkQthqrgGl", "hfnp76HvDzKR", "cXQxcUyRSwddwq1B1B5vUbLw26Cn"};
    public long A00;
    public long A01;
    public InterfaceC0360Bh A02;
    public C0376Cf A03;
    public String A04;
    public boolean A05;
    public final C0380Ck A09;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean[] A0D = new boolean[3];
    public final C0377Ch A08 = new C0377Ch(7, 128);
    public final C0377Ch A06 = new C0377Ch(8, 128);
    public final C0377Ch A07 = new C0377Ch(6, 128);
    public final C0492Hc A0A = new C0492Hc();

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 73);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0E = new byte[]{Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_APPEND, -65, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.BP2, -68, Ev3Constants.Opcode.COM_READDATA, -66};
    }

    static {
        A01();
    }

    public Vm(C0380Ck c0380Ck, boolean z, boolean z2) {
        this.A09 = c0380Ck;
        this.A0B = z;
        this.A0C = z2;
    }

    private void A02(long j, int i, int i2, long j2) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A04(i2);
            this.A06.A04(i2);
            if (!this.A05) {
                if (this.A08.A03() && this.A06.A03()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.A08.A01, this.A08.A00));
                    arrayList.add(Arrays.copyOf(this.A06.A01, this.A06.A00));
                    HX hxA06 = HY.A06(this.A08.A01, 3, this.A08.A00);
                    HW ppsData = HY.A05(this.A06.A01, 3, this.A06.A00);
                    this.A02.A5X(Format.A03(this.A04, A00(0, 9, 18), null, -1, -1, hxA06.A06, hxA06.A02, -1.0f, arrayList, -1, hxA06.A00, null));
                    this.A05 = true;
                    this.A03.A05(hxA06);
                    this.A03.A04(ppsData);
                    this.A08.A00();
                    this.A06.A00();
                }
            } else if (this.A08.A03()) {
                this.A03.A05(HY.A06(this.A08.A01, 3, this.A08.A00));
                this.A08.A00();
            } else if (this.A06.A03()) {
                this.A03.A04(HY.A05(this.A06.A01, 3, this.A06.A00));
                this.A06.A00();
            }
        }
        if (this.A07.A04(i2)) {
            C0377Ch c0377Ch = this.A07;
            String[] strArr = A0F;
            if (strArr[4].charAt(26) == strArr[5].charAt(26)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[4] = "MYiVFEqyRoVR8PpaQvBVtWO0d80axIUe";
            strArr2[5] = "WESehlM6UD3i8IXgr5ZdByrcv93bSxFf";
            int unescapedLength = HY.A02(c0377Ch.A01, this.A07.A00);
            this.A0A.A0b(this.A07.A01, unescapedLength);
            this.A0A.A0Y(4);
            this.A09.A02(j2, this.A0A);
        }
        this.A03.A02(j, i);
    }

    private void A03(long j, int i, long j2) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A01(i);
            this.A06.A01(i);
        }
        this.A07.A01(i);
        this.A03.A03(j, i, j2);
    }

    private void A04(byte[] bArr, int i, int i2) {
        if (!this.A05 || this.A03.A07()) {
            this.A08.A02(bArr, i, i2);
            this.A06.A02(bArr, i, i2);
        }
        this.A07.A02(bArr, i, i2);
        this.A03.A06(bArr, i, i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4B(C0492Hc c0492Hc) {
        int offset;
        int iA06 = c0492Hc.A06();
        int iA07 = c0492Hc.A07();
        byte[] bArr = c0492Hc.A00;
        long j = this.A01;
        int offset2 = c0492Hc.A04();
        this.A01 = j + offset2;
        InterfaceC0360Bh interfaceC0360Bh = this.A02;
        int offset3 = c0492Hc.A04();
        interfaceC0360Bh.AEX(c0492Hc, offset3);
        while (true) {
            int iA04 = HY.A04(bArr, iA06, iA07, this.A0D);
            if (iA04 == iA07) {
                A04(bArr, iA06, iA07);
                return;
            }
            int lengthToNalUnit = HY.A01(bArr, iA04);
            int i = iA04 - iA06;
            String[] strArr = A0F;
            if (strArr[3].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[3] = "lQl99M6qnQlq";
            strArr2[6] = "jJKIbaSVKHql";
            if (i > 0) {
                A04(bArr, iA06, iA04);
            }
            int i2 = iA07 - iA04;
            long j2 = this.A01 - i2;
            if (i < 0) {
                offset = -i;
                String[] strArr3 = A0F;
                if (strArr3[7].length() != strArr3[2].length()) {
                    String[] strArr4 = A0F;
                    strArr4[7] = "CFaupTF247UissJwn80OFqAOj9Vx";
                    strArr4[2] = "5OzpI30ijAeJlsq8Y1OyIdlDADpj";
                } else {
                    String[] strArr5 = A0F;
                    strArr5[1] = "eqTKDwhJaRXE4qM7uaf5ert1lQX8N";
                    strArr5[0] = "XXULpdZ36j09HmRAAM7fCX7";
                }
            } else {
                offset = 0;
            }
            A02(j2, i2, offset, this.A00);
            A03(j2, lengthToNalUnit, this.A00);
            iA06 = iA04 + 3;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4Y(BX bx, C0384Cp c0384Cp) {
        c0384Cp.A05();
        this.A04 = c0384Cp.A04();
        this.A02 = bx.AFc(c0384Cp.A03(), 2);
        this.A03 = new C0376Cf(this.A02, this.A0B, this.A0C);
        this.A09.A03(bx, c0384Cp);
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
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
