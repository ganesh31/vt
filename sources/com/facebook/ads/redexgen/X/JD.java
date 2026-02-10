package com.facebook.ads.redexgen.X;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;
import java.io.Serializable;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum JD implements Serializable {
    A04(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 50),
    A07(0, 0),
    A05(-1, 50),
    A06(-1, 90),
    A08(-1, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);

    public static byte[] A02 = null;
    public static final long serialVersionUID = 42;
    public final int A00;
    public final int A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-31, -32, -19, -19, -28, -15, -2, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, -2, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READ, -25, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READY, -25, -67, -72, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, -66, -75, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITEF, -72, -75, -71, -73, -72, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.OUTPUT_TEST, -96, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, Ev3Constants.Opcode.COM_SET, -31, -30, -29, Ev3Constants.Opcode.MAILBOX_OPEN, -29, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_RESET, -107, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.COM_READ, -98, -105, -100, -107, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -104, -107, -103, -105, -104, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_WAIT, -128};
    }

    static {
        A01();
    }

    JD(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public final int A02() {
        return this.A00;
    }

    public final int A03() {
        return this.A01;
    }
}
