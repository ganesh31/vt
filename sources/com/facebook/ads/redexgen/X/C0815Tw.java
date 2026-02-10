package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Tw, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0815Tw implements C6E {
    public static byte[] A03;
    public static String[] A04 = {"WE91vPqiHLcyJwrbQHRJcIvZwn5D9l", "3LK2x46Pp3Ld9onr8DyN9Ggm", "60IU9PqapOW3gkaytJRkZEg3", "UqNMzTGRyBNLAx", "QjYmXRpW4", "DeQ01HErfJf7NLfnuVX6corDAbYDzPur", "bhlqPTI7mETXQlgoFXHPJBBhjQPpzoup", "oYTMQ3SHL"};
    public final /* synthetic */ C0976a7 A00;
    public final /* synthetic */ C0808Tp A01;
    public final /* synthetic */ boolean A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-16, 11, 19, 22, 15, 14, Ev3Constants.Opcode.READ32, 30, 25, Ev3Constants.Opcode.READ32, 14, 25, Ev3Constants.Opcode.OR16, 24, 22, 25, 11, 14, Ev3Constants.Opcode.READ32, 11, Ev3Constants.Opcode.READ32, 23, 15, 14, 19, 11, Ev3Constants.Opcode.MAILBOX_OPEN};
    }

    static {
        A01();
    }

    public C0815Tw(C0808Tp c0808Tp, C0976a7 c0976a7, boolean z) {
        this.A01 = c0808Tp;
        this.A00 = c0976a7;
        this.A02 = z;
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAT() {
        if (this.A01.A0a != null) {
            this.A01.A0a.A0J();
            this.A01.A0a = null;
        }
        AdErrorType adErrorType = AdErrorType.CACHE_FAILURE_ERROR;
        String strA00 = A00(0, 27, 110);
        this.A01.A0c.A0E().A2b(LC.A01(this.A01.A00), adErrorType.getErrorCode(), strA00);
        if (this.A01.A0G != null) {
            C0808Tp c0808Tp = this.A01;
            String[] strArr = A04;
            String errorMessage = strArr[4];
            if (errorMessage.length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A04[6] = "7cQ3648pyLFx7h83cxUuTBVDS0jRS450";
            c0808Tp.A0G.AAv(JA.A01(adErrorType, strA00));
        }
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAb() {
        C0808Tp c0808Tp = this.A01;
        c0808Tp.A0a = this.A00;
        if (this.A02 && c0808Tp.A0A != null) {
            C0433Er c0433Er = this.A01.A0A;
            String[] strArr = A04;
            if (strArr[4].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[4] = "vb7V14ygc";
            strArr2[7] = "eJXYUqUMt";
            c0433Er.A0H();
        }
        if (this.A01.A0G != null) {
            if (this.A01.A0E.equals(EnumC0532Is.A04) && !this.A01.A0q()) {
                this.A01.A0G.ABg();
            }
            if (this.A02) {
                if (!IK.A1K(this.A01.A0c) || this.A01.A0z() == null || !this.A01.A0z().A0a()) {
                    this.A01.A0G.AA8();
                } else {
                    C0808Tp c0808Tp2 = this.A01;
                    c0808Tp2.A0M = ON.A01(c0808Tp2.A0c, this.A01.A0z(), 4, new C0816Tx(this));
                }
            }
        }
    }
}
