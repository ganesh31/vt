package com.facebook.ads.redexgen.X;

import androidx.annotation.VisibleForTesting;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: assets/audience_network.dex */
public final class Gf implements InterfaceC0727Ql {

    @VisibleForTesting
    public static boolean A04;
    public static byte[] A05;
    public static final InterfaceC0725Qj A06;
    public static final String A07;
    public long A00 = 0;

    @VisibleForTesting
    public final InterfaceC0729Qn A01;
    public final InterfaceC0726Qk A02;
    public final InterfaceC0732Qq A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{127, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, -100, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POLARITY, -96, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.OUTPUT_POLARITY, -98, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POLARITY, -100, Ev3Constants.Opcode.CP_GTEQ16, -102, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -57, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.TIMER_READY, -57, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_WRITE, -33, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITEF, -32, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ32, -108, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -57, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_WRITE, -33, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.TIMER_READY, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.READ32, -108, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.READF, -34, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_WRITE, -33, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.TIMER_READY, -57, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.READ32, -108, Ev3Constants.Opcode.WRITE16, -26, -33, -33, -22, -102, -32, -23, -20, -102, -97, -34, -102, -25, -29, -26, -26, -29, -19, Ev3Constants.Opcode.OUTPUT_READ, -14, -15, Ev3Constants.Opcode.COM_TEST, -8, -15, Ev3Constants.Opcode.READ16, -20, -15, -20, -10, -21, -24, -25};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0727Ql
    public final synchronized void A5U(int i) {
        long jA4i = this.A03.A4i() + (i * 1000000 * (A04 ? 1 : 1000));
        if (this.A00 == 0 || this.A00 > jA4i) {
            this.A00 = jA4i;
            notifyAll();
        }
    }

    static {
        A02();
        A07 = Gf.class.getSimpleName();
        A06 = new C0470Gg();
        A04 = false;
    }

    public Gf(InterfaceC0726Qk interfaceC0726Qk, InterfaceC0732Qq interfaceC0732Qq) {
        this.A02 = interfaceC0726Qk;
        this.A03 = interfaceC0732Qq;
        Thread scheduler = new Thread(new RunnableC0728Qm(this));
        scheduler.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        while (true) {
            synchronized (this) {
                if (this.A00 == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    long jA4i = this.A03.A4i();
                    if (jA4i < this.A00) {
                        int millisToSleep = (int) ((this.A00 - jA4i) / 1000000);
                        if (millisToSleep >= 1) {
                            String.format(Locale.US, A00(92, 20, 69), Integer.valueOf(millisToSleep));
                            try {
                                long current = millisToSleep;
                                this.A03.AFK(this, current);
                            } catch (InterruptedException unused2) {
                            }
                        }
                    }
                    this.A00 = 0L;
                    this.A02.AEV();
                    long jA4i2 = this.A03.A4i();
                    if (this.A01 != null) {
                        throw new NullPointerException(A00(112, 13, 78));
                    }
                    synchronized (this) {
                        if (this.A00 < jA4i2) {
                            Locale locale = Locale.US;
                            String strA00 = A00(21, 71, 49);
                            long current2 = this.A00;
                            String.format(locale, strA00, Long.valueOf(jA4i2), Long.valueOf(current2));
                            this.A00 = 0L;
                        }
                    }
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0727Ql
    public final synchronized void A5V() {
        this.A00 = this.A03.A4i();
        String str = A00(0, 21, 4) + this.A00;
        notifyAll();
    }
}
