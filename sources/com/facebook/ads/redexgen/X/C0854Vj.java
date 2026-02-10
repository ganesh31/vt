package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.facebook.ads.redexgen.X.Vj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0854Vj implements InterfaceC0373Cb {
    public static byte[] A0K;
    public static String[] A0L = {"UXkay4rUGskktYzxNvudWKkCsEVxw", "TbZCK2AobFbud3dzlhL4ME6xz6dWV35u", "g54hQOaX", "Hzwenjp7P2fY81mJ8QBm2GDgQOuz90wV", "pL9ldBQtoqrc20elRWolxWe4zjdgoW6T", "TPLjBFOallz6251M1W6TB1HqEI4wd", "DLwQdeQQFfiBx7iMVYuUh1sumwfdr4oM", "y7d3scFL40rvPqI5TaUsSswOsLgzDZPi"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public long A0B;
    public Format A0C;
    public InterfaceC0360Bh A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public final String A0J;
    public final C0492Hc A0I = new C0492Hc(1024);
    public final C0491Hb A0H = new C0491Hb(this.A0I.A00);

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0K, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0L[1].charAt(8) != 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0L;
            strArr[6] = "y88DdvbFX6MPRa9z5ZeTPeJlbkGd2RA6";
            strArr[4] = "7eDKdIkFThzm8wa04NY5bFVXWVarNGHW";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 112);
            i4++;
        }
    }

    public static void A04() {
        A0K = new byte[]{Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE8_16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE16_16};
    }

    static {
        A04();
    }

    public C0854Vj(@Nullable String str) {
        this.A0J = str;
    }

    private int A00(C0491Hb c0491Hb) throws C9Y {
        int iA01 = c0491Hb.A01();
        Pair<Integer, Integer> config = HH.A02(c0491Hb, true);
        int bitsLeft = ((Integer) config.first).intValue();
        this.A05 = bitsLeft;
        int bitsLeft2 = ((Integer) config.second).intValue();
        this.A02 = bitsLeft2;
        int bitsLeft3 = c0491Hb.A01();
        return iA01 - bitsLeft3;
    }

    private int A01(C0491Hb c0491Hb) throws C9Y {
        int tmp;
        int i = 0;
        int muxSlotLengthBytes = this.A03;
        if (muxSlotLengthBytes == 0) {
            do {
                tmp = c0491Hb.A04(8);
                i += tmp;
            } while (tmp == 255);
            return i;
        }
        throw new C9Y();
    }

    public static long A02(C0491Hb c0491Hb) {
        int bytesForValue = c0491Hb.A04(2);
        return c0491Hb.A04((bytesForValue + 1) * 8);
    }

    private void A05(int i) {
        this.A0I.A0W(i);
        this.A0H.A0B(this.A0I.A00);
    }

    private void A06(C0491Hb c0491Hb) throws C9Y {
        boolean useSameStreamMux = c0491Hb.A0F();
        if (!useSameStreamMux) {
            this.A0G = true;
            A08(c0491Hb);
        } else {
            boolean useSameStreamMux2 = this.A0G;
            if (!useSameStreamMux2) {
                return;
            }
        }
        int i = this.A00;
        if (A0L[2].length() != 8) {
            throw new RuntimeException();
        }
        A0L[1] = "yEjpzXBGbjL6zW81s4nwg5Kx41FgkglX";
        if (i == 0) {
            if (this.A04 == 0) {
                A09(c0491Hb, A01(c0491Hb));
                boolean useSameStreamMux3 = this.A0F;
                if (useSameStreamMux3) {
                    c0491Hb.A08((int) this.A09);
                    return;
                }
                return;
            }
            throw new C9Y();
        }
        throw new C9Y();
    }

    private void A07(C0491Hb c0491Hb) {
        this.A03 = c0491Hb.A04(3);
        int i = this.A03;
        if (i == 0) {
            if (A0L[2].length() != 8) {
                throw new RuntimeException();
            }
            A0L[2] = "qJ9xjuWp";
            c0491Hb.A08(8);
            return;
        }
        if (i != 1) {
            if (i == 3 || i == 4 || i == 5) {
                c0491Hb.A08(6);
                return;
            } else {
                if (i != 6 && i != 7) {
                    return;
                }
                c0491Hb.A08(1);
                return;
            }
        }
        c0491Hb.A08(9);
    }

    private void A08(C0491Hb c0491Hb) throws C9Y {
        boolean zA0F;
        int iA04 = c0491Hb.A04(1);
        this.A00 = iA04 == 1 ? c0491Hb.A04(1) : 0;
        if (this.A00 == 0) {
            if (iA04 == 1) {
                A02(c0491Hb);
            }
            if (c0491Hb.A0F()) {
                this.A04 = c0491Hb.A04(6);
                int iA042 = c0491Hb.A04(4);
                int iA043 = c0491Hb.A04(3);
                if (iA042 == 0 && iA043 == 0) {
                    if (iA04 == 0) {
                        int iA03 = c0491Hb.A03();
                        int iA00 = A00(c0491Hb);
                        c0491Hb.A07(iA03);
                        byte[] bArr = new byte[(iA00 + 7) / 8];
                        c0491Hb.A0D(bArr, 0, iA00);
                        Format formatA07 = Format.A07(this.A0E, A03(0, 15, 40), null, -1, -1, this.A02, this.A05, Collections.singletonList(bArr), null, 0, this.A0J);
                        if (!formatA07.equals(this.A0C)) {
                            this.A0C = formatA07;
                            this.A0A = 1024000000 / formatA07.A0C;
                            this.A0D.A5X(formatA07);
                        }
                    } else {
                        c0491Hb.A08(((int) A02(c0491Hb)) - A00(c0491Hb));
                    }
                    A07(c0491Hb);
                    this.A0F = c0491Hb.A0F();
                    this.A09 = 0L;
                    if (this.A0F) {
                        if (iA04 == 1) {
                            this.A09 = A02(c0491Hb);
                        } else {
                            do {
                                zA0F = c0491Hb.A0F();
                                this.A09 = (this.A09 << 8) + c0491Hb.A04(8);
                            } while (zA0F);
                        }
                    }
                    if (c0491Hb.A0F()) {
                        c0491Hb.A08(8);
                        return;
                    }
                    return;
                }
                throw new C9Y();
            }
            throw new C9Y();
        }
        throw new C9Y();
    }

    private void A09(C0491Hb c0491Hb, int i) {
        int iA03 = c0491Hb.A03();
        int bitPosition = iA03 & 7;
        if (bitPosition == 0) {
            int bitPosition2 = iA03 >> 3;
            this.A0I.A0Y(bitPosition2);
        } else {
            int bitPosition3 = i * 8;
            c0491Hb.A0D(this.A0I.A00, 0, bitPosition3);
            C0492Hc c0492Hc = this.A0I;
            String[] strArr = A0L;
            String str = strArr[6];
            String str2 = strArr[4];
            int iCharAt = str.charAt(4);
            int bitPosition4 = str2.charAt(4);
            if (iCharAt != bitPosition4) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0L;
            strArr2[6] = "hISKdmFcBvkt3UkKbTRUxOfzbLN5RWYH";
            strArr2[4] = "PVNedBTwWz01jOulB5OdqyWGI6cUIeHW";
            c0492Hc.A0Y(0);
        }
        this.A0D.AEX(this.A0I, i);
        this.A0D.AEY(this.A0B, 1, i, 0, null);
        this.A0B += this.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void A4B(C0492Hc c0492Hc) throws C9Y {
        while (true) {
            int iA04 = c0492Hc.A04();
            if (A0L[1].charAt(8) != 'b') {
                throw new RuntimeException();
            }
            String[] strArr = A0L;
            strArr[3] = "OUH24t4ef0Bd1TNZZrzghovIx2sIzWi9";
            strArr[7] = "WHKixNlsxExZUks5bFrxsUMqOnC83dmQ";
            if (iA04 > 0) {
                int i = this.A08;
                if (i == 0) {
                    int secondByte = c0492Hc.A0E();
                    if (secondByte == 86) {
                        this.A08 = 1;
                    }
                } else if (i == 1) {
                    int iA0E = c0492Hc.A0E();
                    if ((iA0E & 224) == 224) {
                        this.A07 = iA0E;
                        if (A0L[2].length() != 8) {
                            A0L[2] = "GS3bIWmA";
                            this.A08 = 2;
                        } else {
                            A0L[2] = "lkshyeX1";
                            this.A08 = 2;
                        }
                    } else if (iA0E != 86) {
                        this.A08 = 0;
                    }
                } else if (i == 2) {
                    int bytesToRead = this.A07;
                    this.A06 = ((bytesToRead & (-225)) << 8) | c0492Hc.A0E();
                    if (this.A06 > this.A0I.A00.length) {
                        int i2 = this.A06;
                        if (A0L[2].length() != 8) {
                            throw new RuntimeException();
                        }
                        A0L[2] = "GLemk9OP";
                        A05(i2);
                    }
                    this.A01 = 0;
                    this.A08 = 3;
                } else if (i == 3) {
                    int iMin = Math.min(c0492Hc.A04(), this.A06 - this.A01);
                    byte[] bArr = this.A0H.A00;
                    int bytesToRead2 = this.A01;
                    c0492Hc.A0c(bArr, bytesToRead2, iMin);
                    int bytesToRead3 = this.A01;
                    this.A01 = bytesToRead3 + iMin;
                    int i3 = this.A01;
                    int bytesToRead4 = this.A06;
                    if (i3 == bytesToRead4) {
                        this.A0H.A07(0);
                        A06(this.A0H);
                        this.A08 = 0;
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
        this.A0D = bx.AFc(c0384Cp.A03(), 1);
        this.A0E = c0384Cp.A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADM() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void ADN(long j, boolean z) {
        this.A0B = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0373Cb
    public final void AEb() {
        this.A08 = 0;
        this.A0G = false;
    }
}
