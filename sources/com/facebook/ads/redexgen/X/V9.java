package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: assets/audience_network.dex */
public final class V9 implements InterfaceC0360Bh {
    public static String[] A0F = {"J778k2tN1A71aNteuaiayf8W9Cwuw9", "SddvXAFvjaaaNZPS5hBFE72C4u8NAkzU", "DlS6L0Rs4yOHZbnixJzGuxf7gpgZ1", "jQlCDwUBXdtP", "ybgFHcAQFxf90xR6S9k4k72uXmSANsHZ", "TXMpPdQfareL1guTNfB0PsKfFvbJoTHv", "R2X9ywuliv1XsGmKXBlkokivcnsZ5nAf", "17XTwjN4yTPZEt52JUGlNgZMXTvW6CfX"};
    public long A00;
    public long A01;
    public Format A02;
    public Format A03;
    public C0428Em A04;
    public C0428Em A05;
    public C0428Em A06;
    public InterfaceC0429En A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final GP A0D;
    public final C0427El A0C = new C0427El();
    public final C0426Ek A0B = new C0426Ek();
    public final C0492Hc A0E = new C0492Hc(32);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final void AEY(long j, int i, int i2, int i3, C0359Bg c0359Bg) {
        if (this.A08) {
            A5X(this.A03);
        }
        if (this.A09) {
            if ((i & 1) == 0 || !this.A0C.A0J(j)) {
                return;
            } else {
                this.A09 = false;
            }
        }
        this.A0C.A0G(j + this.A00, i, (this.A01 - i2) - i3, i2, c0359Bg);
    }

    public V9(GP gp) {
        this.A0D = gp;
        this.A0A = gp.A6v();
        this.A04 = new C0428Em(0L, this.A0A);
        C0428Em c0428Em = this.A04;
        this.A05 = c0428Em;
        this.A06 = c0428Em;
    }

    private int A00(int i) {
        if (!this.A06.A02) {
            this.A06.A02(this.A0D.A3M(), new C0428Em(this.A06.A03, this.A0A));
        }
        return Math.min(i, (int) (this.A06.A03 - this.A01));
    }

    public static Format A01(Format format, long j) {
        if (format == null) {
            return null;
        }
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[5] = "lOB1PW6jUN1Flr4ublIocLHYYSFUXZqB";
        if (j != 0 && format.A0G != Long.MAX_VALUE) {
            return format.A0H(format.A0G + j);
        }
        return format;
    }

    private void A02(int i) {
        this.A01 += i;
        if (this.A01 == this.A06.A03) {
            this.A06 = this.A06.A00;
        }
    }

    private void A03(long j) {
        while (j >= this.A05.A03) {
            this.A05 = this.A05.A00;
        }
    }

