package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.facebook.ads.MediaViewVideoRenderer;
import com.facebook.ads.NativeAd;
import com.facebook.ads.VideoAutoplayBehavior;
import com.facebook.ads.VideoStartReason;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdViewConstructorParams;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* renamed from: com.facebook.ads.redexgen.X.5R, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C5R implements MediaViewVideoRendererApi {
    public static byte[] A0G;
    public static String[] A0H = {"Ds1OlE9QLNwB", "aoTFD1mdY9qS2iG1b6xBMIzf9BXXSrYm", "osndMvDCAJCV1YpU", "nBivoQhUG9UhcV9idWewaYAmGQw5UcJS", "JB025Vwse6xgHKaH4PdlPsgjNbTaZijW", "Rr8Hg5ZtJOltbAd8rryGswWrdJNm13cq", "EfdUYpEvlCzoAxPYZB8PQhxNy", "DXUiKhR"};
    public static final String A0I;
    public MediaViewVideoRenderer A00;
    public VideoAutoplayBehavior A01;
    public C0896Xc A03;

    @Nullable
    public InterfaceC0533It A04;
    public AB A05;
    public boolean A06;
    public boolean A07;

    @Nullable
    public NativeAd A08;
    public final M9 A0D = new E5(this);
    public final AbstractC0632Mt A0C = new E4(this);
    public final NY A0B = new E3(this);
    public final AbstractC0612Lz A0E = new E2(this);
    public final PO A09 = new E1(this);
    public final AbstractC0578Kr A0F = new E0(this);
    public final AbstractC0673Oj A0A = new C0415Dz(this);
    public C5K A02 = new C5K();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0G = new byte[]{-30, 7, 15, -6, 5, 2, -3, -71, -17, 2, -2, 16, -71, -4, 8, 7, 12, 13, 11, 14, -4, 13, 8, 11, -71, 9, -6, 11, -6, 6, 12, -71, 13, 18, 9, -2, -57, -34, -16, -16, -10, -12, -7, -14, Ev3Constants.Opcode.OUTPUT_POSITION, -8, 0, -2, -1, Ev3Constants.Opcode.OUTPUT_POSITION, -19, -16, Ev3Constants.Opcode.OUTPUT_POSITION, -5, -3, -16, -18, -16, -17, -16, -17, Ev3Constants.Opcode.OUTPUT_POSITION, -19, 4, Ev3Constants.Opcode.OUTPUT_POSITION, -20, Ev3Constants.Opcode.OUTPUT_POSITION, -18, -20, -9, -9, Ev3Constants.Opcode.OUTPUT_POSITION, -1, -6, Ev3Constants.Opcode.OUTPUT_POSITION, -16, -7, -14, -20, -14, -16, -34, -16, -16, -10, -73, Ev3Constants.Opcode.OUTPUT_POSITION, -20, -7, -17, Ev3Constants.Opcode.OUTPUT_POSITION, -15, -6, -9, -9, -6, 2, -16, -17, Ev3Constants.Opcode.OUTPUT_POSITION, -19, 4, Ev3Constants.Opcode.OUTPUT_POSITION, -20, Ev3Constants.Opcode.OUTPUT_POSITION, -18, -20, -9, -9, Ev3Constants.Opcode.OUTPUT_POSITION, -1, -6, Ev3Constants.Opcode.OUTPUT_POSITION, -17, -12, -2, -16, -7, -14, -20, -14, -16, -34, -16, -16, -10, -71, -27, -22, -12, -26, -17, -24, -30, -24, -26, Ev3Constants.Opcode.COM_SET, -26, -26, -20, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -28, -30, -19, -19, -26, -27, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -8, -22, -11, -23, -16, -10, -11, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -26, -17, -24, -30, -24, -26, Ev3Constants.Opcode.COM_SET, -26, -26, -20, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, 5, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT16, 5, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.CP_LTEQ8, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_GTEQ16, 5, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ8, 19};
    }

    static {
        A02();
        A0I = MediaViewVideoRenderer.class.getSimpleName();
    }

    public final void A03() {
        this.A00.pause(false);
        this.A05.setClientToken(null);
        this.A05.setVideoMPD(null);
        this.A05.setVideoURI((Uri) null);
        this.A05.setVideoCTA(null);
        this.A05.setNativeAd(null);
        this.A01 = VideoAutoplayBehavior.DEFAULT;
        NativeAd nativeAd = this.A08;
        if (nativeAd != null) {
            C0808Tp.A0L(nativeAd.getInternalNativeAd()).A1c(false, false);
        }
        this.A08 = null;
        InterfaceC0533It interfaceC0533It = this.A04;
        if (interfaceC0533It != null) {
            interfaceC0533It.AFh();
        }
    }

    public final void A04(NativeAd nativeAd) {
        this.A08 = nativeAd;
        C0896Xc c0896XcA11 = ((C0808Tp) nativeAd.getInternalNativeAd()).A11();
        C0896Xc adObjectContext = this.A03;
        adObjectContext.A0G(c0896XcA11);
        C5S c5s = (C5S) nativeAd.getNativeAdApi();
        this.A05.setClientToken(C0808Tp.A0L(nativeAd.getInternalNativeAd()).A1B());
        this.A05.setVideoMPD(c5s.A01());
        this.A05.setVideoURI(c5s.A02());
        C0976a7 c0976a7A0y = C0808Tp.A0L(nativeAd.getInternalNativeAd()).A0y();
        if (c0976a7A0y != null) {
            this.A05.setVideoProgressReportIntervalMs(c0976a7A0y.A0B());
        }
        this.A05.setVideoCTA(nativeAd.getAdCallToAction());
        this.A05.setNativeAd(nativeAd);
        this.A01 = c5s.getVideoAutoplayBehavior();
        InterfaceC0533It interfaceC0533It = this.A04;
        if (interfaceC0533It != null) {
            interfaceC0533It.AF2(nativeAd);
        }
    }

    public final void A05(InterfaceC0514Ia interfaceC0514Ia) {
        this.A05.setAdEventManager(interfaceC0514Ia);
    }

    public final void A06(@Nullable InterfaceC0533It interfaceC0533It) {
        this.A04 = interfaceC0533It;
    }

    public final void A07(@Nullable InterfaceC0605Ls interfaceC0605Ls) {
        this.A05.setListener(interfaceC0605Ls);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void destroy() {
        this.A05.A0V();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void disengageSeek(VideoStartReason videoStartReason) {
        if (!this.A06) {
            boolean zIsDebugBuild = AdInternalSettings.isDebugBuild();
            if (A0H[6].length() != 25) {
                throw new RuntimeException();
            }
            String[] strArr = A0H;
            strArr[0] = "WtsbSHtQErqq";
            strArr[2] = "XLMSbaKAMNULMDv3";
            if (zIsDebugBuild) {
                Log.w(A0I, A01(WorkQueueKt.MASK, 40, 5));
                return;
            }
            return;
        }
        this.A06 = false;
        if (this.A07) {
            this.A05.A0b(LH.A00(videoStartReason), 3);
        }
        this.A00.onSeekDisengaged();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void engageSeek() {
        if (this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.w(A0I, A01(167, 40, 105));
            }
        } else {
            this.A06 = true;
            this.A07 = Q7.A0A.equals(this.A05.getState());
            this.A05.A0e(false, 1);
            this.A00.onSeekEngaged();
        }
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this.A02;
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    @IntRange(from = 0)
    public final int getCurrentTimeMs() {
        return this.A05.getCurrentPositionInMillis();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    @IntRange(from = 0)
    public final int getDuration() {
        return this.A05.getDuration();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final View getVideoView() {
        return this.A05.getVideoView();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getVolume() {
        return this.A05.getVolume();
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void initialize(AdViewConstructorParams adViewConstructorParams, MediaViewVideoRenderer mediaViewVideoRenderer) {
        C0896Xc c0896XcA02;
        this.A00 = mediaViewVideoRenderer;
        Context context = adViewConstructorParams.getContext();
        if (context instanceof C0896Xc) {
            c0896XcA02 = (C0896Xc) context;
        } else {
            c0896XcA02 = C5M.A02(context);
        }
        this.A03 = c0896XcA02;
        int initializationType = adViewConstructorParams.getInitializationType();
        if (initializationType == 0) {
            this.A05 = new AB(c0896XcA02);
        } else if (initializationType == 1) {
            this.A05 = new AB(c0896XcA02, adViewConstructorParams.getAttributeSet());
        } else if (initializationType == 2) {
            this.A05 = new AB(c0896XcA02, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleAttr());
        } else if (initializationType == 3) {
            this.A05 = new AB(c0896XcA02, adViewConstructorParams.getAttributeSet(), adViewConstructorParams.getDefStyleRes());
        } else {
            throw new IllegalArgumentException(A01(0, 37, 29));
        }
        this.A05.setEnableBackgroundVideo(mediaViewVideoRenderer.shouldAllowBackgroundPlayback());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.A05.setLayoutParams(layoutParams);
        this.A02.addView(this.A05, -1, layoutParams);
        EnumC0576Kp.A04(this.A05, EnumC0576Kp.A0A);
        this.A05.getEventBus().A03(this.A0D, this.A0C, this.A0B, this.A0E, this.A09, this.A0F, this.A0A);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void pause(boolean z) {
        this.A05.A0e(z, 2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void play(VideoStartReason videoStartReason) {
        this.A05.A0b(LH.A00(videoStartReason), 2);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void seekTo(@IntRange(from = 0) int i) {
        if (!this.A06) {
            if (AdInternalSettings.isDebugBuild()) {
                Log.w(A0I, A01(37, 90, 15));
                return;
            }
            return;
        }
        this.A05.A0Y(i);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final void setVolume(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.A05.setVolume(f);
    }

    @Override // com.facebook.ads.internal.api.MediaViewVideoRendererApi
    public final boolean shouldAutoplay() {
        AB ab = this.A05;
        if (ab == null || ab.getState() == Q7.A06) {
            return false;
        }
        return this.A01 == VideoAutoplayBehavior.ON || this.A01 == VideoAutoplayBehavior.DEFAULT;
    }
}
