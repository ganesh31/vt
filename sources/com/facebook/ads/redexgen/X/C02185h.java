package com.facebook.ads.redexgen.X;

import android.content.Context;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.internal.api.AdCompanionView;
import com.facebook.ads.internal.api.RewardedVideoAdApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C02185h implements RewardedVideoAdApi, Repairable {
    public static byte[] A05;
    public boolean A00;
    public final com.facebook.ads.Ad A01;
    public final AnonymousClass24 A02;
    public final EK A03;
    public final C0896Xc A04;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 4);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.COM_REMOVE, -96, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.UI_BUTTON, -128, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 127, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MOVE16_F, 19, Ev3Constants.Opcode.WRITE16, -32, -14, Ev3Constants.Opcode.MAILBOX_READY, -19, -33, -32, -33, -101, -15, -28, -33, -32, -22, -101, Ev3Constants.Opcode.MAILBOX_READY, -33, -101, -33, -32, -18, -17, -19, -22, -12, -32, -33, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_SET, -66, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.STRINGS, -66, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, -66, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_SET, -26, Ev3Constants.Opcode.COM_READY, -31, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.TIMER_READ_US, -27, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_SET, -34, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.TIMER_READ_US, -30, Ev3Constants.Opcode.COM_WRITEFILE, -34, -26, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, -71, -70, -72, -75, -65, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POWER, -127, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_WRITE};
    }

    public C02185h(Context context, String str, com.facebook.ads.Ad ad) {
        this.A01 = ad;
        this.A04 = C5M.A05(context);
        this.A04.A0E().A2h(AdPlacementType.REWARDED_VIDEO.toString(), str);
        this.A02 = new AnonymousClass24(this.A04, str, this.A01);
        this.A04.A0H(this);
        this.A03 = new EK(this.A02);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C02195i buildLoadAdConfig() {
        return new C02195i(this);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    /* renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final C02205j buildShowAdConfig() {
        return new C02205j();
    }

    public final void A04() {
        if (IK.A1h(this.A04)) {
            return;
        }
        this.A03.A05();
        this.A04.A0E().A2i();
    }

    public final void A05(RewardData rewardData) {
        this.A03.A0A(rewardData);
    }

    public final void A06(RewardedVideoAdListener rewardedVideoAdListener) {
        this.A02.A04 = rewardedVideoAdListener;
        this.A04.A0E().A2a(rewardedVideoAdListener != null);
    }

    public final void A07(@Nullable String str, @Nullable AdExperienceType adExperienceType, boolean z, boolean z2) {
        if (str == null) {
            this.A04.A0E().A2e();
        } else {
            this.A04.A0E().A2d();
        }
        this.A00 = z2;
        this.A03.A09(this.A01, str, adExperienceType, z);
        this.A04.A0E().A2c();
    }

    public final boolean A08(RewardedVideoAd.RewardedVideoShowAdConfig rewardedVideoShowAdConfig) {
        this.A04.A0E().A2n();
        boolean zA0D = this.A03.A0D(this.A01, rewardedVideoShowAdConfig);
        this.A04.A0E().A2m(zA0D);
        return zA0D;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    public final void destroy() {
        JO.A05(A00(136, 7, 66), A00(48, 27, 119), A00(24, 8, 17));
        A04();
    }

    public final void finalize() {
        this.A03.A04();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A02.A0C;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final int getVideoDuration() {
        return this.A02.A00;
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        boolean zA0B = this.A03.A0B();
        this.A04.A0E().A4b(zA0B);
        return zA0B;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final boolean isAdLoaded() {
        return this.A03.A0C();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    public final void loadAd() {
        JO.A05(A00(143, 6, 60), A00(75, 32, 89), A00(8, 8, 108));
        A07(null, null, true, false);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final void loadAd(RewardedVideoAd.RewardedVideoLoadAdConfig rewardedVideoLoadAdConfig) {
        ((C02195i) rewardedVideoLoadAdConfig).A00();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final void registerAdCompanionView(AdCompanionView adCompanionView) {
        if (this.A00 && this.A03.A07() != null) {
            this.A03.A07().A0K(adCompanionView);
        }
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        if (this.A02.A04 != null) {
            this.A02.A04.onError(this.A01, new AdError(2001, A00(32, 16, 5) + L3.A03(this.A02.A0B, th)));
        }
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    @Deprecated
    public final void setExtraHints(ExtraHints extraHints) {
        this.A02.A06 = extraHints.getHints();
        this.A02.A07 = extraHints.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    public final boolean show() {
        JO.A05(A00(149, 4, 94), A00(107, 29, 107), A00(0, 8, 62));
        return A08(new C02205j().withAppOrientation(-1).build());
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final boolean show(RewardedVideoAd.RewardedVideoShowAdConfig rewardedVideoShowAdConfig) {
        JO.A05(A00(149, 4, 94), A00(107, 29, 107), A00(16, 8, 74));
        return A08(rewardedVideoShowAdConfig);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final void unregisterAdCompanionView() {
        if (this.A00 && this.A03.A07() != null) {
            this.A03.A07().A0I();
        }
    }
}
