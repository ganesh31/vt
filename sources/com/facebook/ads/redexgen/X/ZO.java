package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.UUID;

/* loaded from: assets/audience_network.dex */
public abstract class ZO implements AnonymousClass27 {
    public static byte[] A05;
    public final InterfaceC01311v A00;
    public final C0896Xc A01;
    public final String A02 = UUID.randomUUID().toString();
    public final Handler A03;
    public final AnonymousClass22 A04;

    static {
        A03();
    }

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-65, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, -66, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, -24, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_TEST, -24, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE32, -24, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITE32, -30, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -71, -101, -98, -71, Ev3Constants.Opcode.OUTPUT_STOP, -98, -71, Ev3Constants.Opcode.OUTPUT_SPEED, -97, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -24, -23, -25, -12, Ev3Constants.Opcode.MAILBOX_READ, -25, -25, -28, -25, -12, -30, Ev3Constants.Opcode.MAILBOX_READ, -24, -24, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, -12, -32, Ev3Constants.Opcode.MAILBOX_READ, -18};
    }

    public abstract void A05();

    public ZO(C0896Xc c0896Xc, AnonymousClass23 anonymousClass23) {
        this.A01 = c0896Xc;
        DynamicLoaderFactory.makeLoader(this.A01).getInitApi().onAdLoadInvoked(this.A01);
        this.A00 = new ZR(c0896Xc, this);
        this.A03 = new Handler(Looper.getMainLooper());
        this.A04 = anonymousClass23.A4P(this.A00, this);
    }

    public final void A04() {
        if (!IK.A0p(this.A01)) {
            return;
        }
        LF.A00(new ZP(this));
    }

    public final void A06(int i, AdErrorType adErrorType, @Nullable String str) {
        Bundle bundle = new Bundle();
        String strA02 = A02(48, 21, 113);
        if (str != null) {
            bundle.putString(strA02, str);
        } else {
            bundle.putString(strA02, adErrorType.getDefaultErrorMessage());
        }
        bundle.putInt(A02(17, 18, 101), adErrorType.getErrorCode());
        ABk(i, this.A02, bundle);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass27
    public final void ABk(int i, String str, @Nullable Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, i);
        messageObtain.getData().putString(A02(35, 13, 54), str);
        if (bundle != null) {
            messageObtain.getData().putBundle(A02(0, 17, 89), bundle);
        }
        Runnable callbackApiRunnable = new ZQ(this, messageObtain);
        this.A03.post(callbackApiRunnable);
    }
}
