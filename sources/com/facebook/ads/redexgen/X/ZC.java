package com.facebook.ads.redexgen.X;

import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class ZC implements AnonymousClass22 {
    public static byte[] A04;
    public static String[] A05 = {"PyT2XUnl", "3EmvKqRjFYzRkizxlD8eotggUBC8U5J9", "Ib6uyfMRsh5ysHZ3i8ryXk3sO16qq9Ys", "q2kkzr74cnXMazMYxmC9c", "9U931lGThJH7Qz6wctlm6EKEWHFtvDAV", "f15MquYM06llw3BWZWASFwAp5egI2HKX", "yMUgiPhi", "t3xZZPMR"};
    public final ZO A00;
    public final InterfaceC01311v A01;
    public final AnonymousClass20 A02;
    public final C0896Xc A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.COM_REMOVE, -110, -31, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_TEST, -26, -110, Ev3Constants.Opcode.MAILBOX_TEST, -27, -110, -32, -25, -34, -34, Ev3Constants.Opcode.MATH, -96, -103, Ev3Constants.Opcode.TIMER_READ_US, -105, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_STOP, -97, -99, Ev3Constants.Opcode.BP_SET, -98, Ev3Constants.Opcode.OUTPUT_READY, -106, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.OUTPUT_POWER, -74, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -27, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_TEST, -34, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_TEST, -66, Ev3Constants.Opcode.COM_TEST, -28, -25, -33, -30, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -65, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -65, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, -65, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_SPEED, -71, 4, 7, 6, -1, 23, 1, 6, 14, -7, 4, 1, -4, -7, 12, 1, 7, 6, 23, 12, 1, 5, -3, 23, 3, -3, 17, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MAILBOX_TEST, -23, -23, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -106, -66, Ev3Constants.Opcode.MAILBOX_READ, -28, -28, Ev3Constants.Opcode.MAILBOX_READ, -33, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_GET, -26, -33, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_WRITEFILE, -32, -29, Ev3Constants.Opcode.COM_READ, -34, Ev3Constants.Opcode.COM_REMOVE, -28, -28, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, -97, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_RESET, -96, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -96, -96, -99, -96, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -101, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.TIMER_READ_US, -107, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -103, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_POLARITY, 4, 19, 12};
    }

    static {
        A01();
    }

    public ZC(C0896Xc c0896Xc, AnonymousClass20 anonymousClass20, InterfaceC01311v interfaceC01311v, ZO zo) {
        this.A03 = c0896Xc;
        this.A02 = anonymousClass20;
        this.A01 = interfaceC01311v;
        this.A00 = zo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e9  */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A8D(android.os.Message r12) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.ZC.A8D(android.os.Message):void");
    }
}
