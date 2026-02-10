package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.ads.redexgen.X.InterfaceC0475Gl;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.io.IOException;
import java.util.Arrays;

@SuppressLint({"HandlerLeak"})
/* renamed from: com.facebook.ads.redexgen.X.Gk, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class HandlerC0474Gk<T extends InterfaceC0475Gl> extends Handler implements Runnable {
    public static byte[] A0A;
    public int A00;

    @Nullable
    public InterfaceC0473Gj<T> A01;
    public IOException A02;
    public final int A03;
    public final long A04;
    public final T A05;
    public volatile Thread A06;
    public volatile boolean A07;
    public volatile boolean A08;
    public final /* synthetic */ C0819Ua A09;

    static {
        A04();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0A = new byte[]{Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -69, Ev3Constants.Opcode.TIMER_READY, -70, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITEF, -31, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -57, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_READ, -127, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, -127, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ8, -127, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE32, -29, -4, -13, 6, -2, -13, -15, 2, -13, -14, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -13, 0, 0, -3, 0, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -6, -3, -17, -14, -9, -4, -11, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, 1, 2, 0, -13, -17, -5, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.TIMER_READY, -103, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.UI_DRAW, -107, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.TIMER_READY, -103, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_READ, -107, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READY, -107, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.BP0, -101, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READY, -105, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.BP0, -101, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP0, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -105, Ev3Constants.Opcode.BP_SET, -110, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.TIMER_READ_US, -110, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_NAN, -106, -105, -107, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.KEEP_ALIVE, -4, -1, -15, -12, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, -13, -4, 3, Ev3Constants.Opcode.WRITE32};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gj != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.Gl> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public HandlerC0474Gk(C0819Ua c0819Ua, Looper looper, T loadable, InterfaceC0473Gj<T> interfaceC0473Gj, int i, long j) {
        super(looper);
        this.A09 = c0819Ua;
        this.A05 = loadable;
        this.A01 = interfaceC0473Gj;
        this.A03 = i;
        this.A04 = j;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    private long A00() {
        return Math.min((this.A00 - 1) * 1000, 5000);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    private void A02() {
        this.A02 = null;
        this.A09.A02.execute(this.A09.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    private void A03() {
        this.A09.A00 = null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public final void A05(int i) throws IOException {
        IOException iOException = this.A02;
        if (iOException == null || this.A00 <= i) {
        } else {
            throw iOException;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public final void A06(long j) {
        HD.A04(this.A09.A00 == null);
        this.A09.A00 = this;
        if (j > 0) {
            sendEmptyMessageDelayed(0, j);
        } else {
            A02();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    public final void A07(boolean z) {
        this.A08 = z;
        this.A02 = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
            }
        } else {
            this.A07 = true;
            this.A05.A3z();
            if (this.A06 != null) {
                this.A06.interrupt();
            }
        }
        if (z) {
            A03();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A01.ABS(this.A05, jElapsedRealtime, jElapsedRealtime - this.A04, true);
            this.A01 = null;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (this.A08) {
                return;
            }
            if (message.what == 0) {
                A02();
                return;
            }
            if (message.what != 4) {
                A03();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.A04;
                if (this.A07) {
                    this.A01.ABS(this.A05, jElapsedRealtime, j, false);
                    return;
                }
                int i = message.what;
                if (i == 1) {
                    this.A01.ABS(this.A05, jElapsedRealtime, j, false);
                    return;
                }
                if (i == 2) {
                    try {
                        this.A01.ABU(this.A05, jElapsedRealtime, j);
                        return;
                    } catch (RuntimeException e) {
                        Log.e(A01(6, 8, 85), A01(77, 44, 8), e);
                        this.A09.A01 = new C0479Gp(e);
                        return;
                    }
                }
                if (i != 3) {
                    return;
                }
                this.A02 = (IOException) message.obj;
                int iABV = this.A01.ABV(this.A05, jElapsedRealtime, j, this.A02);
                if (iABV != 3) {
                    if (iABV == 2) {
                        return;
                    }
                    this.A00 = iABV == 1 ? 1 : this.A00 + 1;
                    A06(A00());
                    return;
                }
                this.A09.A01 = this.A02;
                return;
            }
            throw ((Error) message.obj);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Gk != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.Gl> */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String strA01 = A01(6, 8, 85);
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            this.A06 = Thread.currentThread();
                            if (!this.A07) {
                                C0505Hp.A02(A01(156, 10, 119) + this.A05.getClass().getSimpleName() + A01(0, 6, 47));
                                try {
                                    this.A05.A91();
                                } finally {
                                    C0505Hp.A00();
                                }
                            }
                            if (!this.A08) {
                                sendEmptyMessage(2);
                            }
                        } catch (InterruptedException unused) {
                            HD.A04(this.A07);
                            if (!this.A08) {
                                sendEmptyMessage(2);
                            }
                        }
                    } catch (OutOfMemoryError e) {
                        Log.e(strA01, A01(14, 32, 72), e);
                        if (!this.A08) {
                            obtainMessage(3, new C0479Gp(e)).sendToTarget();
                        }
                    }
                } catch (Error e2) {
                    Log.e(strA01, A01(46, 31, 117), e2);
                    if (!this.A08) {
                        obtainMessage(4, e2).sendToTarget();
                    }
                    throw e2;
                }
            } catch (IOException e3) {
                if (!this.A08) {
                    obtainMessage(3, e3).sendToTarget();
                }
            } catch (Exception e4) {
                Log.e(strA01, A01(121, 35, 10), e4);
                if (!this.A08) {
                    obtainMessage(3, new C0479Gp(e4)).sendToTarget();
                }
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
