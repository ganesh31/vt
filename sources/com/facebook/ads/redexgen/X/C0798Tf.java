package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.Tf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0798Tf implements QH {
    public static byte[] A03;
    public final /* synthetic */ long A00;
    public final /* synthetic */ C0540Ja A01;
    public final /* synthetic */ C0542Jd A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.MOVE8_32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LT16, 18, 23, 31, Ev3Constants.Opcode.JR_TRUE, 21, Ev3Constants.Opcode.CP_LT8, 21, 31, 1, 24, 4, 5, 14, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_F, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, 31, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ16, 31, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_TRUE};
    }

    public C0798Tf(C0542Jd c0542Jd, C0540Ja c0540Ja, long j) {
        this.A02 = c0542Jd;
        this.A01 = c0540Ja;
        this.A00 = j;
    }

    private final void A02(QT qt) {
        JZ.A06(this.A01);
        try {
            QF response = qt.A00();
            if (response != null) {
                String strA5s = response.A5s();
                C0545Jg serverResponse = this.A02.A05.A06(this.A02.A04, strA5s, this.A00);
                if (serverResponse.A01() == EnumC0544Jf.A03) {
                    C0795Tb c0795Tb = (C0795Tb) serverResponse;
                    String strA04 = c0795Tb.A04();
                    AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(c0795Tb.A03(), AdErrorType.ERROR_MESSAGE);
                    if (strA04 != null) {
                        strA5s = strA04;
                    }
                    this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), strA5s, adErrorTypeAdErrorTypeFromCode.isPublicError());
                    this.A02.A0D(JA.A01(adErrorTypeAdErrorTypeFromCode, strA5s));
                    return;
                }
            }
            AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
            String errorMessage = qt.getMessage();
            this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
            this.A02.A0D(JA.A01(adErrorType, errorMessage));
        } catch (JSONException e) {
            AdErrorType adErrorType2 = AdErrorType.NETWORK_ERROR;
            String message = qt.getMessage();
            this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorType2.getErrorCode(), A00(16, 15, 65) + e.getMessage(), adErrorType2.isPublicError());
            this.A02.A0D(JA.A01(adErrorType2, message));
        }
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAZ(QF qf) {
        JO.A05(A00(79, 10, 46), A00(52, 27, 18), A00(0, 8, 90));
        if (qf != null) {
            String strA5s = qf.A5s();
            JZ.A06(this.A01);
            this.A02.A0N(strA5s, this.A00, this.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QH
    public final void AAw(Exception exc) {
        JO.A05(A00(89, 7, 58), A00(31, 21, 53), A00(8, 8, 45));
        if (QT.class.equals(exc.getClass())) {
            A02((QT) exc);
            return;
        }
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String errorMessage = exc.getMessage();
        this.A02.A04.A0E().A2k(LC.A01(this.A02.A00), adErrorType.getErrorCode(), errorMessage, adErrorType.isPublicError());
        this.A02.A0D(JA.A01(adErrorType, errorMessage));
    }
}
