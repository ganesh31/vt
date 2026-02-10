package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Vh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0852Vh implements InterfaceC0385Cq {
    public static byte[] A0C;
    public static String[] A0D = {"wYbCHe4PqE0rUTWdo8mFq0UBpfkRDoC", "CuNoFwrXbx7Fup1Bnz4crpheboHEAq61", "i4a35YUA6bJnEiUQjLdSeulU0LA5VC2", "DQj4nZO33GsRRuNygGqDxWwIbU", "NTzjfKAdqL5R4ni", "Zn", "9Rh66LtnIoGSEkHARJ7O", "nCQ56kMXgmV4b9DPw80w9mtudgrGO1uA"};
    public int A00;
    public int A01;
    public int A02;
    public long A04;
    public C0504Ho A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC0373Cb A0A;
    public final C0491Hb A0B = new C0491Hb(new byte[10]);
    public int A03 = 0;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0D;
            if (strArr[6].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[6] = "tGST5WGrXasfnynKry2Y";
            strArr2[4] = "X7BCEDGkhqj2a0M";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 105);
            i4++;
        }
    }

    public static void A02() {
        A0C = new byte[]{Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.RL16, 32, Ev3Constants.Opcode.MAILBOX_TEST, 29, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.INIT_BYTES, 32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.COM_SET, -23, -9, Ev3Constants.Opcode.COM_REMOVE, -23, -27, -24, -23, -10, -14, 11, 2, 21, 13, 2, 0, 17, 2, 1, -67, 16, 17, -2, 15, 17, -67, 0, 12, 1, 2, -67, 13, 15, 2, 3, 6, 21, Ev3Constants.Opcode.COM_WRITEFILE, -67, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, -13, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_LTF, -13, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT16, -13, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE32_32, -13, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_F, -13, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_LT16, -2, 23, 14, Ev3Constants.Opcode.OR16, 25, 14, 12, 29, 14, 13, Ev3Constants.Opcode.READ16, 28, 29, 10, 27, 29, Ev3Constants.Opcode.READ16, 18, 23, 13, 18, 12, 10, 29, 24, 27, -29, Ev3Constants.Opcode.READ16, 14, Ev3Constants.Opcode.OR16, 25, 14, 12, 29, 14, 13, Ev3Constants.Opcode.READ16};
    }

    static {
        A02();
    }

    public C0852Vh(InterfaceC0373Cb interfaceC0373Cb) {
        this.A0A = interfaceC0373Cb;
    }

    private void A01() {
        this.A0B.A07(0);
        this.A04 = -9223372036854775807L;
        if (this.A08) {
            this.A0B.A08(4);
            this.A0B.A08(1);
            long pts = this.A0B.A04(15) << 15;
            long jA04 = (this.A0B.A04(3) << 30) | pts;
            this.A0B.A08(1);
            long pts2 = this.A0B.A04(15);
            long j = jA04 | pts2;
            this.A0B.A08(1);
            if (!this.A09 && this.A07) {
                this.A0B.A08(4);
                long pts3 = this.A0B.A04(3);
                this.A0B.A08(1);
                this.A0B.A08(1);
                this.A0B.A08(1);
                this.A05.A07((pts3 << 30) | (this.A0B.A04(15) << 15) | this.A0B.A04(15));
                this.A09 = true;
            }
            this.A04 = this.A05.A07(j);
        }
    }

    private void A03(int i) {
        this.A03 = i;
        this.A00 = 0;
    }

    private boolean A04() {
        this.A0B.A07(0);
        int iA04 = this.A0B.A04(24);
        if (iA04 != 1) {
            Log.w(A00(11, 9, 27), A00(20, 30, 52) + iA04);
            this.A02 = -1;
            return false;
        }
        this.A0B.A08(8);
        int iA042 = this.A0B.A04(16);
        this.A0B.A08(5);
        this.A06 = this.A0B.A0F();
        this.A0B.A08(2);
        this.A08 = this.A0B.A0F();
        this.A07 = this.A0B.A0F();
        this.A0B.A08(6);
        int startCodePrefix = this.A0B.A04(8);
        this.A01 = startCodePrefix;
        if (iA042 == 0) {
            this.A02 = -1;
        } else {
            int startCodePrefix2 = iA042 + 6;
            int packetLength = startCodePrefix2 - 9;
            int startCodePrefix3 = this.A01;
            this.A02 = packetLength - startCodePrefix3;
        }
        return true;
    }

    private boolean A05(C0492Hc c0492Hc, byte[] bArr, int i) {
        int iMin = Math.min(c0492Hc.A04(), i - this.A00);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c0492Hc.A0Z(iMin);
        } else {
            int bytesToRead = this.A00;
            c0492Hc.A0c(bArr, bytesToRead, iMin);
        }
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0385Cq
    public final void A4C(C0492Hc c0492Hc, boolean z) throws C9Y {
        if (z) {
            int i = this.A03;
            if (i != 0 && i != 1) {
                String strA00 = A00(11, 9, 27);
                if (i == 2) {
                    String[] strArr = A0D;
                    if (strArr[1].charAt(7) != strArr[7].charAt(7)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0D;
                    strArr2[1] = "JSMzt33XVYw0URvsfpTaW68w8McAQAga";
                    strArr2[7] = "8Usb8lvXttIgdfLbHt2n59rh1GP9ZAH0";
                    Log.w(strA00, A00(50, 50, 106));
                } else if (i == 3) {
                    if (this.A02 != -1) {
                        Log.w(strA00, A00(100, 37, 64) + this.A02 + A00(0, 11, 82));
                    }
                    this.A0A.ADM();
                }
            }
            A03(1);
        }
        while (true) {
            int iA04 = c0492Hc.A04();
            if (A0D[3].length() == 19) {
                throw new RuntimeException();
            }
            A0D[5] = "hj";
            if (iA04 > 0) {
                int i2 = this.A03;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            if (A05(c0492Hc, this.A0B.A00, Math.min(10, this.A01)) && A05(c0492Hc, null, this.A01)) {
                                A01();
                                this.A0A.ADN(this.A04, this.A06);
                                A03(3);
                            }
                        } else if (i2 == 3) {
                            int iA042 = c0492Hc.A04();
                            int i3 = this.A02;
                            int i4 = i3 != -1 ? iA042 - i3 : 0;
                            if (i4 > 0) {
                                iA042 -= i4;
                                c0492Hc.A0X(c0492Hc.A06() + iA042);
                            }
                            this.A0A.A4B(c0492Hc);
                            int i5 = this.A02;
                            if (i5 != -1) {
                                this.A02 = i5 - iA042;
                                String[] strArr3 = A0D;
                                if (strArr3[0].length() != strArr3[2].length()) {
                                    A0D[5] = "CC";
                                    if (this.A02 == 0) {
                                        this.A0A.ADM();
                                        A03(1);
                                    }
                                } else {
                                    String[] strArr4 = A0D;
                                    strArr4[1] = "LSiWMZuXq2ZkQJ8O9FVKXTUkrIS5d9oP";
                                    strArr4[7] = "piT6qZLXrsL5nFXzA5eMWRbmPpryfyVW";
                                    if (this.A02 == 0) {
                                        this.A0A.ADM();
                                        A03(1);
                                    }
                                }
                            }
                        }
                    } else if (A05(c0492Hc, this.A0B.A00, 9)) {
                        A03(A04() ? 2 : 0);
                    }
                } else {
                    c0492Hc.A0Z(c0492Hc.A04());
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0385Cq
    public final void A8X(C0504Ho c0504Ho, BX bx, C0384Cp c0384Cp) {
        this.A05 = c0504Ho;
        this.A0A.A4Y(bx, c0384Cp);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0385Cq
    public final void AEb() {
        this.A03 = 0;
        this.A00 = 0;
        this.A09 = false;
        this.A0A.AEb();
    }
}
