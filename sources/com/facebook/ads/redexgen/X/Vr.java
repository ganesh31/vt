package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: assets/audience_network.dex */
public final class Vr implements InterfaceC0373Cb {
    public static byte[] A0H;
    public static String[] A0I = {"aRSbhnMLIcOzj", "ArMoJofeV0W2c5eK3C8YvO0k1qJSW4Bu", "08qFCQPWLGI3uv5FT5gA6GEjfGrW3Yqx", "08xirDFjjs8oqtTIfBkr", "oUVAEbDN9zve", "EoNb", "rtTHy9LVM9SlY", "UaKoPz55Hu2hTR949azFeJYsN1lXPKTw"};
    public static final byte[] A0J;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public InterfaceC0360Bh A07;
    public InterfaceC0360Bh A08;
    public InterfaceC0360Bh A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public final C0491Hb A0D;
    public final C0492Hc A0E;
    public final String A0F;
    public final boolean A0G;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0H, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0H = new byte[]{-31, Ev3Constants.Opcode.COM_TEST, 23, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.COM_TEST, 22, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, 30, 35, 28, Ev3Constants.Opcode.COM_TEST, -10, -10, -8, Ev3Constants.Opcode.COM_TEST, 1, -8, -29, -8, 27, 43, Ev3Constants.Opcode.XOR32, 9, 28, 24, 27, 28, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MAILBOX_WRITE, -6, 9, -6, -8, 9, -6, -7, -75, -10, 10, -7, -2, 4, -75, 4, -9, -1, -6, -8, 9, -75, 9, 14, 5, -6, Ev3Constants.Opcode.WRITEF, -75, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.INIT_BYTES, -16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND16, -12, 0, 20, 3, 8, 14, Ev3Constants.Opcode.WRITE32, 12, 15, Ev3Constants.Opcode.COM_GET, 0, Ev3Constants.Opcode.WRITE8, 11, 0, 19, 12};
    }

    static {
        A06();
        A0J = new byte[]{Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE8_F};
    }

    public Vr(boolean z) {
        this(z, null);
    }

    public Vr(boolean z, String str) {
        this.A0D = new C0491Hb(new byte[7]);
        this.A0E = new C0492Hc(Arrays.copyOf(A0J, 10));
        A03();
        this.A0G = z;
        this.A0F = str;
    }

    private void A01() throws C9Y {
        this.A0D.A07(0);
        if (!this.A0C) {
            int iA04 = this.A0D.A04(2) + 1;
            if (iA04 != 2) {
                Log.w(A00(22, 10, 59), A00(32, 28, 25) + iA04 + A00(0, 22, 57));
                iA04 = 2;
            }
            int iA042 = this.A0D.A04(4);
            this.A0D.A08(1);
            int audioObjectType = this.A0D.A04(3);
            byte[] bArrA07 = HH.A07(iA04, iA042, audioObjectType);
            Pair<Integer, Integer> pairA03 = HH.A03(bArrA07);
            Format formatA07 = Format.A07(this.A0A, A00(75, 15, 35), null, -1, -1, ((Integer) pairA03.second).intValue(), ((Integer) pairA03.first).intValue(), Collections.singletonList(bArrA07), null, 0, this.A0F);
            int audioObjectType2 = formatA07.A0C;
            this.A05 = 1024000000 / audioObjectType2;
            this.A09.A5X(formatA07);
            this.A0C = true;
        } else {
            this.A0D.A08(10);
        }
        this.A0D.A08(4);
        int iA043 = (this.A0D.A04(13) - 2) - 5;
        if (this.A0B) {
            iA043 -= 2;
        }
        A07(this.A09, this.A05, 0, iA043);
    }

    private void A02() {
        this.A08.AEX(this.A0E, 10);
        this.A0E.A0Y(6);
        A07(this.A08, 0L, 10, this.A0E.A0D() + 10);
    }

    private void A03() {
        this.A03 = 0;
        this.A00 = 0;
        this.A01 = 256;
    }

    private void A04() {
        this.A03 = 2;
        this.A00 = 0;
    }

    private void A05() {
        this.A03 = 1;
        this.A00 = A0J.length;
        this.A02 = 0;
        this.A0E.A0Y(0);
    }

    private void A07(InterfaceC0360Bh interfaceC0360Bh, long j, int i, int i2) {
        this.A03 = 3;
        this.A00 = i;
        this.A07 = interfaceC0360Bh;
        this.A04 = j;
        this.A02 = i2;
    }

    private void A08(C0492Hc c0492Hc) {
        byte[] bArr = c0492Hc.A00;
        int iA06 = c0492Hc.A06();
        int iA07 = c0492Hc.A07();
        while (iA06 < iA07) {
            int position = iA06 + 1;
            int i = bArr[iA06] & 255;
            if (this.A01 == 512 && i >= 240 && i != 255) {
                this.A0B = (i & 1) == 0;
                A04();
                c0492Hc.A0Y(position);
                return;
            }
            int endOffset = this.A01;
            int data = endOffset | i;
            if (data == 329) {
                this.A01 = 768;
            } else if (data == 511) {
                this.A01 = 512;
            } else if (data == 836) {
                this.A01 = 1024;
            } else if (data != 1075) {
                if (endOffset != 256) {
                    this.A01 = 256;
                    iA06 = position - 1;
                }
            } else {
                A05();
                c0492Hc.A0Y(position);
                return;
            }
            iA06 = position;
        }
        c0492Hc.A0Y(iA06);
    }

    private void A09(C0492Hc c0492Hc) {
        int iMin = Math.min(c0492Hc.A04(), this.A02 - this.A00);
        this.A07.AEX(c0492Hc, iMin);
        int bytesToRead = this.A00;
        this.A00 = bytesToRead + iMin;
        int bytesToRead2 = this.A00;
        int i = this.A02;
        if (bytesToRead2 == i) {
            this.A07.AEY(this.A06, 1, i, 0, null);
            this.A06 += this.A04;
            A03();
        }
    }

    private boolean A0A(C0492Hc c0492Hc, byte[] bArr, int i) {
        int iMin = Math.min(c0492Hc.A04(), i - this.A00);
        int bytesToRead = this.A00;
        c0492Hc.A0c(bArr, bytesToRead, iMin);
        int bytesToRead2 = this.A00;
        this.A00 = bytesToRead2 + iMin;
        int bytesToRead3 = this.A00;
        return bytesToRead3 == i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4B(C0492Hc c0492Hc) throws C9Y {
        while (c0492Hc.A04() > 0) {
            int i = this.A03;
            if (i == 0) {
                A08(c0492Hc);
            } else if (i != 1) {
                if (i == 2) {
                    if (A0A(c0492Hc, this.A0D.A00, this.A0B ? 7 : 5)) {
                        A01();
                    }
                } else if (i == 3) {
                    A09(c0492Hc);
                }
            } else if (A0A(c0492Hc, this.A0E.A00, 10)) {
                A02();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4Y(BX bx, C0384Cp c0384Cp) {
        c0384Cp.A05();
        this.A0A = c0384Cp.A04();
        this.A09 = bx.AFc(c0384Cp.A03(), 1);
        if (this.A0G) {
            c0384Cp.A05();
            this.A08 = bx.AFc(c0384Cp.A03(), 4);
            if (A0I[4].length() != 12) {
                throw new RuntimeException();
            }
            A0I[5] = "GBp";
            this.A08.A5X(Format.A0B(c0384Cp.A04(), A00(60, 15, 69), null, -1, null));
            return;
        }
        this.A08 = new WW();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADM() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADN(long j, boolean z) {
        this.A06 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void AEb() {
        A03();
    }
}
