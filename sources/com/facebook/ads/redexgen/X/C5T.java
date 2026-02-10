package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import com.facebook.ads.NativeAdScrollView;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.NativeAdsManager;
import com.facebook.ads.internal.api.NativeAdScrollViewApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5T, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C5T implements NativeAdScrollViewApi {
    public static byte[] A07;
    public final int A00;

    @Nullable
    public final NativeAdScrollView.AdViewProvider A01;

    @Nullable
    public final NativeAdView.Type A02;
    public final NativeAdViewAttributes A03;
    public final NativeAdsManager A04;
    public final Y3 A05;
    public final C0896Xc A06;

    static {
        A07();
    }

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A07 = new byte[]{Ev3Constants.Opcode.ARRAY_READ, -21, -23, -22, -106, -26, -24, -27, -20, -33, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, -106, Ev3Constants.Opcode.COM_WRITEFILE, -106, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEFILE, -22, -33, -20, Ev3Constants.Opcode.MAILBOX_TEST, -73, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.MAILBOX_TEST, -19, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.READ32, -17, -26, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_RESET, -106, -73, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.MAILBOX_TEST, -19, Ev3Constants.Opcode.FILENAME, -24, -27, -20, -33, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, -24, -106, -27, -24, -106, Ev3Constants.Opcode.COM_WRITEFILE, -106, -28, Ev3Constants.Opcode.COM_WRITEFILE, -22, -33, -20, Ev3Constants.Opcode.MAILBOX_TEST, -73, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE8, -33, Ev3Constants.Opcode.MAILBOX_TEST, -19, -66, Ev3Constants.Opcode.MAILBOX_TEST, -33, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, -22, -70, -26, -106, Ev3Constants.Opcode.OUTPUT_TEST, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -69, -107, Ev3Constants.Opcode.OUTPUT_TEST, -74, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -70, Ev3Constants.Opcode.JR_GT8, -74, -73, -68, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -73, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_POWER};
    }

    public C5T(NativeAdScrollView nativeAdScrollView, Context context, NativeAdsManager nativeAdsManager, @Nullable NativeAdScrollView.AdViewProvider adViewProvider, int i, @Nullable NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes, int i2) throws Resources.NotFoundException {
        if (nativeAdsManager.isLoaded()) {
            if (type != null || adViewProvider != null || i > 0) {
                this.A06 = C5M.A02(context);
                this.A04 = nativeAdsManager;
                this.A03 = nativeAdViewAttributes;
                this.A01 = adViewProvider;
                this.A02 = type;
                this.A00 = i2;
                Y4 y4 = new Y4(this);
                this.A05 = new Y3(context);
                if (this.A02 == null) {
                    if (i > 0) {
                        this.A05.A00(((int) Kk.A02) * i);
                    }
                } else {
                    this.A05.A00((int) (Kk.A02 * this.A02.getHeight()));
                }
                this.A05.setAdapter(y4);
                setInset(20);
                y4.A0D();
                nativeAdScrollView.addView(this.A05);
                return;
            }
            throw new IllegalArgumentException(A06(0, 74, 85));
        }
        throw new IllegalStateException(A06(74, 27, 39));
    }

    @Override // com.facebook.ads.internal.api.NativeAdScrollViewApi
    public final void setInset(int i) {
        if (i > 0) {
            float f = Kk.A02;
            float density = i;
            int insetDp = Math.round(density * f);
            this.A05.setPadding(insetDp, 0, insetDp, 0);
            float density2 = i / 2;
            this.A05.setPageMargin(Math.round(density2 * f));
            this.A05.setClipToPadding(false);
        }
    }
}
