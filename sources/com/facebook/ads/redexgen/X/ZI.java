package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.EnumSet;

/* loaded from: assets/audience_network.dex */
public final class ZI implements InterfaceC01331x {
    public static byte[] A0B;
    public static String[] A0C = {"Q9RghtL5kPMxXUG2hlpmHrVaJwYYGwGq", "TIO3FaU0Mikock0w3rckrPhiuYRMfGhJ", "k6SAISDvmHdOF1rkjeEeymm6HvDlJVR0", "eDRhFd25R2oFsFg27vb0d5UADzs1KoZv", "MaVPWgska1IH7XOKtPwNB8GdxIWUIxDt", "dS1g8OO0fBonmOwqVSSlXi39LbvMIXQb", "JdFW5Fpsu4G", "QGzwgj8zvaLwI8"};
    public static final String A0D;

    @Nullable
    public InterstitialAd A01;

    @Nullable
    public AbstractC0961Zs A02;

    @Nullable
    public C0434Es A03;

    @Nullable
    public YN A04;
    public boolean A06;
    public boolean A07;
    public final C0896Xc A08;
    public final InterstitialAdExtendedListener A09;
    public final AnonymousClass20 A0A;
    public long A00 = -1;
    public LD A05 = new LD();

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 110);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0B = new byte[]{Ev3Constants.Opcode.MEMORY_USAGE, -14, Ev3Constants.Opcode.OUTPUT_POWER, -27, -24, Ev3Constants.Opcode.OUTPUT_POWER, -16, -13, -27, -24, Ev3Constants.Opcode.OUTPUT_POWER, -19, -9, Ev3Constants.Opcode.OUTPUT_POWER, -27, -16, -10, -23, -27, -24, -3, Ev3Constants.Opcode.OUTPUT_POWER, -19, -14, Ev3Constants.Opcode.OUTPUT_POWER, -12, -10, -13, -21, -10, -23, -9, -9, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.MAILBOX_CLOSE, -13, -7, Ev3Constants.Opcode.OUTPUT_POWER, -9, -20, -13, -7, -16, -24, Ev3Constants.Opcode.OUTPUT_POWER, -5, -27, -19, -8, Ev3Constants.Opcode.OUTPUT_POWER, -22, -13, -10, Ev3Constants.Opcode.OUTPUT_POWER, -27, -24, Ev3Constants.Opcode.COM_READY, -13, -27, -24, -23, -24, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POWER, -8, -13, Ev3Constants.Opcode.OUTPUT_POWER, -26, -23, Ev3Constants.Opcode.OUTPUT_POWER, -25, -27, -16, -16, -23, -24, -4, Ev3Constants.Opcode.OR16, 39, 24, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, 39, 28, 39, 28, 20, 31, Ev3Constants.Opcode.COM_GET, 31, Ev3Constants.Opcode.OR32, 20, 23, Ev3Constants.Opcode.COM_GET, 22, 20, 31, 31, 24, 23, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.XOR32, 27, 28, 31, 24, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.AND32, 27, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.XOR32, 28, Ev3Constants.Opcode.OR16, 26, Ev3Constants.Opcode.COM_GET, 28, Ev3Constants.Opcode.OR16, 39, 24, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, 39, 28, 39, 28, 20, 31, -31, 13, 28, 21};
    }

    static {
        A0B();
        A0D = ZI.class.getSimpleName();
    }

    public ZI(AnonymousClass20 anonymousClass20, AnonymousClass27 anonymousClass27, String str) {
        this.A0A = anonymousClass20;
        this.A08 = anonymousClass20.A05();
        this.A09 = new Z9(str, anonymousClass27, this);
    }

    public final long A0E() {
        C0434Es c0434Es = this.A03;
        if (c0434Es != null) {
            return c0434Es.A0D();
        }
        return -1L;
    }

    public final void A0F() {
        C0434Es c0434Es = this.A03;
        if (c0434Es != null) {
            c0434Es.A0O(new ZJ(this));
            this.A03.A0T(true);
            this.A03 = null;
            this.A07 = false;
            this.A06 = false;
        }
    }

    public final void A0G() {
        YN yn = this.A04;
        if (yn != null) {
            yn.A02();
        }
    }

    public final void A0H(AdCompanionView adCompanionView) {
        AbstractC0961Zs abstractC0961Zs;
        this.A04 = (YN) adCompanionView.getAdCompanionViewApi();
        C0896Xc c0896Xc = this.A08;
        if (c0896Xc != null && (abstractC0961Zs = this.A02) != null) {
            this.A04.A03(c0896Xc, abstractC0961Zs);
        }
    }

    public final void A0I(@Nullable EnumSet<CacheFlag> enumSet, @Nullable String str) {
        String strA02;
        this.A00 = System.currentTimeMillis();
        if (!this.A07 && this.A03 != null) {
            Log.w(A0D, A0A(0, 78, 22));
        }
        this.A07 = false;
        if (this.A06 && !IK.A0g(this.A08)) {
            this.A08.A07().A9C(A0A(130, 3, 62), C02717s.A0L, new C02727t(A0A(78, 52, 69)));
            AdErrorType adErrorType = AdErrorType.LOAD_CALLED_WHILE_SHOWING_AD;
            this.A08.A0E().A2b(LC.A01(this.A00), adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
            this.A09.onError(this.A0A.A01(), new AdError(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage()));
            return;
        }
        C0434Es c0434Es = this.A03;
        if (c0434Es != null) {
            c0434Es.A0O(new ZN(this));
            this.A03.A0J();
            this.A03 = null;
        }
        C01251p c01251p = new C01251p(this.A0A.A09(), JH.A00(this.A08.getResources().getDisplayMetrics()), AdPlacementType.INTERSTITIAL, JD.A07, 1, enumSet);
        if (IK.A1x(this.A08) && (strA02 = KU.A02(this.A08, this.A0A.A07())) != null) {
            AnonymousClass20 anonymousClass20 = this.A0A;
            if (A0C[6].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[3] = "6YCA3PHZSlLj0jmN2b2hvaW99ZyRMwjh";
            strArr[5] = "7PoIPIeUN8KAt8vfreK3c69iBAU82q7R";
            anonymousClass20.A0H(strA02);
        }
        c01251p.A06(this.A0A.A07());
        c01251p.A07(this.A0A.A08());
        c01251p.A04(this.A0A.A03());
        this.A03 = new C0434Es(this.A08, c01251p);
        this.A03.A0O(new ZK(this));
        this.A03.A0R(str);
    }

    public final boolean A0J() {
        C0434Es c0434Es = this.A03;
        return c0434Es == null || c0434Es.A0U();
    }

    public final boolean A0K() {
        return this.A07;
    }

    public final boolean A0L() {
        AdError adError = AdError.SHOW_CALLED_BEFORE_LOAD_ERROR;
        if (!this.A07) {
            this.A08.A0E().A2b(LC.A01(this.A00), adError.getErrorCode(), adError.getErrorMessage());
            this.A09.onError(this.A0A.A01(), adError);
            return false;
        }
        C0434Es c0434Es = this.A03;
        if (c0434Es == null) {
            this.A08.A07().A9C(A0A(130, 3, 62), C02717s.A0S, new C02727t(AdErrorType.INTERSTITIAL_CONTROLLER_IS_NULL.getDefaultErrorMessage()));
            this.A08.A0E().A2b(LC.A01(this.A00), adError.getErrorCode(), adError.getErrorMessage());
            this.A09.onError(this.A0A.A01(), adError);
            return false;
        }
        c0434Es.A0I();
        this.A06 = true;
        this.A07 = false;
        return true;
    }
}