    private void A04(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.A04.A03) {
            this.A0D.AE5(this.A04.A01);
            this.A04 = this.A04.A01();
        }
        if (this.A05.A04 < this.A04.A04) {
            this.A05 = this.A04;
        }
    }

    private void A05(long j, ByteBuffer byteBuffer, int i) {
        A03(j);
        while (i > 0) {
            int remaining = (int) (this.A05.A03 - j);
            int iMin = Math.min(i, remaining);
            byte[] bArr = this.A05.A01.A01;
            int remaining2 = this.A05.A00(j);
            byteBuffer.put(bArr, remaining2, iMin);
            i -= iMin;
            j += iMin;
            if (j == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A06(long j, byte[] bArr, int i) {
        A03(j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (this.A05.A03 - j));
            byte[] bArr2 = this.A05.A01.A01;
            int toCopy = this.A05.A00(j);
            int remaining = i - i2;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i2 -= iMin;
            j += iMin;
            if (j == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A07(C0874Wg c0874Wg, C0426Ek c0426Ek) {
        int subsampleDataLength;
        long j = c0426Ek.A01;
        this.A0E.A0W(1);
        A06(j, this.A0E.A00, 1);
        long j2 = j + 1;
        byte b = this.A0E.A00[0];
        byte signalByte = (b & 128) == 0 ? (byte) 0 : (byte) 1;
        int ivSize = b & 127;
        if (c0874Wg.A02.A04 == null) {
            c0874Wg.A02.A04 = new byte[16];
        }
        A06(j2, c0874Wg.A02.A04, ivSize);
        long j3 = j2 + ivSize;
        if (signalByte != 0) {
            this.A0E.A0W(2);
            A06(j3, this.A0E.A00, 2);
            j3 += 2;
            subsampleDataLength = this.A0E.A0I();
        } else {
            subsampleDataLength = 1;
        }
        int[] iArr = c0874Wg.A02.A06;
        if (iArr == null || iArr.length < subsampleDataLength) {
            iArr = new int[subsampleDataLength];
        }
        int[] iArr2 = c0874Wg.A02.A07;
        if (A0F[1].charAt(27) == 'T') {
            throw new RuntimeException();
        }
        A0F[3] = "l74rmj1cvzMl";
        if (iArr2 == null || iArr2.length < subsampleDataLength) {
            iArr2 = new int[subsampleDataLength];
            if (A0F[3].length() != 12) {
                A0F[5] = "mTjJh6O10GTQKtsNTzpZkGXCEgBidJyY";
            } else {
                String[] strArr = A0F;
                strArr[2] = "gGnYbSzqov18WRGS84osGLTli7oQ4";
                strArr[0] = "bcZjTvBd8pDqGicoFFRFmeT3NfcxuZ";
            }
        }
        if (signalByte != 0) {
            int i = subsampleDataLength * 6;
            this.A0E.A0W(i);
            A06(j3, this.A0E.A00, i);
            j3 += i;
            this.A0E.A0Y(0);
            for (int i2 = 0; i2 < subsampleDataLength; i2++) {
                iArr[i2] = this.A0E.A0I();
                iArr2[i2] = this.A0E.A0H();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = c0426Ek.A00 - ((int) (j3 - c0426Ek.A01));
        }
        C0359Bg c0359Bg = c0426Ek.A02;
        c0874Wg.A02.A03(subsampleDataLength, iArr, iArr2, c0359Bg.A03, c0874Wg.A02.A04, c0359Bg.A01, c0359Bg.A02, c0359Bg.A00);
        int i3 = (int) (j3 - c0426Ek.A01);
        c0426Ek.A01 += i3;
        c0426Ek.A00 -= i3;
    }

    private void A08(C0428Em c0428Em) {
        if (!c0428Em.A02) {
            return;
        }
        boolean z = this.A06.A02;
        int i = (z ? 1 : 0) + (((int) (this.A06.A04 - c0428Em.A04)) / this.A0A);
        if (A0F[5].charAt(18) == 'x') {
            throw new RuntimeException();
        }
        A0F[1] = "iejtrz5gn5ypfg4If5spWIciPKrb2ZMM";
        GO[] goArr = new GO[i];
        for (int i2 = 0; i2 < goArr.length; i2++) {
            goArr[i2] = c0428Em.A01;
            c0428Em = c0428Em.A01();
        }
        this.A0D.AE6(goArr);
    }

    private final void A09(boolean z) {
        this.A0C.A0H(z);
        A08(this.A04);
        this.A04 = new C0428Em(0L, this.A0A);
        C0428Em c0428Em = this.A04;
        this.A05 = c0428Em;
        this.A06 = c0428Em;
        this.A01 = 0L;
        this.A0D.AFd();
    }

    public final int A0A() {
        return this.A0C.A07();
    }

    public final int A0B() {
        return this.A0C.A05();
    }

    public final int A0C() {
        return this.A0C.A06();
    }

    public final int A0D(long j, boolean z, boolean z2) {
        return this.A0C.A08(j, z, z2);
    }

    public final int A0E(C9S c9s, C0874Wg c0874Wg, boolean z, boolean z2, long j) {
        int iA09 = this.A0C.A09(c9s, c0874Wg, z, z2, this.A02, this.A0B);
        if (iA09 == -5) {
            this.A02 = c9s.A00;
            return -5;
        }
        if (iA09 != -4) {
            if (iA09 == -3) {
                return -3;
            }
            throw new IllegalStateException();
        }
        boolean zA04 = c0874Wg.A04();
        String[] strArr = A0F;
        String str = strArr[2];
        String str2 = strArr[0];
        int length = str.length();
        int result = str2.length();
        if (length == result) {
            throw new RuntimeException();
        }
        A0F[3] = "3oC8GcXqxYNt";
        if (!zA04) {
            if (c0874Wg.A00 < j) {
                c0874Wg.A00(Integer.MIN_VALUE);
            }
            if (c0874Wg.A0A()) {
                A07(c0874Wg, this.A0B);
            }
            int result2 = this.A0B.A00;
            c0874Wg.A09(result2);
            long j2 = this.A0B.A01;
            ByteBuffer byteBuffer = c0874Wg.A01;
            int result3 = this.A0B.A00;
            A05(j2, byteBuffer, result3);
        }
        return -4;
    }

    public final long A0F() {
        return this.A0C.A0B();
    }

    public final Format A0G() {
        return this.A0C.A0E();
    }

    public final void A0H() {
        A04(this.A0C.A0A());
    }

    public final void A0I() {
        A09(false);
    }

    public final void A0J() {
        this.A0C.A0F();
        this.A05 = this.A04;
    }

    public final void A0K(long j, boolean z, boolean z2) {
        A04(this.A0C.A0D(j, z, z2));
    }

    public final void A0L(InterfaceC0429En interfaceC0429En) {
        this.A07 = interfaceC0429En;
    }

    public final boolean A0M() {
        return this.A0C.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final void A5X(Format format) {
        Format formatA01 = A01(format, this.A00);
        boolean formatChanged = this.A0C.A0K(formatA01);
        this.A03 = format;
        this.A08 = false;
        InterfaceC0429En interfaceC0429En = this.A07;
        if (interfaceC0429En != null && formatChanged) {
            interfaceC0429En.ACt(formatA01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final int AEW(BW bw, int i, boolean z) throws InterruptedException, IOException {
        int i2 = bw.read(this.A06.A01.A01, this.A06.A00(this.A01), A00(i));
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        A02(i2);
        return i2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Bh
    public final void AEX(C0492Hc c0492Hc, int i) {
        while (i > 0) {
            int iA00 = A00(i);
            byte[] bArr = this.A06.A01.A01;
            int bytesAppended = this.A06.A00(this.A01);
            c0492Hc.A0c(bArr, bytesAppended, iA00);
            i -= iA00;
            A02(iA00);
        }
    }
}
