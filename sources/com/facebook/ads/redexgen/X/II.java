package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class II {
    public static byte[] A06;
    public Messenger A00;
    public boolean A01 = false;
    public final ServiceConnection A02 = new IH(this);
    public final C0896Xc A03;
    public final String A04;
    public final String A05;

    static {
        A06();
    }

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A06 = new byte[]{Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE32, -33, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_READ, -20, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, -20, -30, -30, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_READDATA, -18, -33, -16, -33, -21, -3, -18, -16, -19, -14, -19, -31, -19, -22, -3, -12, -29, -16, -15, -25, -19, -20, 6, -9, 8, -9, 3, 21, 8, -5, 7, 11, -5, 9, 10, 21, -1, -6, -67, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_WRITEDATA, -100, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_TEST, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, -31, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_READY, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READY, -33, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_REMOVE, -32, -32, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, -33, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_REMOVE, -32, -32, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, -32, -12, 22, 19, 7, 9, 23, 23, 13, 18, 11, Ev3Constants.Opcode.ARRAY_APPEND, 22, 9, 21, 25, 9, 23, 24, -33, -21, -23, Ev3Constants.Opcode.OUTPUT_READY, -30, Ev3Constants.Opcode.MAILBOX_CLOSE, -33, -31, -34, -21, -21, -25, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -15, -32, -27, -31, -22, -33, -31, -22, -31, -16, -13, -21, -18, -25, Ev3Constants.Opcode.OUTPUT_READY, -67, -15, -32, -27, -31, -22, -33, -31, Ev3Constants.Opcode.READ32, -31, -16, -13, -21, -18, -25, Ev3Constants.Opcode.WRITEF, -31, -18, -14, -27, -33, -31, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ8, 13, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_GT32, 13, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR, 21, 28, 15, 11, Ev3Constants.Opcode.OR32, 13, 24, 21, 16, 13, 32, 21, 27, 26};
    }

    public II(C0896Xc c0896Xc, String str, String str2) {
        this.A03 = c0896Xc;
        this.A05 = str;
        this.A04 = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle A00() {
        Bundle bundle = new Bundle();
        bundle.putInt(A05(13, 22, 60), 1);
        bundle.putString(A05(0, 13, 43), this.A04);
        bundle.putString(A05(35, 16, 84), this.A05);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(int i, C02727t c02727t) {
        this.A03.A07().A9C(A05(FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, 14, 74), i, c02727t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(int i, C02727t c02727t) {
        c02727t.A03(1);
        this.A03.A07().A9D(A05(FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, 14, 74), i, c02727t);
    }

    public final void A0C() {
        A08(C02717s.A1s, new C02727t(A05(101, 18, 66), this.A05));
        Intent intent = new Intent();
        intent.setClassName(A05(170, 19, 125), A05(119, 51, 26));
        try {
            if (!this.A03.bindService(intent, this.A02, 1)) {
                A08(C02717s.A1o, new C02727t(A05(51, 50, 11)));
                this.A03.unbindService(this.A02);
            }
        } catch (Exception e) {
            A07(C02717s.A1n, new C02727t(e));
        }
    }
}
