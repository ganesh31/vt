package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Ul, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0830Ul implements GX {
    public static byte[] A0A;
    public static String[] A0B = {"QvoqMDlujHZGkbfh87JugdjLyzIxT7Wh", "ZZchp3HeTsLmxg3WfZ3Y", "qhagKIv", "Y1FNp0MjJJUWN0FCWTznZ2J9LVjCbw0g", "qdDuvYrChXaUr4tN", "YWBrlCwfH1YxEEmdkJFSbaSmAQF4", "KXNImhaNyDm6MeVCqM70", "pGNt1qWL1myUumzYaBIGkqUD2WTNJwvO"};
    public GX A00;
    public GX A01;
    public GX A02;
    public GX A03;
    public GX A04;
    public GX A05;
    public GX A06;
    public final Context A07;
    public final GX A08;
    public final InterfaceC0483Gt<? super GX> A09;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 92);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0A = new byte[]{22, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ16, 22, 11, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, 39, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND32, 43, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.JR_GT32, 24, 30, 7, 26, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.INIT_BYTES, 43, 39, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVEF_16, 35, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL32, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.JR_GT32, 24, 30, 7, 26, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, 6, 39, Ev3Constants.Opcode.AND8, 35, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE16_32, 6, 35, Ev3Constants.Opcode.MOVE16_32, 35, 17, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVE16_F, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.OR16, 39, 15, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GT32, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVEF_32, 43, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_32, 35, 43, Ev3Constants.Opcode.MOVEF_32, 35, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.JR_GT32, 24, 30, 7, 26, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVE32_16, 35, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECTF, 28, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_GTEQ16, 28, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.JR_FALSE, 28, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.SELECT32, 28, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR, 0, 28, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_LT32, 28, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, 28, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LTEQ16};
    }

    static {
        A07();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gt != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DataSource> */
    public C0830Ul(Context context, InterfaceC0483Gt<? super GX> interfaceC0483Gt, GX gx) {
        this.A07 = context.getApplicationContext();
        this.A09 = interfaceC0483Gt;
        this.A08 = (GX) HD.A01(gx);
    }

    private GX A00() {
        if (this.A00 == null) {
            this.A00 = new C0835Uq(this.A07, this.A09);
        }
        return this.A00;
    }

    private GX A01() {
        if (this.A01 == null) {
            this.A01 = new C0834Up(this.A07, this.A09);
        }
        return this.A01;
    }

    private GX A02() {
        if (this.A02 == null) {
            this.A02 = new C0833Uo();
        }
        return this.A02;
    }

    private GX A03() {
        if (this.A04 == null) {
            this.A04 = new C0826Uh(this.A09);
        }
        return this.A04;
    }

    private GX A04() {
        if (this.A05 == null) {
            this.A05 = new UY(this.A07, this.A09);
        }
        return this.A05;
    }

    private GX A05() throws Exception {
        if (this.A06 == null) {
            try {
                this.A06 = (GX) Class.forName(A06(141, 60, 110)).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused) {
                Log.w(A06(85, 17, 30), A06(15, 70, 22));
            } catch (Exception e) {
                throw new RuntimeException(A06(102, 34, 22), e);
            }
            GX gx = this.A06;
            String[] strArr = A0B;
            if (strArr[1].length() == strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[6] = "M1stUSKIngTBOPXJSAAv";
            strArr2[4] = "pJ0gFaSQQ06jpnK4";
            if (gx == null) {
                this.A06 = this.A08;
            }
        }
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final Uri A7w() {
        GX gx = this.A03;
        if (gx == null) {
            return null;
        }
        return gx.A7w();
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final long ADF(C0467Gb c0467Gb) throws IOException {
        HD.A04(this.A03 == null);
        String scheme = c0467Gb.A04.getScheme();
        if (C0508Hs.A0e(c0467Gb.A04)) {
            String path = c0467Gb.A04.getPath();
            String scheme2 = A06(0, 15, 101);
            if (path.startsWith(scheme2)) {
                GX gxA00 = A00();
                String[] strArr = A0B;
                String str = strArr[1];
                String scheme3 = strArr[2];
                if (str.length() == scheme3.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0B;
                strArr2[1] = "klcz1c4PkgrD18lWpLHv";
                strArr2[2] = "u5g7BFA";
                this.A03 = gxA00;
            } else {
                this.A03 = A03();
            }
        } else {
            String scheme4 = A06(136, 5, 1);
            if (scheme4.equals(scheme)) {
                this.A03 = A00();
            } else {
                String scheme5 = A06(ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, 7, 95);
                if (scheme5.equals(scheme)) {
                    this.A03 = A01();
                } else {
                    String scheme6 = A06(223, 4, 121);
                    if (scheme6.equals(scheme)) {
                        this.A03 = A05();
                    } else {
                        String scheme7 = A06(208, 4, 75);
                        if (scheme7.equals(scheme)) {
                            this.A03 = A02();
                        } else {
                            String scheme8 = A06(212, 11, 119);
                            if (scheme8.equals(scheme)) {
                                this.A03 = A04();
                            } else {
                                this.A03 = this.A08;
                            }
                        }
                    }
                }
            }
        }
        return this.A03.ADF(c0467Gb);
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final void close() throws IOException {
        GX gx = this.A03;
        if (gx != null) {
            try {
                gx.close();
            } finally {
                this.A03 = null;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.GX
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        return this.A03.read(bArr, i, i2);
    }
}
