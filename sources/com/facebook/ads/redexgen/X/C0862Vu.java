package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;

/* renamed from: com.facebook.ads.redexgen.X.Vu, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0862Vu implements InterfaceC0373Cb {
    public static String[] A0C = {"jvuSXyRxFwWN5M53JxqXTqjBlHPmO5yS", "Nx6fwt5mIYqSRgPxQoB61NXpIqViXreb", "NbRu72XFqCPxMxVeHFzrnyrjREaihhdr", "Z3KBXmMomO9rJfjLZz1JQz2Kw0Fx28Ab", "zLbRIBf4nYWkQfyOEtwQDAQMGMEl8", "zvpubyWaUoinARhzufpjCqD1DbWF7ekR", "kxIGpaDKqbCPDUN5La7nQCmFVSx", "CqFgkkKKOYx1Bj1EdbgCjsaN4ksOOdQn"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Format A05;
    public InterfaceC0360Bh A06;
    public String A07;
    public boolean A08;
    public final C0491Hb A09;
    public final C0492Hc A0A;
    public final String A0B;

    public C0862Vu() {
        this(null);
    }

    public C0862Vu(String str) {
        this.A09 = new C0491Hb(new byte[128]);
        this.A0A = new C0492Hc(this.A09.A00);
        this.A02 = 0;
        this.A0B = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A00() {
        /*
            r13 = this;
            com.facebook.ads.redexgen.X.Hb r1 = r13.A09
            r0 = 0
            r1.A07(r0)
            com.facebook.ads.redexgen.X.Hb r0 = r13.A09
            com.facebook.ads.redexgen.X.A2 r1 = com.facebook.ads.redexgen.X.A3.A09(r0)
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r13.A05
            if (r0 == 0) goto L47
            int r2 = r1.A00
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r13.A05
            int r0 = r0.A05
            if (r2 != r0) goto L47
            int r5 = r1.A03
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r13.A05
            int r4 = r0.A0C
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C0862Vu.A0C
            r0 = 6
            r0 = r2[r0]
            int r2 = r0.length()
            r0 = 27
            if (r2 == r0) goto L31
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L31:
            java.lang.String[] r3 = com.facebook.ads.redexgen.X.C0862Vu.A0C
            java.lang.String r2 = "rmTuGOWOeoxLIH1QLptnusvxizN1V0jV"
            r0 = 2
            r3[r0] = r2
            java.lang.String r2 = "2RMufqWRuZFq3WutxyrHt00cbPeHqbYj"
            r0 = 5
            r3[r0] = r2
            if (r5 != r4) goto L47
            java.lang.String r2 = r1.A05
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r13.A05
            java.lang.String r0 = r0.A0O
            if (r2 == r0) goto L64
        L47:
            java.lang.String r2 = r13.A07
            java.lang.String r3 = r1.A05
            r4 = 0
            r5 = -1
            r6 = -1
            int r7 = r1.A00
            int r8 = r1.A03
            r9 = 0
            r10 = 0
            r11 = 0
            java.lang.String r12 = r13.A0B
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = com.facebook.ads.internal.exoplayer2.thirdparty.Format.A07(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.A05 = r0
            com.facebook.ads.redexgen.X.Bh r2 = r13.A06
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r13.A05
            r2.A5X(r0)
        L64:
            int r0 = r1.A01
            r13.A01 = r0
            r4 = 1000000(0xf4240, double:4.940656E-318)
            int r0 = r1.A02
            long r2 = (long) r0
            long r2 = r2 * r4
            com.facebook.ads.internal.exoplayer2.thirdparty.Format r0 = r13.A05
            int r0 = r0.A0C
            long r0 = (long) r0
            long r2 = r2 / r0
            r13.A03 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C0862Vu.A00():void");
    }

    private boolean A01(C0492Hc c0492Hc) {
        while (true) {
            if (c0492Hc.A04() <= 0) {
                return false;
            }
            if (!this.A08) {
                this.A08 = c0492Hc.A0E() == 11;
            } else {
                int iA0E = c0492Hc.A0E();
                if (iA0E == 119) {
                    this.A08 = false;
                    return true;
                }
                this.A08 = iA0E == 11;
            }
        }
    }

    private boolean A02(C0492Hc c0492Hc, byte[] bArr, int i) {
        int iMin = Math.min(c0492Hc.A04(), i - this.A00);
        int bytesToRead = this.A00;
        c0492Hc.A0c(bArr, bytesToRead, iMin);
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4B(C0492Hc c0492Hc) {
        while (true) {
            int iA04 = c0492Hc.A04();
            if (A0C[3].charAt(28) != '2') {
                throw new RuntimeException();
            }
            A0C[6] = "j4ZJ9Sb1FxDogpbJuhr4W7MrwTg";
            if (iA04 > 0) {
                int i = this.A02;
                if (i == 0) {
                    boolean zA01 = A01(c0492Hc);
                    String[] strArr = A0C;
                    if (strArr[0].charAt(28) != strArr[7].charAt(28)) {
                        throw new RuntimeException();
                    }
                    A0C[1] = "NiiW4aHzTbHYGvCl9hvl0BCQG8aT05lW";
                    if (zA01) {
                        this.A02 = 1;
                        this.A0A.A00[0] = 11;
                        this.A0A.A00[1] = Ev3Constants.Opcode.JR_LTEQF;
                        this.A00 = 2;
                    }
                } else if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(c0492Hc.A04(), this.A01 - this.A00);
                        this.A06.AEX(c0492Hc, iMin);
                        int bytesToRead = this.A00;
                        this.A00 = bytesToRead + iMin;
                        int bytesToRead2 = this.A00;
                        int i2 = this.A01;
                        if (bytesToRead2 == i2) {
                            this.A06.AEY(this.A04, 1, i2, 0, null);
                            this.A04 += this.A03;
                            this.A02 = 0;
                        }
                    }
                } else if (A02(c0492Hc, this.A0A.A00, 128)) {
                    A00();
                    this.A0A.A0Y(0);
                    InterfaceC0360Bh interfaceC0360Bh = this.A06;
                    C0492Hc c0492Hc2 = this.A0A;
                    String[] strArr2 = A0C;
                    if (strArr2[0].charAt(28) != strArr2[7].charAt(28)) {
                        interfaceC0360Bh.AEX(c0492Hc2, 128);
                        this.A02 = 2;
                    } else {
                        A0C[4] = "thGmrgzi8Rkjtt3yqKW2WPJBde0Fj";
                        interfaceC0360Bh.AEX(c0492Hc2, 128);
                        this.A02 = 2;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4Y(BX bx, C0384Cp c0384Cp) {
        c0384Cp.A05();
        this.A07 = c0384Cp.A04();
        this.A06 = bx.AFc(c0384Cp.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADM() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADN(long j, boolean z) {
        this.A04 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void AEb() {
        this.A02 = 0;
        this.A00 = 0;
        this.A08 = false;
    }
}
