package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: assets/audience_network.dex */
public final class AB extends RA {
    public static byte[] A0F;
    public static final String A0G;

    @Nullable
    public Uri A00;

    @Nullable
    public NativeAd A01;
    public InterfaceC0514Ia A02;

    @Nullable
    public InterfaceC0605Ls A03;

    @Nullable
    public PB A04;

    @Nullable
    public AnonymousClass75 A05;

    @Nullable
    public String A06;

    @Nullable
    public String A07;

    @Nullable
    public String A08;
    public final AnonymousClass16 A09;
    public final C0896Xc A0A;
    public final PO A0B;
    public final NY A0C;
    public final AbstractC0632Mt A0D;
    public final String A0E;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0F = new byte[]{Ev3Constants.Opcode.JR_GTEQ32, -104, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, -104, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -101, -96, -100, Ev3Constants.Opcode.OUTPUT_SPEED, -102, -100, Ev3Constants.Opcode.TIMER_WAIT, -100, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.JR_GTEQ8, -102, Ev3Constants.Opcode.OUTPUT_POSITION, -96, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -96, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.UI_DRAW, -104, Ev3Constants.Opcode.OUTPUT_RESET, -100, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TEST, -100, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_POSITION, -97, -104, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.CP_LTEQF, -96, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.CP_LTEQF, -96, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_SPEED, -101, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_START, -96, -101, Ev3Constants.Opcode.UI_DRAW, -104, Ev3Constants.Opcode.OUTPUT_SPEED, -96, -99, -100, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.CP_LTEQF, -99, -96, Ev3Constants.Opcode.OUTPUT_STOP, -100, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -32, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GT8, -100, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.BP_SET, -107, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.BP_SET, -101, -98, -106, -103, -110, Ev3Constants.Opcode.JR_NEQ16, -103, -105, -104, Ev3Constants.Opcode.CP_LT8, -105, Ev3Constants.Opcode.BP1, -104, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP1, -110, -104, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP1, -110, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MATH, -106, -105, -104, Ev3Constants.Opcode.JR_NEQ16, -103, -105, -104, Ev3Constants.Opcode.CP_LT8, -105, Ev3Constants.Opcode.BP1, -104, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP1, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_LT8, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -106, Ev3Constants.Opcode.CP_LT8, -105, Ev3Constants.Opcode.BP1, -104, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP1, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MATH, -106, -105, -104, -16, -3, -18, -16, -14, 3, -8, 5, -8, 3, 8, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -71, -74, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -69, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -68, -72, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -69, -7, -22, -5, -4, -14, -9, -16, -107, -105, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.RANDOM, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.JR_LTEQ8, -105, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP2, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -103, Ev3Constants.Opcode.TIMER_READY, -103, Ev3Constants.Opcode.RANDOM, -108, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.BP2, -98, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_POWER, -65, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, -22, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_WRITE, -29, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_APPEND, -72, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_LTEQF, -127, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.JR_GTEQF, 127, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.COM_READDATA, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -3, -16, -21, -20, -10, -26, -5, -16, -12, -20, -26, -9, -10, -13, -13, -16, -11, -18, -26, -16, -11, -5, -20, -7, -3, -24, -13, Ev3Constants.Opcode.OUTPUT_TEST, -100, -104, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STOP, -104};
    }

    static {
        A03();
        A0G = AB.class.getSimpleName();
    }

    public AB(C0896Xc c0896Xc) {
        super(c0896Xc);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new AW(this);
        this.A0C = new AT(this);
        this.A0B = new AC(this);
        this.A09 = new AnonymousClass16(this, c0896Xc);
        this.A0A = c0896Xc;
        A02();
    }

    public AB(C0896Xc c0896Xc, AttributeSet attributeSet) {
        super(c0896Xc, attributeSet);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new AW(this);
        this.A0C = new AT(this);
        this.A0B = new AC(this);
        this.A09 = new AnonymousClass16(this, c0896Xc);
        this.A0A = c0896Xc;
        A02();
    }

    public AB(C0896Xc c0896Xc, AttributeSet attributeSet, int i) {
        super(c0896Xc, attributeSet, i);
        this.A0E = UUID.randomUUID().toString();
        this.A0D = new AW(this);
        this.A0C = new AT(this);
        this.A0B = new AC(this);
        this.A09 = new AnonymousClass16(this, c0896Xc);
        this.A0A = c0896Xc;
        A02();
    }

    private void A02() {
        getEventBus().A03(this.A0D, this.A0C, this.A0B);
    }

    private void A04(Intent intent) {
        if (this.A05 == null) {
            A05(A01(114, 25, 19));
            return;
        }
        if (this.A00 == null && this.A08 == null) {
            A05(A01(139, 37, 19));
            return;
        }
        intent.putExtra(A01(237, 18, 83), this.A07);
        intent.putExtra(A01(322, 8, 34), EnumC0548Jj.A07);
        intent.putExtra(A01(287, 8, 81), this.A00.toString());
        String strA01 = this.A06;
        if (strA01 == null) {
            strA01 = A01(0, 0, 39);
        }
        intent.putExtra(A01(187, 11, 60), strA01);
        intent.putExtra(A01(266, 8, 99), this.A08);
        intent.putExtra(A01(205, 24, 20), Kk.A00(this.A0A));
        intent.putExtra(A01(274, 13, 1), getCurrentPositionInMillis());
        intent.putExtra(A01(229, 8, 74), this.A0E);
        intent.putExtra(A01(255, 11, 80), this.A05.A0W());
        intent.putExtra(A01(295, 27, 118), getVideoProgressReportIntervalMs());
        intent.addFlags(Declaration.IS_DYNAMIC);
    }

    private void A05(String str) {
        this.A0A.A07().A9C(A01(198, 7, 120), C02717s.A27, new C02727t(AdErrorType.PARSER_FAILURE.getDefaultErrorMessage(), A01(90, 7, 93) + str));
        if (AdInternalSettings.isDebugBuild()) {
            Log.w(A0G, str);
        }
    }

    public final void A0m() {
        NativeAd nativeAd = this.A01;
        if (nativeAd != null) {
            nativeAd.onCtaBroadcast();
        }
    }

    public final void A0n() {
        AdActivityIntent adActivityIntentA04 = KG.A04(this.A0A);
        A04(adActivityIntentA04);
        try {
            A0e(false, 6);
            setVisibility(8);
            KG.A09(this.A0A, adActivityIntentA04);
        } catch (Exception e) {
            this.A0A.A07().A9C(A01(176, 11, 126), C02717s.A0D, new C02727t(e));
            Log.e(A01(97, 17, 22), A01(0, 90, 38), e);
        }
    }

    @Nullable
    public InterfaceC0605Ls getListener() {
        return this.A03;
    }

    public String getUniqueId() {
        return this.A0E;
    }

    @Override // com.facebook.ads.redexgen.X.RA, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A09.A02();
    }

    @Override // com.facebook.ads.redexgen.X.RA, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.A09.A03();
        super.onDetachedFromWindow();
    }

    public void setAdEventManager(InterfaceC0514Ia interfaceC0514Ia) {
        this.A02 = interfaceC0514Ia;
    }

    public void setClientToken(@Nullable String str) {
        AnonymousClass75 anonymousClass75;
        PB pb = this.A04;
        if (pb != null) {
            pb.A0A();
        }
        AnonymousClass75 anonymousClass752 = this.A05;
        if (anonymousClass752 != null) {
            anonymousClass752.A0g();
        }
        this.A06 = str;
        PB pb2 = null;
        if (str != null) {
            anonymousClass75 = new AnonymousClass75(this.A0A, this.A02, this, str);
        } else {
            anonymousClass75 = null;
        }
        this.A05 = anonymousClass75;
        if (IK.A1R(this.A0A)) {
            if (str != null) {
                pb2 = new PB(this.A0A, this.A02, this, str, null);
            }
            this.A04 = pb2;
            return;
        }
        this.A04 = null;
    }

    public void setEnableBackgroundVideo(boolean z) {
        super.A0D.setBackgroundPlaybackEnabled(z);
    }

    public void setListener(@Nullable InterfaceC0605Ls interfaceC0605Ls) {
        this.A03 = interfaceC0605Ls;
    }

    public void setNativeAd(@Nullable NativeAd nativeAd) {
        this.A01 = nativeAd;
    }

    public void setVideoCTA(@Nullable String str) {
        this.A07 = str;
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public void setVideoMPD(@Nullable String str) {
        if (str != null && this.A05 == null) {
            A05(A01(114, 25, 19));
        } else {
            this.A08 = str;
            super.setVideoMPD(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.RA
    public void setVideoURI(@Nullable Uri uri) {
        if (uri != null && this.A05 == null) {
            A05(A01(114, 25, 19));
        } else {
            this.A00 = uri;
            super.setVideoURI(uri);
        }
    }
}
