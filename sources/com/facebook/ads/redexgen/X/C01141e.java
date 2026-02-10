package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.nio.ByteBuffer;
import java.util.Arrays;

@TargetApi(16)
/* renamed from: com.facebook.ads.redexgen.X.1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01141e extends C3M implements HT {
    public static byte[] A0E;
    public static String[] A0F = {"2QlMa6qwn7PgdSN4l85jvs7nWajl1MES", "7IDLWOxlh1sFSIB31zRzFYQ7PMnWp72Y", "sIqK", "BoflpFUQeBwwM6pd17Qd", "rQg4TubfQMsXj8fsx3Kc9qFAo71Wl6cI", "0mBM", "Xb0wUTlMwSXhcbJOEuklFsawZUYnk", "6gVYRFlBQUgMJoz7eJC1LBuasB8Ybt5d"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaFormat A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Context A0B;
    public final AL A0C;
    public final AR A0D;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0E = new byte[]{Ev3Constants.Opcode.AND16, 39, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_LT8, 11, 11, 9, Ev3Constants.Opcode.CP_LT8, 14, 15, 9, 6, 4, 17, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_GT32, 32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_GTF, 32, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.OR32, 127, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVE8_16, 43, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_F, 39, Ev3Constants.Opcode.MOVE16_32, 13, 0, 23, 10, 20, 9, 17, 0, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LTF, 18, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GTF, 18, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_GTEQ32, 3, 7, 3, 11, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_32, 43, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_GTF, 35, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTF, 29, 15, 3, 29, 27, 0, 9, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF};
    }

    static {
        A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C01141e(Context context, Cz cz, @Nullable BF<C0868Wa> bf, boolean z, @Nullable Handler handler, @Nullable AM am, @Nullable A7 a7, AE... aeArr) {
        this(context, cz, bf, z, handler, am, new C0881Wn(a7, aeArr));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C01141e(Context context, Cz cz, @Nullable BF<C0868Wa> bf, boolean z, @Nullable Handler handler, @Nullable AM am, AR ar) {
        super(1, cz, bf, z);
        this.A0B = context.getApplicationContext();
        this.A0D = ar;
        this.A0C = new AL(handler, am);
        ar.AEy(new C0879Wl(this));
    }

    private int A00(C0388Ct c0388Ct, Format format) {
        PackageManager packageManager;
        if (C0508Hs.A02 < 24) {
            if (A04(15, 22, 10).equals(c0388Ct.A02)) {
                boolean z = true;
                if (C0508Hs.A02 == 23 && (packageManager = this.A0B.getPackageManager()) != null) {
                    boolean needsRawDecoderWorkaround = packageManager.hasSystemFeature(A04(37, 25, 77));
                    if (needsRawDecoderWorkaround) {
                        z = false;
                    }
                }
                if (z) {
                    return -1;
                }
            }
        }
        return format.A09;
    }

    private final int A01(C0388Ct c0388Ct, Format format, Format[] formatArr) {
        int maxInputSize = A00(c0388Ct, format);
        return maxInputSize;
    }

    @SuppressLint({"InlinedApi"})
    private final MediaFormat A02(Format format, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A04(113, 4, 45), str);
        mediaFormat.setInteger(A04(71, 13, 29), format.A05);
        mediaFormat.setInteger(A04(125, 11, 77), format.A0C);
        D5.A06(mediaFormat, format.A0P);
        D5.A04(mediaFormat, A04(99, 14, 124), i);
        if (C0508Hs.A02 >= 23) {
            mediaFormat.setInteger(A04(117, 8, 28), 0);
        }
        return mediaFormat;
    }

    private void A05() {
        long jA6M = this.A0D.A6M(A8h());
        if (jA6M != Long.MIN_VALUE) {
            if (!this.A08) {
                long newCurrentPositionUs = this.A05;
                jA6M = Math.max(newCurrentPositionUs, jA6M);
            }
            this.A05 = jA6M;
            this.A08 = false;
        }
    }

    public static boolean A08(String str) {
        if (C0508Hs.A02 < 24 && A04(0, 15, 41).equals(str)) {
            if (A04(136, 7, 45).equals(C0508Hs.A05)) {
                if (!C0508Hs.A03.startsWith(A04(143, 8, 113)) && !C0508Hs.A03.startsWith(A04(84, 7, 16))) {
                    boolean zStartsWith = C0508Hs.A03.startsWith(A04(91, 8, 38));
                    if (A0F[0].charAt(11) == 'E') {
                        throw new RuntimeException();
                    }
                    A0F[7] = "opGrTNmI0QvRBzLgsKXfoISibxDPDheH";
                    if (zStartsWith) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final boolean A09(String str) {
        int iA00 = HV.A00(str);
        return iA00 != 0 && this.A0D.A8g(iA00);
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A12() {
        try {
            this.A0D.AE4();
            try {
                super.A12();
                this.A0U.A00();
                this.A0C.A04(this.A0U);
                String[] strArr = A0F;
                if (strArr[5].length() != strArr[2].length()) {
                    throw new RuntimeException();
                }
                A0F[0] = "oD9vMZ2y7vvHJ8P8Vn8jWHJMMQFHYWzQ";
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.A12();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A13() {
        super.A13();
        this.A0D.ADW();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A14() {
        A05();
        this.A0D.pause();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A15(long j, boolean z) throws C9F {
        super.A15(j, z);
        this.A0D.reset();
        this.A05 = j;
        this.A07 = true;
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.AbstractC0397Dh
    public final void A16(boolean z) throws C9F {
        super.A16(z);
        this.A0C.A05(this.A0U);
        int i = A11().A00;
        if (i != 0) {
            this.A0D.A5E(i);
        } else {
            this.A0D.A4r();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final int A1A(MediaCodec mediaCodec, C0388Ct c0388Ct, Format format, Format format2) {
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.BF != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd A[PHI: r1
      0x00bd: PHI (r1v7 'tunnelingSupport' int) = (r1v5 'tunnelingSupport' int), (r1v10 'tunnelingSupport' int) binds: [B:61:0x00db, B:48:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5 A[PHI: r1
      0x00c5: PHI (r1v6 'tunnelingSupport' int) = (r1v5 'tunnelingSupport' int), (r1v7 'tunnelingSupport' int), (r1v10 'tunnelingSupport' int) binds: [B:61:0x00db, B:50:0x00c3, B:48:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    @Override // com.facebook.ads.redexgen.X.C3M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A1B(com.facebook.ads.redexgen.X.Cz r15, com.facebook.ads.redexgen.X.BF<com.facebook.ads.redexgen.X.C0868Wa> r16, com.facebook.ads.internal.exoplayer2.thirdparty.Format r17) throws com.facebook.ads.redexgen.X.D2 {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C01141e.A1B(com.facebook.ads.redexgen.X.Cz, com.facebook.ads.redexgen.X.BF, com.facebook.ads.internal.exoplayer2.thirdparty.Format):int");
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final C0388Ct A1E(Cz cz, Format format, boolean z) throws D2 {
        C0388Ct passthroughDecoderInfo;
        if (A09(format.A0O) && (passthroughDecoderInfo = cz.A7J()) != null) {
            return passthroughDecoderInfo;
        }
        return super.A1E(cz, format, z);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1H() throws C9F {
        try {
            this.A0D.ADX();
        } catch (AQ e) {
            throw C9F.A01(e, A0y());
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:18:0x006a */
    @Override // com.facebook.ads.redexgen.X.C3M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1K(android.media.MediaCodec r11, android.media.MediaFormat r12) throws com.facebook.ads.redexgen.X.C9F {
        /*
            r10 = this;
            android.media.MediaFormat r3 = r10.A06
            if (r3 == 0) goto L3c
            r2 = 113(0x71, float:1.58E-43)
            r1 = 4
            r0 = 45
            java.lang.String r0 = A04(r2, r1, r0)
            java.lang.String r3 = r3.getString(r0)
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C01141e.A0F
            r0 = 5
            r1 = r2[r0]
            r0 = 2
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L29
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L29:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.C01141e.A0F
            java.lang.String r1 = "rkxX"
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "9ODr"
            r0 = 2
            r2[r0] = r1
            int r3 = com.facebook.ads.redexgen.X.HV.A00(r3)
            android.media.MediaFormat r12 = r10.A06
            goto L3e
        L3c:
            int r3 = r10.A04
        L3e:
            r2 = 71
            r1 = 13
            r0 = 29
            java.lang.String r0 = A04(r2, r1, r0)
            int r4 = r12.getInteger(r0)
            r2 = 125(0x7d, float:1.75E-43)
            r1 = 11
            r0 = 77
            java.lang.String r0 = A04(r2, r1, r0)
            int r5 = r12.getInteger(r0)
            boolean r0 = r10.A09
            if (r0 == 0) goto L71
            r1 = 6
            if (r4 != r1) goto L71
            int r0 = r10.A00
            if (r0 >= r1) goto L71
            int[] r7 = new int[r0]
            r1 = 0
        L68:
            int r0 = r10.A00
            if (r1 >= r0) goto L72
            r7[r1] = r1
            int r1 = r1 + 1
            goto L68
        L71:
            r7 = 0
        L72:
            com.facebook.ads.redexgen.X.AR r2 = r10.A0D     // Catch: com.facebook.ads.redexgen.X.AN -> L7d
            r6 = 0
            int r8 = r10.A02     // Catch: com.facebook.ads.redexgen.X.AN -> L7d
            int r9 = r10.A03     // Catch: com.facebook.ads.redexgen.X.AN -> L7d
            r2.A49(r3, r4, r5, r6, r7, r8, r9)     // Catch: com.facebook.ads.redexgen.X.AN -> L7d
            return
        L7d:
            r1 = move-exception
            int r0 = r10.A0y()
            com.facebook.ads.redexgen.X.9F r0 = com.facebook.ads.redexgen.X.C9F.A01(r1, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C01141e.A1K(android.media.MediaCodec, android.media.MediaFormat):void");
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1L(Format format) throws C9F {
        int i;
        super.A1L(format);
        this.A0C.A03(format);
        if (A04(62, 9, 78).equals(format.A0O)) {
            i = format.A0A;
        } else {
            i = 2;
        }
        this.A04 = i;
        this.A00 = format.A05;
        this.A02 = format.A06;
        this.A03 = format.A07;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1M(C0874Wg c0874Wg) {
        if (this.A07 && !c0874Wg.A03()) {
            if (Math.abs(c0874Wg.A00 - this.A05) > 500000) {
                this.A05 = c0874Wg.A00;
            }
            this.A07 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1N(C0388Ct c0388Ct, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.A01 = A01(c0388Ct, format, A19());
        this.A09 = A08(c0388Ct.A02);
        this.A0A = c0388Ct.A04;
        MediaFormat mediaFormatA02 = A02(format, c0388Ct.A01 == null ? A04(62, 9, 78) : c0388Ct.A01, this.A01);
        mediaCodec.configure(mediaFormatA02, (Surface) null, mediaCrypto, 0);
        if (this.A0A) {
            this.A06 = mediaFormatA02;
            MediaFormat mediaFormat = this.A06;
            String str = format.A0O;
            String codecMimeType = A04(113, 4, 45);
            mediaFormat.setString(codecMimeType, str);
            return;
        }
        this.A06 = null;
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final void A1O(String str, long j, long j2) {
        this.A0C.A06(str, j, j2);
    }

    @Override // com.facebook.ads.redexgen.X.C3M
    public final boolean A1P(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws Exception {
        if (this.A0A && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.A0U.A08++;
            this.A0D.A8B();
            return true;
        }
        try {
            if (!this.A0D.A88(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            this.A0U.A06++;
            return true;
        } catch (AO | AQ e) {
            throw C9F.A01(e, A0y());
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh, com.facebook.ads.redexgen.X.InterfaceC0888Wu
    public final HT A74() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final C03049a A7O() {
        return this.A0D.A7O();
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final long A7R() {
        if (A7i() == 2) {
            A05();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0397Dh, com.facebook.ads.redexgen.X.InterfaceC03149k
    public final void A8C(int i, Object obj) throws C9F {
        if (i == 2) {
            this.A0D.setVolume(((Float) obj).floatValue());
        } else if (i != 3) {
            super.A8C(i, obj);
        } else {
            this.A0D.AEo((A6) obj);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.InterfaceC0888Wu
    public final boolean A8h() {
        return super.A8h() && this.A0D.A8h();
    }

    @Override // com.facebook.ads.redexgen.X.C3M, com.facebook.ads.redexgen.X.InterfaceC0888Wu
    public final boolean A8r() {
        return this.A0D.A8G() || super.A8r();
    }

    @Override // com.facebook.ads.redexgen.X.HT
    public final C03049a AF4(C03049a c03049a) {
        return this.A0D.AF4(c03049a);
    }
}
