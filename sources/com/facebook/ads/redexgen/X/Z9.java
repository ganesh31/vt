package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class Z9 extends AnonymousClass25 implements InterstitialAdExtendedListener {
    public static byte[] A01;
    public final ZI A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-68, Ev3Constants.Opcode.ARRAY, -57, Ev3Constants.Opcode.COM_WRITEDATA, -72, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, -74, Ev3Constants.Opcode.ARRAY_WRITE, -73, -72, Ev3Constants.Opcode.COM_WRITEDATA, -66, -72, Ev3Constants.Opcode.WRITE8, -103, -100, -101, -108, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -106, -101, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.RANDOM, -103, -106, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -106, -100, -101, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -106, -102, -110, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -104, -110, Ev3Constants.Opcode.OUTPUT_START, 15, 16, 14, 27, 1, 14, 14, 11, 14, 27, 9, 1, 15, 15, -3, 3, 1, 27, 7, 1, 21};
    }

    public Z9(String str, AnonymousClass27 anonymousClass27, ZI zi) {
        super(str, anonymousClass27);
        this.A00 = zi;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(com.facebook.ads.Ad ad) {
        super.A00.ABk(1024, this.A01, null);
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(com.facebook.ads.Ad ad) {
        Bundle bundle = new Bundle();
        bundle.putLong(A00(18, 26, 0), this.A00.A0E());
        super.A00.ABk(PointerIconCompat.TYPE_GRAB, this.A01, bundle);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(com.facebook.ads.Ad ad, AdError adError) {
        Bundle bundle = new Bundle();
        bundle.putString(A00(44, 21, 111), adError.getErrorMessage());
        bundle.putInt(A00(0, 18, 38), adError.getErrorCode());
        super.A00.ABk(1023, this.A01, bundle);
    }

    @Override // com.facebook.ads.InterstitialAdExtendedListener
    public final void onInterstitialActivityDestroyed() {
        super.A00.ABk(1026, this.A01, null);
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDismissed(com.facebook.ads.Ad ad) {
        super.A00.ABk(1022, this.A01, null);
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDisplayed(com.facebook.ads.Ad ad) {
        super.A00.ABk(PointerIconCompat.TYPE_GRABBING, this.A01, null);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(com.facebook.ads.Ad ad) {
        super.A00.ABk(InputDeviceCompat.SOURCE_GAMEPAD, this.A01, null);
    }

    @Override // com.facebook.ads.RewardedAdListener
    public final void onRewardedAdCompleted() {
        super.A00.ABk(3000, this.A01, null);
    }

    @Override // com.facebook.ads.RewardedAdListener
    public final void onRewardedAdServerFailed() {
        super.A00.ABk(AuthApiStatusCodes.AUTH_API_CLIENT_ERROR, this.A01, null);
    }

    @Override // com.facebook.ads.RewardedAdListener
    public final void onRewardedAdServerSucceeded() {
        super.A00.ABk(3001, this.A01, null);
    }
}
