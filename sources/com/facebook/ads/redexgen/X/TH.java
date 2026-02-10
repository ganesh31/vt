package com.facebook.ads.redexgen.X;

import android.R;
import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.WorkQueueKt;

@TargetApi(19)
/* loaded from: assets/audience_network.dex */
public final class TH implements InterfaceC0597Lk {
    public static byte[] A0C;
    public static String[] A0D = {"VjNTozFJBHBTAbZvfj55MfAwGP9LBSf6", "Pq0aBOwFzXTv3d8c4kUbGJ29Dl7JaeBe", "6Jh9GB1FdSmhvo4jirjJmKwQUVM2B32M", "TGGBgusTs1FvyAgmLwAY3Gsc6eBuJSRW", "x90wDNv6CtBtNBa5WCDyDNAaFj8t5cCY", "GDNjvFSJPJLifqCEdIwxfegvvEeKItWd", "ZGbO0A4ZRQBBFZeQfXm02pkO19XETszh", "zRbEM6nv1u3uOOYe"};
    public static final String A0E;
    public long A00;
    public String A02;
    public String A03;
    public final C5F A07;
    public final InterfaceC0514Ia A08;
    public final C0625Mm A09;
    public final C0626Mn A0A;
    public final C0784Sq A0B;
    public final C5D A06 = new TK(this);
    public boolean A05 = true;
    public long A01 = -1;
    public boolean A04 = true;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0D;
            if (strArr[1].charAt(18) == strArr[4].charAt(18)) {
                throw new RuntimeException();
            }
            A0D[7] = "WrA4t0RN";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 62);
            i4++;
        }
    }

    public static void A04() {
        A0C = new byte[]{Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP0, -107, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.BP0, -68, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.BP0, -70, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_READY, -4, 31, 17, 20, Ev3Constants.Opcode.COM_READY, -10, 25, 30, 25, 35, 24, Ev3Constants.Opcode.COM_READY, 4, 25, 29, 21, -22, Ev3Constants.Opcode.COM_READY, -98, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -32, 3, -11, -8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -25, 8, -11, 6, 8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -24, -3, 1, -7, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -101, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -29, -10, 4, 1, 0, -1, 4, -10, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.COM_REMOVE, -1, -11, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -27, -6, -2, -10, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -57, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_CLOSE, -22, Ev3Constants.Opcode.MAILBOX_CLOSE, 16, 32, Ev3Constants.Opcode.INIT_BYTES, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MAILBOX_CLOSE, 15, Ev3Constants.Opcode.OR32, 30, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MAILBOX_CLOSE, 17, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.OR32, -9, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.MAILBOX_WRITE, -21, -7, -7, -17, -11, -12, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.WRITE8, -17, -12, -17, -7, -18, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.MAILBOX_READ, -17, -13, -21, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_NEQ32, 127, Ev3Constants.Opcode.JR_NEQ32, -102, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, -74, -66, -73, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_START, -69, -65, -73, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_WRITE, -97, -57, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, 9, 25, 22, 30, 26, 12, 25, -4, -7, -13, 24, Ev3Constants.Opcode.OR16, 30, 26, 35, Ev3Constants.Opcode.XOR16, 9, Ev3Constants.Opcode.AND8, 32, 26, 35, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITE32, -57, Ev3Constants.Opcode.COM_SET, -74, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITEF, -57};
    }

    static {
        A04();
        A0E = TH.class.getSimpleName();
    }

    public TH(C5F c5f, C0896Xc c0896Xc, InterfaceC0514Ia interfaceC0514Ia, InterfaceC0596Lj interfaceC0596Lj) {
        C0784Sq c0784Sq;
        this.A07 = c5f;
        this.A08 = interfaceC0514Ia;
        int i = (int) (Kk.A02 * 2.0f);
        TJ tj = new TJ(this, interfaceC0596Lj);
        if (c0896Xc.A0D() == null) {
            c0896Xc.A0E().A8L();
        }
        if (IL.A02(c0896Xc) || c0896Xc.A0D() == null) {
            c0784Sq = new C0784Sq(c0896Xc, tj);
        } else {
            c0784Sq = new C0784Sq(c0896Xc, c0896Xc.A0D(), tj);
        }
        this.A0B = c0784Sq;
        this.A09 = new C0625Mm(c0896Xc, this.A0B);
        C0625Mm c0625Mm = this.A09;
        int progressBarHeightPx = View.generateViewId();
        c0625Mm.setId(progressBarHeightPx);
        RelativeLayout.LayoutParams controlsViewParams = new RelativeLayout.LayoutParams(-1, -2);
        controlsViewParams.addRule(10);
        this.A09.setListener(new TI(this, c5f));
        interfaceC0596Lj.A3J(this.A09, controlsViewParams);
        this.A0B.setBrowserNavigationListener(this.A09.getBrowserNavigationListener());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int progressBarHeightPx2 = this.A09.getId();
        layoutParams.addRule(3, progressBarHeightPx2);
        layoutParams.addRule(12);
        interfaceC0596Lj.A3J(this.A0B, layoutParams);
        this.A0A = new C0626Mn(c0896Xc, null, R.attr.progressBarStyleHorizontal);
        RelativeLayout.LayoutParams controlsViewParams2 = new RelativeLayout.LayoutParams(-1, i);
        int progressBarHeightPx3 = this.A09.getId();
        controlsViewParams2.addRule(3, progressBarHeightPx3);
        this.A0A.setProgress(0);
        interfaceC0596Lj.A3J(this.A0A, controlsViewParams2);
        c5f.A0K(this.A06);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void A92(Intent intent, Bundle bundle, C5F c5f) throws SecurityException {
        if (this.A01 < 0) {
            this.A01 = System.currentTimeMillis();
        }
        String strA03 = A03(231, 11, 36);
        String strA032 = A03(220, 11, 119);
        String strA033 = A03(210, 10, 105);
        if (bundle == null) {
            this.A02 = intent.getStringExtra(strA033);
            this.A03 = intent.getStringExtra(strA032);
            String[] strArr = A0D;
            if (strArr[0].charAt(28) != strArr[2].charAt(28)) {
                throw new RuntimeException();
            }
            A0D[5] = "h34ynCyxETZN0C4DuHOjqZ0ETc7IsjOt";
            this.A00 = intent.getLongExtra(strA03, -1L);
        } else {
            this.A02 = bundle.getString(strA033);
            this.A03 = bundle.getString(strA032);
            this.A00 = bundle.getLong(strA03, -1L);
        }
        String strA034 = this.A02;
        if (strA034 == null) {
            strA034 = A03(199, 11, 39);
        }
        this.A09.setUrl(strA034);
        this.A0B.loadUrl(strA034);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ABw(boolean z) {
        this.A0B.onPause();
        if (this.A04) {
            this.A04 = false;
            C0629Mq c0629MqA07 = new C0628Mp(this.A0B.getFirstUrl()).A01(this.A00).A03(this.A01).A04(this.A0B.getResponseEndMs()).A00(this.A0B.getDomContentLoadedMs()).A05(this.A0B.getScrollReadyMs()).A02(this.A0B.getLoadFinishMs()).A06(System.currentTimeMillis()).A07();
            this.A08.A97(this.A03, c0629MqA07.A02());
            if (BuildConfigApi.isDebug()) {
                String str = A03(169, 30, 38) + System.currentTimeMillis() + A03(149, 20, 20) + c0629MqA07.A01 + A03(53, 22, 86) + c0629MqA07.A03 + A03(75, 24, 83) + c0629MqA07.A04 + A03(0, 30, 42) + c0629MqA07.A00 + A03(99, 24, WorkQueueKt.MASK) + c0629MqA07.A05 + A03(30, 23, 114) + c0629MqA07.A02 + A03(123, 26, 72) + c0629MqA07.A06;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void ACM(boolean z) {
        this.A0B.onResume();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0597Lk
    public final void AEZ(Bundle bundle) {
        bundle.putString(A03(210, 10, 105), this.A02);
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
        this.A07.A0L(this.A06);
        N6.A03(this.A0B);
        this.A0B.destroy();
    }
}
