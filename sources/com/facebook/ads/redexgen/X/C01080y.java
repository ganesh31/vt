package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.ads.AdError;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;
import kawa.Telnet;

/* renamed from: com.facebook.ads.redexgen.X.0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01080y extends BroadcastReceiver {
    public static byte[] A04;
    public static String[] A05 = {"Mqy89T38jyDNWJYJSU97Fc", "8J9Kjrdi7zCHtnCCZzRPzmuoDEsoDeEL", "VQNvZgn", "c7o7ADX8z3LY2p80YK3DAawzYrr5z54S", "gktsaQP9OjZySj1PqQ2WnsX4vKhqWtKG", "61ITioRvjCkhn", "SKricJIDyiylSn4Sa9TNq02zv28wIgF", "PC7X20f3JEut9CIsHKyQodWFOl4CO7PL"};
    public C0978a9 A00;
    public InterfaceC01070x A01;
    public C0896Xc A02;
    public String A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, Ev3Constants.Opcode.OUTPUT_READY, -75, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POWER, -75, Ev3Constants.Opcode.OUTPUT_READY, -73, Ev3Constants.Opcode.OUTPUT_READY, -75, -70, -96, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -70, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SPEED, -72, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.UI_BUTTON, -69, -74, -72, -70, -73, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.UI_BUTTON, -74, -71, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.UI_BUTTON, -66, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.READ16, -70, -57, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ16, -66, Ev3Constants.Opcode.READ16, -66, -74, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.UI_BUTTON, -74, -72, Ev3Constants.Opcode.READ16, -66, Ev3Constants.Opcode.READF, -66, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -71, -70, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ16, -57, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITE32, -70, -71, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_SET, -32, -34, -97, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_GET, -32, -32, Ev3Constants.Opcode.MAILBOX_READY, -97, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_TEST, -28, -97, Ev3Constants.Opcode.MAILBOX_READ, -33, -27, Ev3Constants.Opcode.COM_REMOVE, -29, -28, -27, Ev3Constants.Opcode.MAILBOX_READ, -27, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, -97, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, 13, 25, 23, Ev3Constants.Opcode.MAILBOX_OPEN, 16, 11, 13, 15, 12, 25, 25, 21, Ev3Constants.Opcode.MAILBOX_OPEN, 11, 14, 29, Ev3Constants.Opcode.MAILBOX_OPEN, 19, 24, 30, 15, 28, 29, 30, 19, 30, 19, 11, 22, Ev3Constants.Opcode.MAILBOX_OPEN, 13, 22, 19, 13, 21, 15, 14, -28, Ev3Constants.Opcode.OUTPUT_TEST, -75, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READ, -75, -75, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_READY, -71, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -70, Ev3Constants.Opcode.OUTPUT_POSITION, -72, -71, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -71, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -71, -71, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.FILE, -66, 127, -73, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -74, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.FILE, -68, 127, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.ARRAY_APPEND, 127, -70, -65, Ev3Constants.Opcode.MEMORY_USAGE, -74, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, -70, Ev3Constants.Opcode.MEMORY_USAGE, -70, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -67, 127, -75, -70, Ev3Constants.Opcode.ARRAY_APPEND, -66, -70, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_APPEND, -74, -75, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.ARRAY_APPEND, -57, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READ, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READ8, -57, -30, -18, -20, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -27, -32, -30, -28, -31, -18, -18, -22, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -32, -29, -14, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -24, -19, -13, -28, -15, -14, -13, -24, -13, -24, -32, -21, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -29, -24, -14, -17, -21, -32, -8, -28, -29, -71, -104, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.NOTE_TO_FREQ, -101, -106, -104, -102, -105, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_POWER, -96, Ev3Constants.Opcode.NOTE_TO_FREQ, -106, -103, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.NOTE_TO_FREQ, -98, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, -102, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TEST, -98, Ev3Constants.Opcode.OUTPUT_TEST, -98, -106, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.NOTE_TO_FREQ, -102, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_TEST, -106, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, -106, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_TEST, -106, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_SET, -106, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.OUTPUT_RESET, -66, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.ARRAY, -68, -66, Ev3Constants.Opcode.FILE, -67, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.BP1, -68, -65, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, -68, -57, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_READ, -70, -68, -66, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_SET, -107, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, -75, Ev3Constants.Opcode.ARRAY, -65, -128, -72, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -75, -73, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, -67, -128, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -74, Ev3Constants.Opcode.MEMORY_USAGE, -128, -69, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.FILENAME, -73, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, -69, Ev3Constants.Opcode.FILENAME, -69, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -66, -128, -69, -65, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY_APPEND, -73, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MEMORY_USAGE, -69, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILE, -128, -66, Ev3Constants.Opcode.ARRAY, -71, -71, -73, -74, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_REMOVE, -105, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_SET, -105, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.MAILBOX_READY, -105, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_TEST, -105, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE32, -32, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE16, -23, -11, -13, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -20, -25, -23, -21, -24, -11, -11, -15, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -25, -22, -7, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -17, -12, -6, -21, -8, -7, -6, -17, -6, -17, -25, -14, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -8, -21, -3, -25, -8, -22, Ev3Constants.Opcode.FILE, 21, Ev3Constants.Opcode.OR16, 31, -32, 24, 19, 21, 23, 20, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.OR16, 29, -32, 19, 22, Ev3Constants.Opcode.AND16, -32, 27, 32, Ev3Constants.Opcode.AND32, 23, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.AND32, 27, Ev3Constants.Opcode.AND32, 27, 19, 30, -32, Ev3Constants.Opcode.AND8, 23, Ev3Constants.Opcode.XOR16, 19, Ev3Constants.Opcode.AND8, 22, 17, Ev3Constants.Opcode.AND16, 23, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.XOR8, 23, Ev3Constants.Opcode.AND8, 17, 24, 19, 27, 30, 39, Ev3Constants.Opcode.AND8, 23, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_APPEND, -65, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, -65, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_USAGE, -102, Ev3Constants.Opcode.COM_WRITEDATA, -34, Ev3Constants.Opcode.MAILBOX_READY, -99, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, -34, -34, Ev3Constants.Opcode.MAILBOX_READ, -99, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, -30, -99, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, -29, Ev3Constants.Opcode.COM_SET, -31, -30, -29, Ev3Constants.Opcode.MAILBOX_OPEN, -29, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_TEST, -99, -31, Ev3Constants.Opcode.COM_SET, -26, Ev3Constants.Opcode.COM_READY, -31, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE32, -30, Ev3Constants.Opcode.COM_SET, -31, -27, Ev3Constants.Opcode.COM_SET, -31, Ev3Constants.Opcode.WRITE32, -30, -28, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.COM_SET, -30, -30, -73, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.UI_WRITE, -70, -75, -73, -71, -74, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.UI_WRITE, -75, -72, -57, Ev3Constants.Opcode.UI_WRITE, -67, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READ8, -71, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.READ8, -67, Ev3Constants.Opcode.READ8, -67, -75, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.FILENAME, -71, Ev3Constants.Opcode.READF, -75, Ev3Constants.Opcode.FILENAME, -72, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -57, -71, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ32, -71, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -57, Ev3Constants.Opcode.READ16, -73, -73, -71, -57, -57, Ev3Constants.Opcode.RANDOM};
    }

    static {
        A01();
    }

    public C01080y(C0896Xc c0896Xc, String str, C0978a9 c0978a9, InterfaceC01070x interfaceC01070x) {
        this.A02 = c0896Xc;
        this.A03 = str;
        this.A01 = interfaceC01070x;
        this.A00 = c0978a9;
    }

    public final void A02() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(A00(495, 48, 29) + this.A03);
        intentFilter.addAction(A00(291, 40, 74) + this.A03);
        intentFilter.addAction(A00(212, 40, 28) + this.A03);
        intentFilter.addAction(A00(135, 38, 117) + this.A03);
        intentFilter.addAction(A00(366, 36, 51) + this.A03);
        intentFilter.addAction(A00(49, 49, 32) + this.A03);
        intentFilter.addAction(A00(579, 37, 81) + this.A03);
        intentFilter.addAction(A00(770, 52, 31) + this.A03);
        intentFilter.addAction(A00(667, 52, 43) + this.A03);
        intentFilter.addAction(A00(402, 46, 38) + this.A03);
        C2Z.A00(this.A02).A06(this, intentFilter);
    }

    public final void A03() {
        try {
            C2Z.A00(this.A02).A05(this);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        String intentAction = A00(0, 1, 106);
        String[] parts = action.split(intentAction);
        String str = parts[0];
        if (this.A01 == null || str == null) {
            return;
        }
        String intentAction2 = A00(98, 37, 60);
        if (intentAction2.equals(str)) {
            this.A01.ABE(this.A00, null, true);
            return;
        }
        String intentAction3 = A00(173, 39, 17);
        boolean zEquals = intentAction3.equals(str);
        String[] parts2 = A05;
        String intentAction4 = parts2[0];
        if (intentAction4.length() != 22) {
            throw new RuntimeException();
        }
        A05[3] = "aZIvEWsb8DNHwIIatfYd47toXevBFNNm";
        if (zEquals) {
            this.A01.ABF(this.A00);
            return;
        }
        String intentAction5 = A00(Telnet.WONT, 39, 46);
        if (intentAction5.equals(str)) {
            InterfaceC01070x interfaceC01070x = this.A01;
            C0978a9 c0978a9 = this.A00;
            String[] parts3 = A05;
            if (parts3[3].charAt(4) != 'D') {
                A05[0] = "TqpNublq1V6zWfVafs4QLB";
                interfaceC01070x.ABG(c0978a9);
                return;
            } else {
                A05[3] = "eUYQ7IhEg8fLvUIhXbZonlQsFkme40oK";
                interfaceC01070x.ABG(c0978a9);
                return;
            }
        }
        String intentAction6 = A00(448, 47, 11);
        if (intentAction6.equals(str)) {
            this.A01.ABJ(this.A00);
            return;
        }
        String intentAction7 = A00(331, 35, 0);
        if (intentAction7.equals(str)) {
            if (IK.A1P(context)) {
                this.A01.ABI(this.A00, AdError.AD_PRESENTATION_ERROR);
                return;
            } else {
                this.A01.ABI(this.A00, AdError.INTERNAL_ERROR);
                return;
            }
        }
        String intentAction8 = A00(1, 48, 12);
        if (intentAction8.equals(str)) {
            this.A01.onInterstitialActivityDestroyed();
            return;
        }
        String intentAction9 = A00(543, 36, 52);
        if (intentAction9.equals(str)) {
            InterfaceC01070x interfaceC01070x2 = this.A01;
            String[] strArr = A05;
            String str2 = strArr[5];
            String intentAction10 = strArr[6];
            if (str2.length() != intentAction10.length()) {
                String[] strArr2 = A05;
                strArr2[5] = "PFaD7A78iWhw0";
                strArr2[6] = "Xokjp6dtHHi9pHEHnv2i6gjJxblfyLK";
                interfaceC01070x2.ABK();
                return;
            }
            String[] strArr3 = A05;
            strArr3[5] = "QgYf1mTjAK5D7";
            strArr3[6] = "MAH4q6CsALUjtSr7ZeRTo0JQtTwrXFy";
            interfaceC01070x2.ABK();
            return;
        }
        String intentAction11 = A00(719, 51, 58);
        if (intentAction11.equals(str)) {
            this.A01.ABM();
            return;
        }
        String intentAction12 = A00(616, 51, 125);
        if (!intentAction12.equals(str)) {
            return;
        }
        InterfaceC01070x interfaceC01070x3 = this.A01;
        String[] parts4 = A05;
        if (parts4[7].charAt(0) != 'P') {
            throw new RuntimeException();
        }
        A05[0] = "2dNMpRkIvORsTqY7tSIXPx";
        interfaceC01070x3.ABL();
    }
}
