package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* renamed from: com.facebook.ads.redexgen.X.Hh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class AsyncTaskC0497Hh extends AsyncTask<QS, Void, QF> implements QP {
    public static byte[] A04;
    public QH A00;
    public HO A01;
    public Exception A02;
    public Executor A03;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final QF A00(QS... qsArr) throws Throwable {
        if (C0557Jt.A02(this)) {
            return null;
        }
        try {
            if (qsArr != null) {
                try {
                    if (qsArr.length > 0) {
                        QF qfA0J = this.A01.A0J(qsArr[0]);
                        if (this.A01.A0K().A04() && qfA0J != null) {
                            String.format(Locale.US, A01(108, 21, 6), Integer.valueOf(qfA0J.A7m()), qfA0J.getUrl(), qfA0J.A5s());
                        }
                        if (qfA0J != null) {
                            return qfA0J;
                        }
                        throw new IllegalStateException(A01(87, 21, 119));
                    }
                } catch (Exception e) {
                    this.A02 = e;
                    if (this.A01.A0K().A04()) {
                        String.format(Locale.US, A01(64, 23, 98), e.getMessage());
                    }
                    cancel(true);
                    return null;
                }
            }
            throw new IllegalArgumentException(A01(0, 64, 69));
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
            return null;
        }
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-18, 25, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, -2, 11, 29, 21, Ev3Constants.Opcode.READ32, 30, 11, 21, 15, 29, Ev3Constants.Opcode.READ32, 15, Ev3Constants.Opcode.OR32, 11, 13, 30, 22, 35, Ev3Constants.Opcode.READ32, 25, 24, 15, Ev3Constants.Opcode.READ32, 11, 28, 17, 31, 23, 15, 24, 30, Ev3Constants.Opcode.READ32, 25, 16, Ev3Constants.Opcode.READ32, 30, 35, 26, 15, Ev3Constants.Opcode.READ32, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, 15, 27, 27, 23, -25, Ev3Constants.Opcode.MOVE32_16, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE32_F, -25, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.RL8, 43, 1, -25, -20, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.CP_EQ8, -4, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_EQ8, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.JR_FALSE, -4, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.CP_EQF, -4, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.CP_GT8, -67, Ev3Constants.Opcode.COM_READY, -34, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_WRITE, -34, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.BP3, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.KEEP_ALIVE, -34, -108, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.KEEP_ALIVE, -34};
    }

    public AsyncTaskC0497Hh(HO ho, QH qh, Executor executor) {
        this.A01 = ho;
        this.A00 = qh;
        this.A03 = executor;
    }

    private final void A03(QF result) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            this.A00.AAZ(result);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.QP
    public final void A5K(QS qs) {
        super.executeOnExecutor(this.A03, qs);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ QF doInBackground(QS[] qsArr) throws Throwable {
        if (C0557Jt.A02(this)) {
            return null;
        }
        try {
            return A00(qsArr);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.AAw(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(QF qf) throws Throwable {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            A03(qf);
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
