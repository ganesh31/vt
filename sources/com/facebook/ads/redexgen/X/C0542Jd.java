package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: com.facebook.ads.redexgen.X.Jd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0542Jd {
    public static byte[] A07;
    public static final LO A08;
    public static final Executor A09;
    public long A00;

    @Nullable
    public Jc A01;

    @Nullable
    public Map<String, String> A02;
    public final C2D A03;
    public final C0896Xc A04;
    public final C0543Je A05;
    public final String A06;

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A07 = new byte[]{Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVEF_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.CP_GTEQ8, 11, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LT16, 17, 11, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.JR_LT16, 10, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_LT32, 10, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ32, 20, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.JR_GTEQ32, 28, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.MOVE16_16, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.JR_GTEQ32, 1, 127, Ev3Constants.Opcode.XOR16, 7, Ev3Constants.Opcode.JR_GTEQ32, 127, Ev3Constants.Opcode.XOR16, 15, 13, 6, 13, 26, 1, 11, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.XOR16, 0, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR32, 14, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.RL16};
    }

    static {
        A0A();
        A08 = new LO();
        A09 = Executors.newCachedThreadPool(A08);
    }

    public C0542Jd(C0896Xc c0896Xc) {
        this(c0896Xc, C2E.A00(c0896Xc.A01()));
    }

    public C0542Jd(C0896Xc c0896Xc, C2D c2d) {
        this.A00 = -1L;
        this.A04 = c0896Xc;
        this.A05 = C0543Je.A00();
        this.A06 = C0546Jh.A01(c0896Xc);
        this.A03 = c2d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QH A03(long j, C0540Ja c0540Ja) {
        return new C0798Tf(this, c0540Ja, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        C0896Xc c0896Xc = this.A04;
        if (c0896Xc == null || !QY.A0A(c0896Xc)) {
            return;
        }
        C02727t c02727t = new C02727t(A05(8, 5, 107));
        c02727t.A03(1);
        this.A04.A07().A9C(A05(86, 7, 111), C02717s.A1w, c02727t);
    }

    private void A0B(int i, String str) {
        String strA05 = A05(93, 10, 22);
        JO.A05(strA05, A05(37, 16, 122), A05(0, 8, 90));
        JO.A04(strA05, String.format(Locale.US, A05(53, 26, 10), Integer.valueOf(i), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(JA ja) {
        Jc jc = this.A01;
        if (jc != null) {
            jc.AAv(ja);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(JA ja) {
        LF.A00(new C0797Td(this, ja));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(C0796Tc c0796Tc) {
        Jc jc = this.A01;
        if (jc != null) {
            jc.ACh(c0796Tc);
        }
    }

    private void A0L(C0796Tc c0796Tc) {
        C7T syncModule;
        LF.A00(new Te(this, c0796Tc));
        if (IK.A1v(this.A04) && (syncModule = this.A04.A05()) != null) {
            syncModule.A5W();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(String str, long j, C0540Ja c0540Ja) {
        String str2;
        try {
            try {
                C0545Jg c0545JgA06 = this.A05.A06(this.A04, str, j);
                C8A c8aA00 = c0545JgA06.A00();
                if (c8aA00 != null) {
                    IK.A0P(this.A04).A2L(c8aA00.A08());
                    this.A04.A07().A9i();
                    this.A03.A0N(c8aA00.A06());
                    JZ.A05(c8aA00.A05().A0B(), c0540Ja);
                    LZ.A01(this.A04, A09, c8aA00);
                    C02727t c02727t = new C02727t(A05(30, 7, 123) + C0572Kl.A02());
                    c02727t.A04(1);
                    c02727t.A08(false);
                    this.A04.A07().A9c(A05(79, 7, 56), C02717s.A1W, c02727t);
                }
                int i = C0541Jb.A00[c0545JgA06.A01().ordinal()];
                if (i == 1) {
                    C0796Tc c0796Tc = (C0796Tc) c0545JgA06;
                    if (c8aA00 != null) {
                        if (c8aA00.A05().A0E()) {
                            JZ.A07(str, c0540Ja);
                        }
                        if (this.A02 != null) {
                            str2 = this.A02.get(A05(13, 17, 93));
                        } else {
                            str2 = null;
                        }
                        if (!TextUtils.isEmpty(c0545JgA06.A02()) && !TextUtils.isEmpty(str2)) {
                            this.A04.A02().AER(this.A04, str2, c0545JgA06.A02());
                        }
                    }
                    this.A04.A0E().A2l(LC.A01(this.A00));
                    A0L(c0796Tc);
                    return;
                }
                if (i != 2) {
                    AdErrorType adErrorType = AdErrorType.UNKNOWN_RESPONSE;
                    this.A04.A0E().A2k(LC.A01(this.A00), adErrorType.getErrorCode(), str, adErrorType.isPublicError());
                    A0D(JA.A01(adErrorType, str));
                    return;
                }
                C0795Tb c0795Tb = (C0795Tb) c0545JgA06;
                String strA04 = c0795Tb.A04();
                AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c0795Tb.A03(), AdErrorType.ERROR_MESSAGE);
                A0B(c0795Tb.A03(), strA04);
                if (strA04 == null) {
                    strA04 = str;
                }
                this.A04.A0E().A2k(LC.A01(this.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), strA04, adErrorTypeAdErrorTypeFromCode.isPublicError());
                A0D(JA.A01(adErrorTypeAdErrorTypeFromCode, strA04));
            } catch (Exception e) {
                e = e;
                String message = e.getMessage();
                AdErrorType adErrorType2 = AdErrorType.PARSER_FAILURE;
                this.A04.A0E().A2k(LC.A01(this.A00), adErrorType2.getErrorCode(), message, adErrorType2.isPublicError());
                A0D(JA.A01(adErrorType2, message));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0N(String str, long j, C0540Ja c0540Ja) {
        A09.execute(new C0799Tg(this, str, j, c0540Ja));
    }

    public final void A0O(C0540Ja c0540Ja) {
        this.A00 = System.currentTimeMillis();
        AnonymousClass81.A0B(this.A04);
        if (JZ.A08(c0540Ja)) {
            LQ.A06.execute(new C0801Ti(this));
            String strA02 = JZ.A02(c0540Ja);
            if (strA02 != null) {
                this.A04.A0E().AFn();
                A0N(strA02, 0L, c0540Ja);
                return;
            } else {
                AdErrorType adErrorType = AdErrorType.LOAD_TOO_FREQUENTLY;
                this.A04.A0E().A2k(LC.A01(this.A00), adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage(), adErrorType.isPublicError());
                A0D(JA.A01(adErrorType, null));
                return;
            }
        }
        A09.execute(new C0800Th(this, c0540Ja));
    }

    public final void A0P(Jc jc) {
        this.A01 = jc;
    }
}
