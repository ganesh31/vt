package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.DummySurface;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Hy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class HandlerThreadC0513Hy extends HandlerThread implements Handler.Callback {
    public static byte[] A05;
    public Handler A00;
    public HN A01;

    @Nullable
    public DummySurface A02;

    @Nullable
    public Error A03;

    @Nullable
    public RuntimeException A04;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{-34, 15, 7, 7, 19, -19, 15, 12, 0, -5, -3, -1, -70, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_OPEN, -108, -24, -29, -108, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, Ev3Constants.Opcode.MAILBOX_CLOSE, -24, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_TEST, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, -18, Ev3Constants.Opcode.MAILBOX_WRITE, -108, Ev3Constants.Opcode.MAILBOX_OPEN, -23, -31, -31, -19, -108, -25, -23, -26, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.PORT_CNV_OUTPUT, -75, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.OUTPUT_SPEED, -74, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -70, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -74, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.MAILBOX_CLOSE, -18, -26, -26, -14, Ev3Constants.Opcode.WRITE8, -18, -21, -33, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READY, -34};
    }

    public HandlerThreadC0513Hy() {
        super(A00(77, 12, 64));
    }

    private void A01() {
        HD.A01(this.A01);
        this.A01.A08();
    }

    private void A03(int i) {
        HD.A01(this.A01);
        this.A01.A09(i);
        this.A02 = new DummySurface(this, this.A01.A07(), i != 0);
    }

    public final DummySurface A04(int i) {
        start();
        this.A00 = new Handler(getLooper(), this);
        this.A01 = new HN(this.A00);
        boolean z = false;
        synchronized (this) {
            this.A00.obtainMessage(1, i, 0).sendToTarget();
            while (this.A02 == null && this.A04 == null && this.A03 == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.A04;
        if (runtimeException == null) {
            Error error = this.A03;
            if (error == null) {
                return (DummySurface) HD.A01(this.A02);
            }
            throw error;
        }
        throw runtimeException;
    }

    public final void A05() {
        HD.A01(this.A00);
        this.A00.sendEmptyMessage(2);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i != 1) {
                if (i != 2) {
                    return true;
                }
                try {
                    A01();
                } finally {
                    try {
                        return true;
                    } finally {
                    }
                }
                return true;
            }
            try {
                A03(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (Error e) {
                Log.e(A00(0, 12, 97), A00(12, 34, 59), e);
                this.A03 = e;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e2) {
                Log.e(A00(0, 12, 97), A00(12, 34, 59), e2);
                this.A04 = e2;
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }
}
