package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.AdSettings;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.EnumSet;

/* renamed from: com.facebook.ads.redexgen.X.1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01251p {
    public static String[] A0D = {"erlsxJKV5RGKo0fyhsjft4C8myFkBTFD", "xxCOSS58nTJL4g358MAx2boWparhVsnt", "50HA7KO7TX73z1", "kwTSvTyvqMkAeNvnsZNufhK8xoNKpC5A", "CvvJJ5wn5WoPjh", "PJeUG8MSArG13FCqdbuWaTyquTMQa3YW", "KbVXHt7uQSAfPtAdYM2eE220TAgmiqZ3", "QWgxf2msfb1fWKXeTjGnwNJbVHOPLzwf"};
    public int A00;
    public long A01;

    @Nullable
    public RewardData A02;

    @Nullable
    public EnumC0532Is A03;

    @Nullable
    public String A04;

    @Nullable
    public String A05;
    public boolean A06;
    public final JD A07;
    public final JF A08;
    public final String A09;

    @Nullable
    public final EnumSet<CacheFlag> A0A;
    public final int A0B;
    public final AdPlacementType A0C;

    public C01251p(String str, JF jf, AdPlacementType adPlacementType, JD jd, int i) {
        this(str, jf, adPlacementType, jd, i, EnumSet.of(CacheFlag.NONE));
    }

    public C01251p(String str, JF jf, AdPlacementType adPlacementType, JD jd, int i, @Nullable EnumSet<CacheFlag> cacheFlags) {
        this.A09 = str;
        this.A0C = adPlacementType;
        this.A07 = jd;
        this.A0B = i;
        this.A0A = cacheFlags;
        this.A08 = jf;
        this.A00 = -1;
    }

    public final AdPlacementType A00() {
        AdPlacementType adPlacementType = this.A0C;
        if (adPlacementType != null) {
            return adPlacementType;
        }
        JD jd = this.A07;
        if (jd == null) {
            return AdPlacementType.NATIVE;
        }
        if (jd == JD.A07) {
            return AdPlacementType.INTERSTITIAL;
        }
        return AdPlacementType.BANNER;
    }

    public final C0540Ja A01(C0896Xc c0896Xc, JK jk, @Nullable AdExperienceType adExperienceType) {
        C0584Kx c0584Kx;
        String adTypeString;
        String str = this.A09;
        JD jd = this.A07;
        if (jd != null) {
            c0584Kx = new C0584Kx(jd.A03(), this.A07.A02());
        } else {
            c0584Kx = null;
        }
        JF jf = this.A08;
        if (AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT) {
            adTypeString = AdSettings.getTestAdType().getAdTypeString();
        } else {
            adTypeString = null;
        }
        C0540Ja c0540Ja = new C0540Ja(c0896Xc, str, c0584Kx, jf, adTypeString, this.A0B, AdSettings.isTestMode(c0896Xc), AdSettings.isMixedAudience(), jk, L3.A01(IK.A0I(c0896Xc)), this.A04, adExperienceType != null ? adExperienceType.getAdExperienceType() : null);
        String[] strArr = A0D;
        if (strArr[2].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[0] = "1YKhexqCB6oyofjWexJTrFb8PReFz0lW";
        strArr2[3] = "PDYLpd11u8hpbIrKg4rw9QV8MRNrtAlX";
        return c0540Ja;
    }

    public final void A02(int i) {
        this.A00 = i;
    }

    public final void A03(long j) {
        this.A01 = j;
    }

    public final void A04(@Nullable RewardData rewardData) {
        this.A02 = rewardData;
    }

    public final void A05(@Nullable EnumC0532Is enumC0532Is) {
        this.A03 = enumC0532Is;
    }

    public final void A06(@Nullable String str) {
        this.A04 = str;
    }

    public final void A07(@Nullable String str) {
        this.A05 = str;
    }

    public final void A08(boolean z) {
        this.A06 = z;
    }
}
