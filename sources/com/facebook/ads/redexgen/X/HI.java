package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.PointerIconCompat;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: assets/audience_network.dex */
public final class HI {
    public static byte[] A00;
    public static String[] A01 = {"3j0XXMYozRpWsnvXKe1rzXWQBbAaitYs", "8SAd0IdLQ7uQDdeC35vGRPUD6WycKYQb", "pFVfrq6ZdYGU2Sk0mTFIkzSVISEtluF6", "aeeNQeRMWMsVQnESIW3prswcM5JkPPDK", "8OlZzMNt6Sq3j3NkBjOsUWsxO1CiKbb5", "QbqlUKfhYTMEZPCzY0htOzlsZIGpouDB", "eT7qhIkRVUWXszR1s3Q0sjBVPFWX6e2G", "mgn0vhuvylH2MB6kvEUvurVpynuJMPiJ"};
    public static final Map<String, Integer> A02;
    public static final Pattern A03;
    public static final Pattern A04;
    public static final Pattern A05;

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{Ev3Constants.Opcode.MEMORY_USAGE, -70, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.ARRAY_READ, -66, -72, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.UI_DRAW, -72, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.UI_DRAW, -72, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.UI_DRAW, -72, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.TIMER_WAIT, -72, Ev3Constants.Opcode.TIMER_WAIT, -128, -23, -3, -14, -19, -20, -25, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -25, -17, 6, -68, -73, -66, 8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -25, -17, 6, -68, -73, -66, 8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -25, -17, 6, -68, -73, -66, 8, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -25, -17, -75, -25, -71, Ev3Constants.Opcode.READ32, -25, -17, -75, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -25, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -31, -11, -22, -27, -28, -33, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_POSITION, -33, -25, -2, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -74, 0, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -33, -25, -2, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -74, 0, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -33, -25, -2, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -74, 0, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -33, -25, -2, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -74, 0, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -33, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_POLARITY, 18, 29, 26, 20, 22, 19, 29, Ev3Constants.Opcode.AND32, 22, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_READY, -30, Ev3Constants.Opcode.COM_WRITEFILE, -33, -29, Ev3Constants.Opcode.COM_GET, -27, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEFILE, -30, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_WRITE, -23, -19, Ev3Constants.Opcode.MAILBOX_WRITE, -2, 14, 18, -2, 10, -2, 15, 6, 11, 2, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -12, -9, -5, -7, -9, 14, 21, 31, 29, Ev3Constants.Opcode.OR16, 17, -33, -23, -34, -32, -24, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -72, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -68, -67, -65, -66, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_REMOVE, -33, Ev3Constants.Opcode.WRITEF, 7, 17, 26, 10, 27, 14, 20, 17, 10, 25, -31, -15, -18, -10, -19, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY, -69, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILENAME, -66, -66, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MEMORY_USAGE, -28, -23, -30, -13, -11, -13, -26, -10, -12, -26, 14, 19, 26, 14, 26, 23, 12, 31, 16, 2, 14, 17, 0, 11, 13, 25, 28, 24, 16, 22, 25, Ev3Constants.Opcode.OR16, 15, 28, 12, 22, 31, 15, -24, -12, -9, -13, -8, -18, -15, -16, -15, 0, -9, -5, 1, -3, -4, -16, 6, -18, -5, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE16, -34, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_OPEN, -31, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, -29, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_SET, -22, Ev3Constants.Opcode.COM_WRITEDATA, -33, -15, -18, -1, -8, -12, -4, -7, -15, -14, -5, -1, -4, -15, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_SET, -27, -34, Ev3Constants.Opcode.MAILBOX_READ, -27, Ev3Constants.Opcode.COM_SET, -20, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_OPEN, -31, -34, -17, -24, -28, -17, -30, -10, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_GET, 16, 13, 30, 23, 25, 13, 19, 17, 26, 32, 13, -32, Ev3Constants.Opcode.MAILBOX_CLOSE, -18, -25, -21, -24, -27, -14, -31, -29, -18, -31, -31, -22, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, -30, Ev3Constants.Opcode.MAILBOX_TEST, -33, -30, Ev3Constants.Opcode.COM_READDATA, -34, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_TEST, 5, 2, 19, 12, 16, 19, 4, 9, 10, 5, -67, -70, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READF, -66, -67, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, -25, -32, -24, Ev3Constants.Opcode.COM_REMOVE, -31, -30, -28, -29, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITEF, -30, -33, -16, -23, -15, -22, -33, -14, -29, -32, -22, -13, -29, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -75, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, -74, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STOP, -69, 10, 7, 24, 17, 25, 18, 7, 26, 11, 13, 24, 11, 31, 14, 11, 28, 21, 30, 31, 28, 27, 31, 25, 19, 29, 15, 15, 12, 29, 22, Ev3Constants.Opcode.OR16, 20, 26, 23, 16, 31, 24, 25, 25, Ev3Constants.Opcode.AND8, Ev3Constants.Opcode.AND8, 29, Ev3Constants.Opcode.OR32, 31, -18, -17, -17, -6, -3, -11, 3, -20, -10, -1, -17, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READ16, -31, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -72, Ev3Constants.Opcode.OUTPUT_POSITION, -65, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ16, 0, 3, 12, -1, -4, 12, 3, -3, 5, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_READY, -33, -30, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READY, -25, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_WRITE, -28, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_READY, -27, -24, Ev3Constants.Opcode.MAILBOX_TEST, -23, -22, Ev3Constants.Opcode.MAILBOX_CLOSE, -24, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, -28, -68, Ev3Constants.Opcode.READF, -71, -66, Ev3Constants.Opcode.READ16, -65, -73, Ev3Constants.Opcode.WRITE16, -57, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_TEST, 5, 6, 13, 17, 18, 21, 6, 7, 18, 3, -6, 2, -1, -9, 7, 15, 12, 4, 5, 14, 18, 15, 4, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -99, -75, 24, 35, 22, 22, 31, -4, 7, -6, -6, 3, 14, -6, 1, 1, 4, 12, 22, Ev3Constants.Opcode.OR16, 20, Ev3Constants.Opcode.XOR8, 25, 32, 31, 22, Ev3Constants.Opcode.XOR32, 21, 22, Ev3Constants.Opcode.XOR8, 32, 39, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.OR16, Ev3Constants.Opcode.AND32, 35, 6, 11, 1, 6, -2, 11, 15, 2, 1, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_WRITE, -57, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_READY, -73, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -70, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READDATA, -67, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -57, -74, -65, -75, -74, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TEST, -66, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -74, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -70, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -67, -69, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, 7, -4, 18, 9, 2, 13, 0, 0, 9, 29, 22, 30, 32, 31, 20, 25, 26, 23, 23, 32, 31, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY, -65, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE8, -70, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITE16, -67, -26, -29, -31, -30, -18, Ev3Constants.Opcode.MAILBOX_CLOSE, -23, -20, Ev3Constants.Opcode.MAILBOX_TEST, -26, 28, 25, 23, 24, Ev3Constants.Opcode.AND8, 19, Ev3Constants.Opcode.XOR16, 17, 30, 28, 25, 23, 24, Ev3Constants.Opcode.AND8, 23, 31, 28, 20, 21, 30, Ev3Constants.Opcode.OR32, 31, 20, Ev3Constants.Opcode.XOR16, 21, 28, 28, 31, 39, 22, 19, 17, 18, 30, 17, 28, 11, 35, -25, -28, -30, -29, -17, -30, -19, -32, -32, -23, 17, 14, 12, 13, 25, 12, 23, 10, 30, 35, 32, 30, 31, 43, 39, 32, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, 13, 10, 8, 9, 21, 20, 2, 13, 14, 16, 15, 26, 23, 21, 22, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.OR16, 19, 15, 21, 32, 19, 19, 28, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READ16, -31, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -69, -70, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READ, -69, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -71, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.FILE, 2, -1, -3, -2, 10, 9, 10, -5, -5, 2, -8, 2, 11, -5, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_READ, 18, 15, 19, 11, -57, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ16, -25, -28, -23, -32, -23, -3, -15, -9, -11, -2, 4, -15, Ev3Constants.Opcode.READF, -65, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE8, 21, 13, 12, 17, 29, 21, 9, 25, 29, 9, 21, 9, 26, 17, 22, 13, -75, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -67, -75, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -67, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -16, -24, -25, -20, -8, -16, -14, -11, -26, -21, -20, -25, -7, -15, -16, -11, 1, -7, -4, 1, -2, -4, -8, -15, -18, -26, -27, -22, -10, -18, -12, -26, -30, -24, -13, -26, -26, -17, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READ16, -66, 
        Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_WRITE, -65, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_WRITE, -25, -33, -34, -29, -17, -25, -19, -22, -20, -29, -24, -31, -31, -20, -33, -33, -24, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POWER, -30, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_WRITE, -34, -22, -30, -21, -34, -28, -31, Ev3Constants.Opcode.MAILBOX_READ, -23, -25, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_WRITE, 7, 3, -2, 8, 3, 1, 2, 14, -4, 6, 15, -1, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -98, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -96, -100, Ev3Constants.Opcode.OUTPUT_READ, 12, 8, 18, 19, 24, 17, 14, 18, 4, -27, -25, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_WRITE, -21, -31, -26, Ev3Constants.Opcode.READ16, -68, Ev3Constants.Opcode.COM_READDATA, -68, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_READ, 9, 6, -2, 6, -5, -3, -1, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND16, Ev3Constants.Opcode.OR32, Ev3Constants.Opcode.INIT_BYTES, 30, -27, -30, -33, -20, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, -24, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.MAILBOX_OPEN, -22, -19, Ev3Constants.Opcode.MAILBOX_READY, -23, -30, -32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.WRITE32, -57, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND, -28, -25, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ16, -70, Ev3Constants.Opcode.MEMORY_USAGE, -66, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MEMORY_USAGE, -67, -66, -57, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ8, -67, 28, 13, 24, 17, 19, 30, 17, 17, 26, 12, -3, 8, 1, 16, 17, 14, 13, 17, 11, 5, 15, 1, 30, 15, 26, 19, Ev3Constants.Opcode.AND8, 23, 29, 26, 19, Ev3Constants.Opcode.OR32, 32, 19, 18, Ev3Constants.Opcode.READF, -68, Ev3Constants.Opcode.READF, -68, Ev3Constants.Opcode.COM_SET, -68, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READF, -73, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -73, -68, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_POWER, 26, 15, 28, 31, -67, -74, -69, -72, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MAILBOX_WRITE, -30, Ev3Constants.Opcode.MAILBOX_READ, 13, 12, 20, 1, 2, 15, -1, 9, 18, 2, -12, -7, -10, -12, -16, -23, Ev3Constants.Opcode.XOR32, 29, 26, 29, 27, 27, 25, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.XOR32, Ev3Constants.Opcode.XOR8, Ev3Constants.Opcode.AND8, 29, -3, -16, -17, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITE16, 32, 21, 16, 15, -70, -73, -69, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_READY, -70, -73, -65, -74, -25, -28, -18, Ev3Constants.Opcode.COM_REMOVE, -31, Ev3Constants.Opcode.COM_WRITEFILE, -31, -22, Ev3Constants.Opcode.MAILBOX_READ, 25, 7, 10, 10, 18, 11, 8, 24, 21, 29, 20, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, 11, -7, 6, -4, 17, -6, 10, 7, 15, 6, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -33, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, -33, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, 13, 3, -1, 8, 8, -5, Ev3Constants.Opcode.MEMORY_USAGE, -69, -66, Ev3Constants.Opcode.READ8, -73, Ev3Constants.Opcode.ARRAY_APPEND, 12, 4, 18, -5, 5, 14, -2, -31, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITEF, -30, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READ, -29, Ev3Constants.Opcode.COM_GET, 29, 22, 11, 30, 15, 17, 28, 11, 35, -19, -26, Ev3Constants.Opcode.MAILBOX_TEST, -18, -33, -31, -20, -33, -13, -15, -20, -19, -11, 29, 26, 28, 19, 24, 17, 17, 28, 15, 15, 24, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.XOR32, 27, 27, Ev3Constants.Opcode.OR32, 24, Ev3Constants.Opcode.OR32, 43, 27, -31, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_RESET, -98, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.READ8, -68, -67, -57, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILE, -71, 11, 6, 4, -8, 11, 6, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_OPEN, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, -57, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, -4, -3, -6, -7, -3, -9, -15, -5, -19, -3, -16, -10, -13, -20, -5, -68, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_START, -71, -72, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READY, -75, Ev3Constants.Opcode.OUTPUT_START, 15, 0, 1, 12, -3, 11, 5, 7, 3, -3, -75, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -8, -28, -21, -21, -18, -10, -26, -15, -28, -28, -19};
    }

    static {
        A06();
        A05 = Pattern.compile(A05(1, 38, 33));
        A04 = Pattern.compile(A05(91, 49, 72));
        A03 = Pattern.compile(A05(39, 52, 80));
        A02 = new HashMap();
        A02.put(A05(140, 9, 118), -984833);
        A02.put(A05(149, 12, 51), -332841);
        Map<String, Integer> map = A02;
        Integer numValueOf = Integer.valueOf(Component.COLOR_CYAN);
        map.put(A05(161, 4, 61), numValueOf);
        A02.put(A05(165, 10, 98), -8388652);
        A02.put(A05(175, 5, 19), -983041);
        A02.put(A05(180, 5, 87), -657956);
        A02.put(A05(185, 6, 113), -6972);
        A02.put(A05(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_PLAY, 5, 66), -16777216);
        A02.put(A05(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_DURATION, 14, 21), -5171);
        A02.put(A05(210, 4, 47), Integer.valueOf(Component.COLOR_BLUE));
        A02.put(A05(214, 10, 106), -7722014);
        A02.put(A05(224, 5, 68), -5952982);
        A02.put(A05(229, 9, 20), -2180985);
        A02.put(A05(238, 9, 37), -10510688);
        A02.put(A05(247, 10, 70), -8388864);
        A02.put(A05(257, 9, 112), -2987746);
        A02.put(A05(266, 5, 100), -32944);
        A02.put(A05(271, 14, 111), -10185235);
        A02.put(A05(285, 8, 74), -1828);
        A02.put(A05(293, 7, 83), -2354116);
        A02.put(A05(300, 4, 82), numValueOf);
        A02.put(A05(304, 8, 49), -16777077);
        A02.put(A05(312, 8, 54), -16741493);
        A02.put(A05(ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION, 13, 82), -4684277);
        A02.put(A05(333, 8, 56), -5658199);
        A02.put(A05(341, 9, 47), -16751616);
        A02.put(A05(350, 8, 66), -5658199);
        A02.put(A05(358, 9, 47), -4343957);
        A02.put(A05(367, 11, 113), -7667573);
        A02.put(A05(378, 14, 65), -11179217);
        A02.put(A05(392, 10, 53), -29696);
        A02.put(A05(402, 10, 102), -6737204);
        A02.put(A05(ErrorMessages.ERROR_NXT_COULD_NOT_DECODE_ELEMENT, 7, 30), -7667712);
        A02.put(A05(ErrorMessages.ERROR_NXT_INVALID_GENERATE_COLOR, 10, 58), -1468806);
        A02.put(A05(429, 12, 38), -7357297);
        A02.put(A05(441, 13, 67), -12042869);
        A02.put(A05(454, 13, 7), -13676721);
        A02.put(A05(467, 13, 107), -13676721);
        A02.put(A05(480, 13, 111), -16724271);
        A02.put(A05(493, 10, 112), -7077677);
        A02.put(A05(503, 8, 121), -60269);
        A02.put(A05(511, 11, 79), -16728065);
        A02.put(A05(522, 7, 45), -9868951);
        A02.put(A05(529, 7, 11), -9868951);
        A02.put(A05(536, 10, 41), -14774017);
        A02.put(A05(546, 9, 95), -5103070);
        A02.put(A05(555, 11, 53), -1296);
        A02.put(A05(566, 11, 59), -14513374);
        Map<String, Integer> map2 = A02;
        Integer numValueOf2 = Integer.valueOf(Component.COLOR_MAGENTA);
        map2.put(A05(577, 7, 27), numValueOf2);
        A02.put(A05(584, 9, 43), -2302756);
        A02.put(A05(593, 10, 99), -460545);
        A02.put(A05(TypedValues.MotionType.TYPE_EASING, 4, 88), -10496);
        A02.put(A05(TypedValues.MotionType.TYPE_PATHMOTION_ARC, 9, 101), -2448096);
        A02.put(A05(616, 4, 1), -8355712);
        A02.put(A05(620, 5, 118), -16744448);
        A02.put(A05(625, 11, 90), -5374161);
        A02.put(A05(636, 4, 116), -8355712);
        A02.put(A05(640, 8, 118), -983056);
        A02.put(A05(648, 7, 125), -38476);
        A02.put(A05(655, 9, 98), -3318692);
        A02.put(A05(664, 6, 35), -11861886);
        A02.put(A05(670, 5, 6), -16);
        A02.put(A05(675, 5, 45), -989556);
        A02.put(A05(680, 8, 22), -1644806);
        A02.put(A05(688, 13, 13), -3851);
        A02.put(A05(701, 9, 96), -8586240);
        A02.put(A05(ErrorMessages.ERROR_SOUND_NOT_READY, 12, 118), -1331);
        A02.put(A05(722, 9, 29), -5383962);
        A02.put(A05(731, 10, 63), -1015680);
        A02.put(A05(741, 9, 117), -2031617);
        A02.put(A05(750, 20, 117), -329006);
        A02.put(A05(770, 9, 111), -2894893);
        A02.put(A05(779, 10, 64), -7278960);
        A02.put(A05(789, 9, 106), -2894893);
        A02.put(A05(798, 9, 124), -18751);
        A02.put(A05(807, 11, 102), -24454);
        A02.put(A05(818, 13, 115), -14634326);
        A02.put(A05(831, 12, 40), -7876870);
        A02.put(A05(843, 14, 45), -8943463);
        A02.put(A05(857, 14, 12), -8943463);
        A02.put(A05(871, 14, 91), -5192482);
        A02.put(A05(885, 11, 40), -32);
        A02.put(A05(896, 4, 107), Integer.valueOf(Component.COLOR_GREEN));
        A02.put(A05(TypedValues.Custom.TYPE_INT, 9, 32), -13447886);
        A02.put(A05(909, 5, 64), -331546);
        A02.put(A05(914, 7, 85), numValueOf2);
        A02.put(A05(921, 6, 35), -8388608);
        A02.put(A05(927, 16, 109), -10039894);
        A02.put(A05(943, 10, 13), -16777011);
        A02.put(A05(953, 12, 72), -4565549);
        A02.put(A05(965, 12, 81), -7114533);
        A02.put(A05(977, 14, 70), -12799119);
        A02.put(A05(991, 15, 34), -8689426);
        A02.put(A05(PointerIconCompat.TYPE_CELL, 17, 63), -16713062);
        A02.put(A05(1023, 15, 4), -12004916);
        A02.put(A05(1038, 15, 58), -3730043);
        A02.put(A05(1053, 12, 95), -15132304);
        A02.put(A05(1065, 9, 0), -655366);
        A02.put(A05(1074, 9, 100), -6943);
        A02.put(A05(1083, 8, 61), -6987);
        A02.put(A05(1091, 11, 32), -8531);
        A02.put(A05(ErrorMessages.ERROR_WEB_UNSUPPORTED_ENCODING, 4, 38), -16777088);
        A02.put(A05(ErrorMessages.ERROR_WEB_HTML_TEXT_DECODE_FAILED, 7, 95), -133658);
        A02.put(A05(ErrorMessages.ERROR_WEB_BUILD_REQUEST_DATA_NOT_TWO_ELEMENTS, 5, 126), -8355840);
        A02.put(A05(ErrorMessages.ERROR_WEB_JSON_TEXT_ENCODE_FAILED, 9, 59), -9728477);
        A02.put(A05(1127, 6, 64), -23296);
        A02.put(A05(1133, 9, 37), -47872);
        A02.put(A05(1142, 6, 58), -2461482);
        A02.put(A05(1148, 13, 30), -1120086);
        A02.put(A05(1161, 9, 113), -6751336);
        A02.put(A05(1170, 13, 97), -5247250);
        A02.put(A05(1183, 13, 115), -2396013);
        A02.put(A05(1196, 10, 32), -4139);
        A02.put(A05(1206, 9, 12), -9543);
        A02.put(A05(1215, 4, 111), -3308225);
        A02.put(A05(1219, 4, 18), -16181);
        A02.put(A05(1223, 4, 50), -2252579);
        A02.put(A05(1227, 10, 98), -5185306);
        A02.put(A05(1237, 6, 73), -8388480);
        A02.put(A05(1243, 13, 125), -10079335);
        A02.put(A05(1256, 3, 80), -65536);
        A02.put(A05(1266, 9, 13), -4419697);
        A02.put(A05(1275, 9, 58), -12490271);
        A02.put(A05(1284, 11, 107), -7650029);
        A02.put(A05(1295, 6, 6), -360334);
        A02.put(A05(ErrorMessages.ERROR_VIDEOPLAYER_FULLSCREEN_UNAVAILBLE, 10, 93), -744352);
        A02.put(A05(1311, 8, 6), -13726889);
        A02.put(A05(1319, 8, 49), -2578);
        A02.put(A05(1327, 6, 95), -6270419);
        A02.put(A05(1333, 6, 23), -4144960);
        A02.put(A05(1339, 7, 94), -7876885);
        A02.put(A05(1346, 9, 51), -9807155);
        A02.put(A05(1355, 9, 111), -9404272);
        A02.put(A05(1364, 9, 63), -9404272);
        A02.put(A05(1373, 4, 67), -1286);
        A02.put(A05(1377, 11, 111), -16711809);
        A02.put(A05(1388, 9, 123), -12156236);
        A02.put(A05(1397, 3, 50), -2968436);
        A02.put(A05(1400, 4, 2), -16744320);
        A02.put(A05(1404, 7, 25), -2572328);
        A02.put(A05(1411, 6, 92), -40121);
        A02.put(A05(1417, 11, 43), 0);
        A02.put(A05(1428, 9, 77), -12525360);
        A02.put(A05(1437, 6, 76), -1146130);
        A02.put(A05(1443, 5, 10), -663885);
        A02.put(A05(1448, 5, 6), -1);
        A02.put(A05(1453, 10, 93), -657931);
        A02.put(A05(1463, 6, 1), -256);
        A02.put(A05(1469, 11, 68), -6632142);
    }

    public static int A00(int i, int i2, int i3) {
        return A01(255, i, i2, i3);
    }

    public static int A01(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static int A02(String str) {
        return A04(str, true);
    }

    public static int A03(String str) {
        return A04(str, false);
    }

    public static int A04(String str, boolean z) throws NumberFormatException {
        int i;
        HD.A03(!TextUtils.isEmpty(str));
        String strReplace = str.replace(A05(0, 1, 106), A05(0, 0, 12));
        if (strReplace.charAt(0) == '#') {
            int i2 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i2;
            }
            if (strReplace.length() == 9) {
                return ((i2 & 255) << 24) | (i2 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith(A05(1262, 4, 115))) {
            Matcher matcher = (z ? A03 : A04).matcher(strReplace);
            if (matcher.matches()) {
                if (z) {
                    i = (int) (Float.parseFloat(matcher.group(4)) * 255.0f);
                } else {
                    i = Integer.parseInt(matcher.group(4), 10);
                }
                int i3 = Integer.parseInt(matcher.group(1), 10);
                int i4 = Integer.parseInt(matcher.group(2), 10);
                String[] strArr = A01;
                if (strArr[4].charAt(5) != strArr[0].charAt(5)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[1] = "i1bnGI2WXKaVYJXfMn7YRL5gejl76mTS";
                strArr2[6] = "Q8iEyI0G3jyYp4xQrSuJe5dBbsFXiWU7";
                return A01(i, i3, i4, Integer.parseInt(matcher.group(3), 10));
            }
        } else if (strReplace.startsWith(A05(1259, 3, 48))) {
            Matcher matcher2 = A05.matcher(strReplace);
            if (matcher2.matches()) {
                int i5 = Integer.parseInt(matcher2.group(1), 10);
                int i6 = Integer.parseInt(matcher2.group(2), 10);
                String[] strArr3 = A01;
                if (strArr3[1].charAt(5) != strArr3[6].charAt(5)) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A01;
                strArr4[1] = "ezVgRIoabJhxBCI2cvdFE20BeIZAp1Xu";
                strArr4[6] = "DgnKHI2mL4GHRbLV9UvsFWuJtUmEL3Fc";
                return A00(i5, i6, Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer color = A02.get(C0508Hs.A0M(strReplace));
            if (color != null) {
                return color.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
