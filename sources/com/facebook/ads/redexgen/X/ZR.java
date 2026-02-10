package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: assets/audience_network.dex */
public final class ZR implements InterfaceC01311v {
    public static byte[] A04;
    public static String[] A05 = {"iEaWyjzULIZCFnp1nESlU5XZjwcvRjHd", "KbGYZiX8Pduw0KfpYwrRe1NWFWC1OMxy", "fhu9engps4P6WEn4zln6smGq5lQXex4h", "tbT6PfDqIL055", "rKa5gX4b0", "TAsNWcfBygYGmj6nueBPL3we7Mc4FYi0", "mn5595Nd0", "gAb4cPpeQcskkpTdmUE6rt9G8rZq3FNo"};
    public EnumC01301u A00 = EnumC01301u.A03;
    public EnumC01301u A01 = EnumC01301u.A03;
    public final ZO A02;
    public final C0896Xc A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A05;
            if (strArr[7].charAt(1) != strArr[5].charAt(1)) {
                throw new RuntimeException();
            }
            A05[0] = "d2XCtNqKB2PlkmIVLWNasBjUSsZJOiBr";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 29);
            i4++;
        }
    }

    public static void A01() {
        A04 = new byte[]{-73, 11, 6, -73, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -73, -67, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TEST, -74, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TEST, -74, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.COM_READ, -74, -68, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -70, Ev3Constants.Opcode.OUTPUT_TEST, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -73, -74, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.MATH, -70, -70, -73, -70, Ev3Constants.Opcode.JR_GT8, -75, -73, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.JR_GT8, -69, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -68, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -74, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -101, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -68, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -74, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -69, Ev3Constants.Opcode.JR_LTEQ32, -69, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -68, Ev3Constants.Opcode.COM_READ, -74, -68, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -70, Ev3Constants.Opcode.OUTPUT_TEST, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -73, -74, Ev3Constants.Opcode.MATH, -70, -70, -73, -70, -107, -73, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_GTF, -97, Ev3Constants.Opcode.RANDOM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.TIMER_READ_US, -104, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.TIMER_READ_US, -98, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -103, -100, -107, -103, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.COM_WRITEFILE, -14, -17, -18, -25, -96, -23, -18, -12, -27, -14, -18, -31, -20, -96, -12, -14, -31, -18, -13, -23, -12, -23, -17, -18, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -15, 0, -7, -67, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.ARRAY, -74, -67, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, 15, 3, -4, 15, -69, 4, 14, -69, -4, 7, 13, 0, -4, -1, 20, -69, -25, -22, Ev3Constants.Opcode.MAILBOX_READY, -33, -28, -23, -30, -57, -69, -25, -22, Ev3Constants.Opcode.MAILBOX_READY, -33, -32, -33, -69, 10, 13, -69, -18, -29, -22, -14, -28, -23, -30, Ev3Constants.Opcode.COM_GET, -57, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_GET, 127, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_WRITEDATA, 127, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MAILBOX_OPEN, 127, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -74, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_START, -14, -26, -33, -14, -98, -25, -15, -98, -20, -19, -14, -98, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE16, -65, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_WRITE};
    }

    static {
        A01();
    }

    public ZR(C0896Xc c0896Xc, ZO zo) {
        this.A03 = c0896Xc;
        this.A02 = zo;
    }

    private void A02(EnumC01301u enumC01301u, EnumC01301u enumC01301u2) {
        String strA00 = A00(113, 26, 99);
        StringBuilder sb = new StringBuilder();
        String errorTitle = A00(108, 5, 54);
        sb.append(errorTitle);
        sb.append(enumC01301u);
        String errorTitle2 = A00(0, 4, 122);
        sb.append(errorTitle2);
        sb.append(enumC01301u2);
        String string = sb.toString();
        InterfaceC02707r interfaceC02707rA07 = this.A03.A07();
        int i = C02717s.A0e;
        C02727t c02727t = new C02727t(strA00, string);
        String errorTitle3 = A00(139, 3, 115);
        interfaceC02707rA07.A9C(errorTitle3, i, c02727t);
        String errorTitle4 = strA00 + ' ' + string;
        this.A03.A0E().AGC(errorTitle4);
    }

    private void A03(String str, String str2, boolean z) {
        AdSettings.IntegrationErrorMode integrationErrorModeA00 = C01271r.A00(this.A03);
        String str3 = String.format(Locale.US, AdErrorType.INCORRECT_API_CALL_ERROR.getDefaultErrorMessage(), str, str2);
        String strA00 = A00(139, 3, 115);
        String strA002 = A00(91, 17, 13);
        if (!z) {
            Log.e(strA002, str3);
            this.A03.A07().A9C(strA00, C02717s.A0c, new C02727t(str3));
            this.A03.A0E().AGB(str3);
            return;
        }
        int i = C01291t.A00[integrationErrorModeA00.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.A02.A05();
                this.A02.A06(10, AdErrorType.INCORRECT_STATE_ERROR, str3);
                this.A03.A0E().AGB(str3);
                Log.e(strA002, str3);
                this.A03.A07().A9C(strA00, C02717s.A0c, new C02727t(str3));
            }
            Log.e(strA002, str3);
            return;
        }
        String errorMessage = str3 + A00(4, 87, 43);
        throw new C01321w(errorMessage);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01311v
    public final boolean A5M() {
        boolean z = (this.A00 == EnumC01301u.A03 || this.A00 == EnumC01301u.A05) && this.A01 != EnumC01301u.A08;
        if (z) {
            this.A00 = EnumC01301u.A07;
        } else {
            A03(A00(142, 6, 52), A00(154, 42, 126), false);
        }
        return !z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01311v
    public final boolean A5N() {
        boolean z = this.A00 == EnumC01301u.A06 && (this.A01 != EnumC01301u.A08 || IK.A0g(this.A03));
        if (z) {
            this.A00 = EnumC01301u.A03;
            this.A01 = EnumC01301u.A08;
        } else {
            EnumC01301u enumC01301u = this.A00;
            EnumC01301u enumC01301u2 = EnumC01301u.A06;
            String strA00 = A00(148, 6, 49);
            if (enumC01301u != enumC01301u2) {
                A03(strA00, A00(219, 18, 97), true);
            } else {
                A03(strA00, A00(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION, 23, 66), false);
            }
        }
        return !z;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01311v
    public final EnumC01301u A5f() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01311v
    public final void AEr(EnumC01301u enumC01301u) {
        this.A00 = enumC01301u;
        this.A01 = enumC01301u;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01311v
    public final void AEv(AdError adError) {
        this.A00 = EnumC01301u.A05;
        this.A01 = EnumC01301u.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01311v
    public final void AEz() {
        if (this.A00 != EnumC01301u.A07) {
            A02(this.A00, EnumC01301u.A06);
        }
        this.A00 = EnumC01301u.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01311v
    public final void AF9() {
        if (this.A01 != EnumC01301u.A08) {
            A02(this.A00, EnumC01301u.A09);
        }
        this.A01 = EnumC01301u.A09;
    }
}
