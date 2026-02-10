package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01924h {
    public static byte[] A09;
    public static String[] A0A = {"ulA9tMpXJ0Fgz3L6", "kmBp6JcSqPlb9eogqvbvj6g5ppHVaWSS", "klPqAM4BpBJNr6xIOjiQhoS6UO4TrOHS", "7VyM9GgXJuu8YzSYQI3HrMroeBYRJajD", "jF2bnw6E6wYHKm8plX11kYiLrSAbSJmD", "6pBnRch9VxXRPJwtqH0gd323b09mKXXU", "Clk2oRExhn8z5HC1wWkAqM8aEwWEfAA8", "Myq33IQdIYqIzBMhSJhfspyke76FBM0c"};
    public C4g A01;
    public AbstractC02004p A04;
    public final /* synthetic */ E9 A08;
    public final ArrayList<AbstractC02024r> A05 = new ArrayList<>();
    public ArrayList<AbstractC02024r> A02 = null;
    public final ArrayList<AbstractC02024r> A06 = new ArrayList<>();
    public final List<AbstractC02024r> A07 = Collections.unmodifiableList(this.A05);
    public int A03 = 2;
    public int A00 = 2;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A09 = new byte[]{Ev3Constants.Opcode.OUTPUT_SPEED, -18, -8, Ev3Constants.Opcode.FILENAME, -7, -7, -26, -24, -19, -22, -23, -65, Ev3Constants.Opcode.MEMORY_USAGE, -32, 39, 30, 30, 43, 29, Ev3Constants.Opcode.RL8, -14, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_WRITE, -21, 22, 7, 15, Ev3Constants.Opcode.ARRAY_WRITE, 5, 17, 23, 16, 22, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, -33, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, 18, Ev3Constants.Opcode.AND16, 22, -21, -99, -69, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILENAME, -65, -66, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.WRITE16, -67, Ev3Constants.Opcode.WRITE8, -69, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.JR_GTEQ32, -69, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READY, -69, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_READ, -66, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_READY, -69, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_READ, -66, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.JR_GTEQ32, -67, -69, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.JR_GTEQ32, -68, -65, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.WRITE8, -65, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE16, -65, -66, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ16, -57, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.WRITE16, -67, Ev3Constants.Opcode.WRITE8, -69, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_WRITE, -65, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILENAME, -66, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.WRITE8, -65, -68, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ8, -66, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ16, -57, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.WRITE8, -65, -67, Ev3Constants.Opcode.COM_GET, -67, Ev3Constants.Opcode.FILENAME, -65, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.BP0, -7, 30, 19, 31, 30, 35, 25, 35, Ev3Constants.Opcode.AND8, 21, 30, 19, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.COM_READY, 20, 21, Ev3Constants.Opcode.AND8, 21, 19, Ev3Constants.Opcode.AND8, 21, 20, -34, Ev3Constants.Opcode.COM_READY, -7, 30, Ev3Constants.Opcode.AND32, 17, 28, 25, 20, Ev3Constants.Opcode.COM_READY, 25, Ev3Constants.Opcode.AND8, 21, 29, Ev3Constants.Opcode.COM_READY, 32, 31, 35, 25, Ev3Constants.Opcode.AND8, 25, 31, 30, Ev3Constants.Opcode.COM_READY, -13, 24, 13, 25, 24, 29, 19, 29, 30, 15, 24, 13, 35, Ev3Constants.Opcode.READ32, 14, 15, 30, 15, 13, 30, 15, 14, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READ32, -13, 24, 32, 11, 22, 19, 14, Ev3Constants.Opcode.READ32, 32, 19, 15, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.READ32, 18, 25, 22, 14, 15, 28, Ev3Constants.Opcode.READ32, 11, 14, 11, 26, 30, 15, 28, Ev3Constants.Opcode.READ32, 26, 25, 29, 19, 30, 19, 25, 24, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -101, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STOP, -98, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -97, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_READDATA, -32, Ev3Constants.Opcode.WRITEF, -34, -34, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MAILBOX_CLOSE, -32, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.WRITEF, -30, -30, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.RANDOM, -28, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, -27, -31, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITEF, -25, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -30, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.RANDOM, -32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READDATA, -25, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, -100, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_WRITEFILE, -31, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_READDATA, -32, Ev3Constants.Opcode.WRITEF, -34, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, -10, -7, Ev3Constants.Opcode.OUTPUT_TEST, -19, -18, -3, -22, -20, -15, -18, -19, Ev3Constants.Opcode.OUTPUT_TEST, -1, -14, -18, 0, Ev3Constants.Opcode.OUTPUT_TEST, -4, -15, -8, -2, -11, -19, Ev3Constants.Opcode.OUTPUT_TEST, -21, -18, Ev3Constants.Opcode.OUTPUT_TEST, -5, -18, -10, -8, -1, -18, -19, Ev3Constants.Opcode.OUTPUT_TEST, -17, -5, -8, -10, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.MAILBOX_TEST, -18, -20, 2, -20, -11, -18, -5, -33, -14, -18, 0, Ev3Constants.Opcode.OUTPUT_TEST, -21, -18, -17, -8, -5, -18, Ev3Constants.Opcode.OUTPUT_TEST, -14, -3, Ev3Constants.Opcode.OUTPUT_TEST, -20, -22, -9, Ev3Constants.Opcode.OUTPUT_TEST, -21, -18, Ev3Constants.Opcode.OUTPUT_TEST, -5, -18, -20, 2, -20, -11, -18, -19, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_TEST, -102, -72, -65, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_LT32, -70, -75, Ev3Constants.Opcode.JR_LT32, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TEST, -65, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_LT32, -68, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -67, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -75, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_POSITION, -72, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LT32, -97, -75, -69, Ev3Constants.Opcode.JR_LT32, -71, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -75, -69, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -72, -71, -70, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_LT32, -71, -70, -75, -74, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, -72, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -100, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -67, Ev3Constants.Opcode.JR_EQ32, -68, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -67, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -75, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_LT32, -72, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TEST, -65, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_LTEQ8, -19, -21, -6, Ev3Constants.Opcode.MAILBOX_READY, -17, -21, -3, Ev3Constants.Opcode.WRITE8, -11, -8, Ev3Constants.Opcode.COM_REMOVE, -11, -7, -17, -6, -17, -11, -12, -57, -12, -22, Ev3Constants.Opcode.MAILBOX_READ, -1, -10, -21, Ev3Constants.Opcode.OUTPUT_START, -8, -21, -6, -5, -8, -12, -21, -22, Ev3Constants.Opcode.OUTPUT_START, -25, Ev3Constants.Opcode.OUTPUT_START, -4, -17, -21, -3, Ev3Constants.Opcode.OUTPUT_START, -6, -18, -25, -6, Ev3Constants.Opcode.OUTPUT_START, -17, -7, Ev3Constants.Opcode.OUTPUT_START, -17, -19, -12, -11, -8, -21, -22, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_START, -33, -11, -5, Ev3Constants.Opcode.OUTPUT_START, -13, -5, -7, -6, Ev3Constants.Opcode.OUTPUT_START, -23, -25, -14, -14, Ev3Constants.Opcode.OUTPUT_START, -7, -6, -11, -10, Ev3Constants.Opcode.WRITEF, -19, -12, -11, -8, -17, -12, -19, Ev3Constants.Opcode.OUTPUT_START, -24, -21, -20, -11, -8, -21, Ev3Constants.Opcode.OUTPUT_START, -8, -21, -6, -5, -8, -12, -17, -12, -19, Ev3Constants.Opcode.OUTPUT_START, -6, -18, -17, -7, Ev3Constants.Opcode.OUTPUT_START, -4, -17, -21, -3, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -65, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_READ, -70, -67, -101, -70, -66, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -65, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -70, -71, Ev3Constants.Opcode.BP_SET, -71, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -97, Ev3Constants.Opcode.ARRAY_APPEND, -69, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_GTF, -67, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -65, Ev3Constants.Opcode.FILE, -67, -71, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -70, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -66, Ev3Constants.Opcode.JR_GTF, -71, -70, -65, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -70, -73, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -67, Ev3Constants.Opcode.ARRAY, -74, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.JR_LTEQ16, -66, Ev3Constants.Opcode.ARRAY_READ, -71, -70, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.READ8, -67, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY, -71, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.JR_LTEQ16, -73, -70, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_LTEQ16, -74, -69, Ev3Constants.Opcode.READ16, -70, -57, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_READ, -67, -66, -71, -66, Ev3Constants.Opcode.ARRAY_READ, -68, Ev3Constants.Opcode.JR_LTEQ16, -74, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.READF, -66, -70, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.TIMER_READ_US, -25, -26, Ev3Constants.Opcode.WRITE32, -31, Ev3Constants.Opcode.MAILBOX_CLOSE, -17, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_TEST, -15, Ev3Constants.Opcode.MAILBOX_TEST, -28, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READY};
    }

    static {
        A05();
    }

    public C01924h(E9 e9) {
        this.A08 = e9;
    }

    private final View A00(int i, boolean z) {
        return A0I(i, z, Long.MAX_VALUE).A0H;
    }

    private final AbstractC02024r A01(int i) {
        int size;
        int iA0D;
        ArrayList<AbstractC02024r> arrayList = this.A02;
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return null;
        }
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC02024r abstractC02024r = this.A02.get(i2);
            if (!abstractC02024r.A0i()) {
                int i3 = abstractC02024r.A0I();
                if (i3 == i) {
                    abstractC02024r.A0T(32);
                    return abstractC02024r;
                }
            }
        }
        if (this.A08.A04.A0A() && (iA0D = this.A08.A00.A0D(i)) > 0) {
            int offsetPosition = this.A08.A04.A0D();
            if (iA0D < offsetPosition) {
                long jA04 = this.A08.A04.A04(iA0D);
                for (int i4 = 0; i4 < size; i4++) {
                    AbstractC02024r abstractC02024r2 = this.A02.get(i4);
                    if (!abstractC02024r2.A0i() && abstractC02024r2.A0K() == jA04) {
                        abstractC02024r2.A0T(32);
                        return abstractC02024r2;
                    }
                }
            }
        }
        return null;
    }

    private final AbstractC02024r A02(int i, boolean z) {
        View viewA08;
        int size = this.A05.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC02024r abstractC02024r = this.A05.get(i2);
            if (!abstractC02024r.A0i()) {
                int scrapCount = abstractC02024r.A0I();
                if (scrapCount == i && !abstractC02024r.A0b() && (this.A08.A0s.A09 || !abstractC02024r.A0c())) {
                    abstractC02024r.A0T(32);
                    return abstractC02024r;
                }
            }
        }
        if (!z && (viewA08 = this.A08.A01.A08(i)) != null) {
            AbstractC02024r abstractC02024rA0F = E9.A0F(viewA08);
            this.A08.A01.A0G(viewA08);
            int iA07 = this.A08.A01.A07(viewA08);
            if (iA07 != -1) {
                this.A08.A01.A0C(iA07);
                A0W(viewA08);
                abstractC02024rA0F.A0T(8224);
                return abstractC02024rA0F;
            }
            throw new IllegalStateException(A04(727, 52, 27) + abstractC02024rA0F + this.A08.A1I());
        }
        int size2 = this.A06.size();
        for (int i3 = 0; i3 < size2; i3++) {
            AbstractC02024r abstractC02024r2 = this.A06.get(i3);
            if (!abstractC02024r2.A0b()) {
                int scrapCount2 = abstractC02024r2.A0I();
                if (scrapCount2 == i) {
                    if (!z) {
                        this.A06.remove(i3);
                    }
                    return abstractC02024r2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ec A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.facebook.ads.redexgen.X.AbstractC02024r A03(long r8, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C01924h.A03(long, int, boolean):com.facebook.ads.redexgen.X.4r");
    }

    private final void A06() {
        int count = this.A06.size();
        for (int count2 = count - 1; count2 >= 0; count2--) {
            A07(count2);
        }
        this.A06.clear();
        if (E9.A1E) {
            this.A08.A02.A02();
        }
    }

    private final void A07(int i) {
        A0d(this.A06.get(i), true);
        this.A06.remove(i);
    }

    private void A08(ViewGroup viewGroup, boolean z) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                String[] strArr = A0A;
                String str = strArr[7];
                String str2 = strArr[6];
                int iCharAt = str.charAt(8);
                int i = str2.charAt(8);
                if (iCharAt == i) {
                    throw new RuntimeException();
                }
                A0A[4] = "0ZJbYELQTNKw4GYvMFOIJ2JFgvUoupt2";
                A08((ViewGroup) childAt, true);
            }
        }
        if (!z) {
            return;
        }
        if (viewGroup.getVisibility() == 4) {
            viewGroup.setVisibility(0);
            viewGroup.setVisibility(4);
        } else {
            int visibility = viewGroup.getVisibility();
            viewGroup.setVisibility(4);
            viewGroup.setVisibility(visibility);
        }
    }

    private void A09(AbstractC02024r abstractC02024r) {
        if (this.A08.A1t()) {
            View view = abstractC02024r.A0H;
            if (C3E.A00(view) == 0) {
                C3E.A09(view, 1);
            }
            if (!C3E.A0F(view)) {
                abstractC02024r.A0T(16384);
                C3E.A0B(view, this.A08.A09.A0A());
            }
        }
    }

    private void A0A(AbstractC02024r abstractC02024r) {
        if (abstractC02024r.A0H instanceof ViewGroup) {
            A08((ViewGroup) abstractC02024r.A0H, false);
        }
    }

    private final void A0B(AbstractC02024r abstractC02024r) {
        if (this.A08.A07 != null) {
            throw new NullPointerException(A04(779, 14, 62));
        }
        C4N c4n = this.A08.A04;
        if (this.A08.A0s != null) {
            this.A08.A0t.A0B(abstractC02024r);
        }
    }

    private final boolean A0C(AbstractC02024r abstractC02024r) {
        if (abstractC02024r.A0c()) {
            return this.A08.A0s.A07();
        }
        if (abstractC02024r.A03 >= 0 && abstractC02024r.A03 < this.A08.A04.A0D()) {
            if (!this.A08.A0s.A07()) {
                int iA03 = this.A08.A04.A03(abstractC02024r.A03);
                int type = abstractC02024r.A0H();
                if (iA03 != type) {
                    return false;
                }
            }
            return !this.A08.A04.A0A() || abstractC02024r.A0K() == this.A08.A04.A04(abstractC02024r.A03);
        }
        throw new IndexOutOfBoundsException(A04(211, 60, 112) + abstractC02024r + this.A08.A1I());
    }

    private boolean A0D(AbstractC02024r abstractC02024r, int i, int i2, long startBindNs) {
        abstractC02024r.A08 = this.A08;
        int iA0H = abstractC02024r.A0H();
        long nanoTime = this.A08.getNanoTime();
        if (startBindNs != Long.MAX_VALUE) {
            C4g c4g = this.A01;
            String[] strArr = A0A;
            String str = strArr[5];
            String str2 = strArr[3];
            int iCharAt = str.charAt(0);
            int viewType = str2.charAt(0);
            if (iCharAt == viewType) {
                throw new RuntimeException();
            }
            A0A[0] = "We3abAYlnqMpJzTP";
            if (!c4g.A0A(iA0H, nanoTime, startBindNs)) {
                return false;
            }
        }
        this.A08.A04.A09(abstractC02024r, i);
        this.A01.A05(abstractC02024r.A0H(), this.A08.getNanoTime() - nanoTime);
        A09(abstractC02024r);
        if (this.A08.A0s.A07()) {
            abstractC02024r.A04 = i2;
            return true;
        }
        return true;
    }

    public final int A0E() {
        return this.A05.size();
    }

    public final View A0F(int i) {
        return this.A05.get(i).A0H;
    }

    public final View A0G(int i) {
        return A00(i, false);
    }

    public final C4g A0H() {
        if (this.A01 == null) {
            this.A01 = new C4g();
        }
        return this.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0259  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.ads.redexgen.X.AbstractC02024r A0I(int r23, boolean r24, long r25) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C01924h.A0I(int, boolean, long):com.facebook.ads.redexgen.X.4r");
    }

    public final List<AbstractC02024r> A0J() {
        return this.A07;
    }

    public final void A0K() {
        int size = this.A06.size();
        for (int i = 0; i < size; i++) {
            this.A06.get(i).A0M();
        }
        int i2 = this.A05.size();
        for (int scrapCount = 0; scrapCount < i2; scrapCount++) {
            this.A05.get(scrapCount).A0M();
        }
        ArrayList<AbstractC02024r> arrayList = this.A02;
        String[] strArr = A0A;
        String str = strArr[2];
        String str2 = strArr[1];
        int scrapCount2 = str.charAt(0);
        int cachedCount = str2.charAt(0);
        if (scrapCount2 != cachedCount) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0A;
        strArr2[7] = "w7WcMXH384MQxArKBWq9tfOfmOANhXYh";
        strArr2[6] = "ji6HgViVTGyvfONq8Vqt8Uaju4D1iJHU";
        if (arrayList != null) {
            int changedScrapCount = arrayList.size();
            for (int scrapCount3 = 0; scrapCount3 < changedScrapCount; scrapCount3++) {
                this.A02.get(scrapCount3).A0M();
            }
        }
    }

    public final void A0L() {
        this.A05.clear();
        ArrayList<AbstractC02024r> arrayList = this.A02;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public final void A0M() {
        int size = this.A06.size();
        for (int i = 0; i < size; i++) {
            C01864a c01864a = (C01864a) this.A06.get(i).A0H.getLayoutParams();
            if (c01864a != null) {
                c01864a.A01 = true;
            }
        }
    }

    public final void A0N() {
        if (this.A08.A04 != null && this.A08.A04.A0A()) {
            int size = this.A06.size();
            for (int i = 0; i < size; i++) {
                AbstractC02024r abstractC02024r = this.A06.get(i);
                int i2 = A0A[0].length();
                if (i2 != 16) {
                    throw new RuntimeException();
                }
                String[] strArr = A0A;
                strArr[2] = "kx9etu5Uswf3mlSSd54JM5SDJxoMGNTv";
                strArr[1] = "kxxNK4Rys8aPJuu822sP3fs8sDM7v1G0";
                if (abstractC02024r != null) {
                    abstractC02024r.A0T(6);
                    abstractC02024r.A0Y(null);
                }
            }
            return;
        }
        A06();
    }

    public final void A0O() {
        int i;
        if (this.A08.A06 != null) {
            C4Z c4z = this.A08.A06;
            if (A0A[0].length() == 16) {
                String[] strArr = A0A;
                strArr[2] = "kSelswvDf1EbxUzrii1mBr6dHJR0d4zj";
                strArr[1] = "kcuGN1lunmBh6z5P1vsNJWvgiUTpOK0Q";
                i = c4z.A00;
            }
            throw new RuntimeException();
        }
        i = 0;
        int extraCache = this.A03;
        this.A00 = extraCache + i;
        int extraCache2 = this.A06.size();
        for (int i2 = extraCache2 - 1; i2 >= 0; i2--) {
            int size = this.A06.size();
            String[] strArr2 = A0A;
            String str = strArr2[2];
            String str2 = strArr2[1];
            int i3 = str.charAt(0);
            int extraCache3 = str2.charAt(0);
            if (i3 != extraCache3) {
                throw new RuntimeException();
            }
            String[] strArr3 = A0A;
            strArr3[2] = "kpxxdOz3cEfo3MLV8RPQuR2Jasv2n6jF";
            strArr3[1] = "kgO1H2GjmHeLX2ZusVi9gFRUJKE1zGI0";
            int extraCache4 = this.A00;
            if (size > extraCache4) {
                A07(i2);
            } else {
                return;
            }
        }
    }

    public final void A0P() {
        this.A05.clear();
        A06();
    }

    public final void A0Q(int i) {
        this.A03 = i;
        A0O();
    }

    public final void A0R(int i, int i2) {
        int size = this.A06.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC02024r abstractC02024r = this.A06.get(i3);
            if (abstractC02024r != null) {
                int cachedCount = abstractC02024r.A03;
                if (cachedCount >= i) {
                    abstractC02024r.A0W(i2, true);
                }
            }
        }
    }

    public final void A0S(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (i < i2) {
            i3 = i;
            i4 = i2;
            i5 = -1;
        } else {
            i3 = i2;
            i4 = i;
            i5 = 1;
        }
        int size = this.A06.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC02024r abstractC02024r = this.A06.get(i6);
            if (abstractC02024r != null) {
                int start = abstractC02024r.A03;
                if (start >= i3) {
                    int start2 = abstractC02024r.A03;
                    if (start2 > i4) {
                        continue;
                    } else {
                        int i7 = abstractC02024r.A03;
                        String[] strArr = A0A;
                        String str = strArr[5];
                        String str2 = strArr[3];
                        int end = str.charAt(0);
                        int start3 = str2.charAt(0);
                        if (end == start3) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0A;
                        strArr2[2] = "kvvW4F2OCwdEIl1qwIuxYVFpmp0ugJY5";
                        strArr2[1] = "kzcCp2wTfEGQm2KGuN32b5oIYABnQWPG";
                        if (i7 == i) {
                            int start4 = i2 - i;
                            abstractC02024r.A0W(start4, false);
                        } else {
                            abstractC02024r.A0W(i5, false);
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public final void A0T(int i, int i2) {
        int positionEnd;
        int i3 = i + i2;
        for (int i4 = this.A06.size() - 1; i4 >= 0; i4--) {
            AbstractC02024r abstractC02024r = this.A06.get(i4);
            if (abstractC02024r != null && (positionEnd = abstractC02024r.A03) >= i && positionEnd < i3) {
                abstractC02024r.A0T(2);
                A07(i4);
            }
        }
    }

    public final void A0U(int i, int i2, boolean z) {
        int i3 = i + i2;
        int removedEnd = this.A06.size();
        for (int i4 = removedEnd - 1; i4 >= 0; i4--) {
            AbstractC02024r abstractC02024r = this.A06.get(i4);
            if (abstractC02024r != null) {
                int removedEnd2 = abstractC02024r.A03;
                if (removedEnd2 >= i3) {
                    int removedEnd3 = -i2;
                    abstractC02024r.A0W(removedEnd3, z);
                } else {
                    int removedEnd4 = abstractC02024r.A03;
                    if (removedEnd4 >= i) {
                        abstractC02024r.A0T(8);
                        A07(i4);
                    }
                }
            }
        }
    }

    public final void A0V(View view) {
        AbstractC02024r abstractC02024rA0F = E9.A0F(view);
        abstractC02024rA0F.A0F = null;
        abstractC02024rA0F.A0G = false;
        abstractC02024rA0F.A0O();
        A0b(abstractC02024rA0F);
    }

    public final void A0W(View view) {
        AbstractC02024r abstractC02024rA0F = E9.A0F(view);
        if (abstractC02024rA0F.A0k(12) || !abstractC02024rA0F.A0f() || this.A08.A21(abstractC02024rA0F)) {
            boolean zA0b = abstractC02024rA0F.A0b();
            if (A0A[0].length() != 16) {
                throw new RuntimeException();
            }
            String[] strArr = A0A;
            strArr[5] = "cscHAR4ImnAFzAxZJ9yqjMNa91RcN8Vb";
            strArr[3] = "pspTzLDNU823NSI2ymIgIumCpfqVQlal";
            if (!zA0b || abstractC02024rA0F.A0c() || this.A08.A04.A0A()) {
                abstractC02024rA0F.A0X(this, false);
                this.A05.add(abstractC02024rA0F);
                return;
            } else {
                throw new IllegalArgumentException(A04(43, 122, 32) + this.A08.A1I());
            }
        }
        if (this.A02 == null) {
            this.A02 = new ArrayList<>();
        }
        abstractC02024rA0F.A0X(this, true);
        this.A02.add(abstractC02024rA0F);
    }

    public final void A0X(View view) {
        AbstractC02024r abstractC02024rA0F = E9.A0F(view);
        if (abstractC02024rA0F.A0e()) {
            this.A08.removeDetachedView(view, false);
        }
        if (abstractC02024rA0F.A0d()) {
            abstractC02024rA0F.A0S();
        } else if (abstractC02024rA0F.A0i()) {
            abstractC02024rA0F.A0O();
        }
        A0b(abstractC02024rA0F);
    }

    public final void A0Y(C4N c4n, C4N c4n2, boolean z) {
        A0P();
        A0H().A08(c4n, c4n2, z);
    }

    public final void A0Z(C4g c4g) {
        C4g c4g2 = this.A01;
        if (c4g2 != null) {
            c4g2.A04();
        }
        this.A01 = c4g;
        if (c4g != null) {
            this.A01.A07(this.A08.getAdapter());
        }
    }

    public final void A0a(AbstractC02004p abstractC02004p) {
        this.A04 = abstractC02004p;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0b(com.facebook.ads.redexgen.X.AbstractC02024r r10) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C01924h.A0b(com.facebook.ads.redexgen.X.4r):void");
    }

    public final void A0c(AbstractC02024r abstractC02024r) {
        if (abstractC02024r.A0G) {
            this.A02.remove(abstractC02024r);
        } else {
            this.A05.remove(abstractC02024r);
        }
        abstractC02024r.A0F = null;
        abstractC02024r.A0G = false;
        abstractC02024r.A0O();
    }

    public final void A0d(AbstractC02024r abstractC02024r, boolean z) {
        E9.A0s(abstractC02024r);
        if (abstractC02024r.A0k(16384)) {
            abstractC02024r.A0U(0, 16384);
            C3E.A0B(abstractC02024r.A0H, null);
        }
        if (z) {
            A0B(abstractC02024r);
        }
        abstractC02024r.A08 = null;
        A0H().A09(abstractC02024r);
    }
}
