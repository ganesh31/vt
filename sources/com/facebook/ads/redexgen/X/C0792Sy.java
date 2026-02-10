package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Sy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C0792Sy implements InterfaceC0597Lk {
    public static byte[] A0D;
    public int A00;
    public PB A01;
    public AnonymousClass75 A02;
    public String A03;
    public final C0896Xc A04;
    public final InterfaceC0514Ia A05;
    public final InterfaceC0596Lj A06;
    public final M7 A07;
    public final RA A08;
    public final AbstractC0632Mt A0C = new A9(this);
    public final NY A0B = new A8(this);
    public final PO A09 = new A1(this);
    public final AbstractC0673Oj A0A = new AbstractC0673Oj() { // from class: com.facebook.ads.redexgen.X.9m
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.X.C8V
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(P8 p8) {
            this.A00.A07.AB1();
        }
    };

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 38);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A0D = new byte[]{Ev3Constants.Opcode.WRITEF, -29, -30, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITEF, -25, -17, -8, -11, -15, -6, 0, -32, -5, -9, -15, -6, -68, -70, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -107, Ev3Constants.Opcode.OUTPUT_READ, -69, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -67, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.BP2, -69, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.BP1, -68, -69, -69, -74, -75, -73, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, Ev3Constants.Opcode.OUTPUT_READY, -75, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.TIMER_READY, -73, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, -99, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP_SET, -106, Ev3Constants.Opcode.JR_NEQF, -106, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, -103, -2, -15, -20, -19, -9, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE8, 24, 11, 6, 7, 17, -11, 7, 7, 13, -10, 11, 15, 7, -66, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -73, -99, -102, -108};
    }

    public C0792Sy(C0896Xc c0896Xc, M7 m7, InterfaceC0514Ia interfaceC0514Ia, InterfaceC0596Lj interfaceC0596Lj) {
        this.A04 = c0896Xc;
        this.A05 = interfaceC0514Ia;
        this.A07 = m7;
        this.A08 = new RA(c0896Xc);
        this.A08.A0c(new C02466o(c0896Xc));
        this.A08.getEventBus().A03(this.A0C, this.A0B, this.A09, this.A0A);
        this.A06 = interfaceC0596Lj;
        this.A08.setIsFullScreen(true);
        this.A08.setVolume(1.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        interfaceC0596Lj.A3J(this.A08, layoutParams);
        C0600Ln closeButton = new C0600Ln(c0896Xc);
        closeButton.setOnClickListener(new M5(this));
        RelativeLayout.LayoutParams params = closeButton.getDefaultLayoutParams();
        interfaceC0596Lj.A3J(closeButton, params);
    }

    public final void A04(int i) {
        this.A08.setVideoProgressReportIntervalMs(i);
    }

    public final void A05(View view) {
        this.A08.setControlsAnchorView(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void A92(Intent intent, Bundle bundle, C5F c5f) {
        String ctaText = A02(8, 11, 102);
        if (bundle == null) {
            this.A03 = intent.getStringExtra(ctaText);
        } else {
            this.A03 = bundle.getString(ctaText);
        }
        String stringExtra = intent.getStringExtra(A02(19, 18, 33));
        if (stringExtra != null && !stringExtra.isEmpty()) {
            C0675Ol c0675Ol = new C0675Ol(this.A04, stringExtra);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            int i = (int) (16.0f * Kk.A02);
            layoutParams.setMargins(i, i, i, i);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            c0675Ol.setOnClickListener(new M6(this));
            this.A06.A3J(c0675Ol, layoutParams);
        }
        this.A00 = intent.getIntExtra(A02(77, 13, 124), 0);
        this.A02 = new AnonymousClass75(this.A04, this.A05, this.A08, this.A03, intent.getBundleExtra(A02(58, 11, 1)));
        if (IK.A1R(this.A04)) {
            this.A01 = new PB(this.A04, this.A05, this.A08, this.A03, null);
        } else {
            this.A01 = null;
        }
        this.A08.setVideoMPD(intent.getStringExtra(A02(69, 8, 98)));
        this.A08.setVideoURI(intent.getStringExtra(A02(90, 8, 34)));
        int i2 = this.A00;
        if (i2 > 0) {
            this.A08.A0Y(i2);
        }
        if (intent.getBooleanExtra(A02(0, 8, 72), false)) {
            this.A08.A0b(PK.A04, 17);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ABw(boolean z) {
        this.A06.A3u(A02(37, 21, 27), new C0664Nz());
        this.A08.A0W();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ACM(boolean z) {
        this.A06.A3u(A02(37, 21, 27), new NZ());
        if (!this.A08.A0j()) {
            this.A08.A0b(PK.A04, 18);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void AEZ(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final String getCurrentClientToken() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void onDestroy() {
        this.A06.A3u(A02(37, 21, 27), new M0(this.A00, this.A08.getCurrentPositionInMillis()));
        this.A02.A0d(this.A08.getCurrentPositionInMillis());
        PB pb = this.A01;
        if (pb != null) {
            pb.A09();
        }
        this.A08.A0Z(1);
        this.A08.A0V();
    }
}
