package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import androidx.work.WorkRequest;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import gnu.kawa.functions.LispEscapeFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import kawa.Telnet;

/* loaded from: assets/audience_network.dex */
public final class WI implements BV {
    public static byte[] A0p;
    public static String[] A0q = {"WhKu7pkuAeXCsVE8uRhv3EZwgBp9riSc", "wrDeNyGLCWUv14ZggE2zPWUzu5gjoOIg", "xUs1VEgTJlmvEesGlKYim2mGX89Mn6Ap", "W8YnXYO8xf4ClNYvDZVYWX", "B88t6KSt5rHqx0X", "mP1RKkMa67OSAD0gBpbGTYhDs7d4UNMk", "rmkWP1gG3PZnRTV6Vu72xnpKfVt", "q3NSDD9bEbAX3BTi5XmjKvgCV917aeoR"};
    public static final BY A0r;
    public static final UUID A0s;
    public static final byte[] A0t;
    public static final byte[] A0u;
    public static final byte[] A0v;
    public static final byte[] A0w;
    public static final byte[] A0x;
    public byte A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public BX A0N;
    public C0366Br A0O;
    public HS A0P;
    public HS A0Q;
    public ByteBuffer A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public int[] A0b;
    public final SparseArray<C0366Br> A0c;
    public final InterfaceC0364Bn A0d;
    public final C0368Bu A0e;
    public final C0492Hc A0f;
    public final C0492Hc A0g;
    public final C0492Hc A0h;
    public final C0492Hc A0i;
    public final C0492Hc A0j;
    public final C0492Hc A0k;
    public final C0492Hc A0l;
    public final C0492Hc A0m;
    public final C0492Hc A0n;
    public final boolean A0o;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0p, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 12);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0p = new byte[]{Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.KEEP_ALIVE, -107, Ev3Constants.Opcode.JR_FALSE, -108, -106, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -107, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_WAIT, -98, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -98, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -98, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -98, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVEF_F, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_LTEQF, -107, -103, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POLARITY, -71, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ8, -67, Ev3Constants.Opcode.ARRAY_WRITE, -69, -57, -105, -67, Ev3Constants.Opcode.ARRAY_APPEND, -68, -71, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.ARRAY_READ, -72, -71, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.READF, -23, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ16, -25, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READF, -69, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.RANDOM, -98, -99, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_RESET, -102, -100, Ev3Constants.Opcode.TIMER_READ_US, -99, -99, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_START, -74, -75, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -75, -75, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_POLARITY, -75, -75, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.COM_READDATA, -65, Ev3Constants.Opcode.ARRAY_WRITE, -73, -71, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -66, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.CP_GTEQF, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.SYSTEM, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ8, -110, -128, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ32, -128, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, -57, Ev3Constants.Opcode.MEMORY_USAGE, -100, -70, Ev3Constants.Opcode.OUTPUT_POSITION, -98, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.OUTPUT_TEST, -98, -100, -97, Ev3Constants.Opcode.TIMER_READ_US, -110, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.ARRAY_WRITE, -71, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -74, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -68, -75, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.ARRAY_APPEND, -71, -67, -75, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -65, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_WRITE, -71, -65, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.ARRAY_APPEND, -65, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.ARRAY_APPEND, -71, -67, -75, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -65, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -75, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -68, -75, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -75, -71, -66, -73, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.ARRAY_READ, -75, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.CP_GTEQ16, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_GTEQ8, 127, Ev3Constants.Opcode.UI_DRAW, 127, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP2, 127, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP1, 127, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.MOVE16_32, 127, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.JR_GTEQ32, -69, -25, -26, -20, Ev3Constants.Opcode.MAILBOX_CLOSE, -26, -20, -69, -25, -27, -24, -71, -28, -33, -25, -104, Ev3Constants.Opcode.COM_READ, -67, -68, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -68, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -68, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.TIMER_READ_US, -70, -75, -67, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.COM_WRITEDATA, -57, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, -102, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.OUTPUT_STOP, -104, Ev3Constants.Opcode.OUTPUT_POWER, -103, -98, Ev3Constants.Opcode.OUTPUT_STOP, -100, Ev3Constants.Opcode.BP0, -104, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, -102, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.MEMORY_USAGE, -16, -28, Ev3Constants.Opcode.COM_TEST, -6, -15, -26, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP2, 127, Ev3Constants.Opcode.JR_EQ8, 127, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_NEQ8, 127, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.MOVE32_32, -68, -71, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, -105, -29, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_READ, -32, -27, -34, -105, -22, Ev3Constants.Opcode.MAILBOX_OPEN, -28, -25, -29, Ev3Constants.Opcode.MAILBOX_READY, -105, -22, -32, -15, Ev3Constants.Opcode.MAILBOX_READY, -105, -26, -20, -21, -105, -26, Ev3Constants.Opcode.MAILBOX_CLOSE, -105, -23, Ev3Constants.Opcode.MAILBOX_OPEN, -27, -34, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -71, -72, -66, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_READDATA, -34, -33, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.ARRAY_APPEND, -19, -30, -15, -8, -17, -13, -28, -29, -97, Ev3Constants.Opcode.COM_GET, -15, -32, -30, -22, -97, -27, -18, -12, -19, -29, -97, -31, -12, -13, -97, Ev3Constants.Opcode.ARRAY_WRITE, -18, -19, -13, -28, -19, -13, Ev3Constants.Opcode.ARRAY_APPEND, -19, -30, Ev3Constants.Opcode.READ32, -28, -8, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_READ, -97, -10, -32, -14, -97, -19, -18, -13, -97, -27, -18, -12, -19, -29, Ev3Constants.Opcode.JR_LTF, -102, -106, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.KEEP_ALIVE, -107, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP3, -106, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.BP3, -107, Ev3Constants.Opcode.JR_TRUE, -107, Ev3Constants.Opcode.TIMER_READ, -106, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.JR_TRUE, -107, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.JR_TRUE, Ev3Constants.Opcode.UI_DRAW, -101, -106, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_GET, -103, 127, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, -75, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.BP3, 127, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, -99, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -70, -65, -72, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.FILE, -65, -67, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.MEMORY_USAGE, -74, -75, Ev3Constants.Opcode.JR_NEQ16, -70, -65, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.OUTPUT_POWER, -70, -66, Ev3Constants.Opcode.ARRAY, -67, -74, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -67, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -68, Ev3Constants.Opcode.ARRAY_APPEND, 127, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.TIMER_READ, -108, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.TIMER_READ, -102, -107, -104, -97, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.BP3, -110, Ev3Constants.Opcode.BP3, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.BP3, -108, -102, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.CP_LT32, -107, -104, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.JR_LTEQ32, -107, -103, Ev3Constants.Opcode.TIMER_READ_US, -102, Ev3Constants.Opcode.TIMER_READ_US, -107, -108, Ev3Constants.Opcode.CP_LT32, -108, -107, -102, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.BP_SET, -107, -101, -108, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.READ32, -14, -23, -15, -26, -19, -23, -30, -99, Ev3Constants.Opcode.COM_READY, -30, -28, -22, -30, -21, -15, -99, -30, -23, -30, -22, -30, -21, -15, -16, -99, -21, -20, -15, -99, -16, -14, -19, -19, -20, -17, -15, -30, -31, -102, -69, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -72, -75, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.FILE, -66, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -73, -65, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -66, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -69, Ev3Constants.Opcode.ARRAY, -70, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_LTEQF, -104, Ev3Constants.Opcode.CP_GT16, -97, Ev3Constants.Opcode.BP2, -107, -110, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.CP_GT16, -97, Ev3Constants.Opcode.BP2, -101, -110, -105, -99, Ev3Constants.Opcode.CP_GT16, -107, Ev3Constants.Opcode.RANDOM, -105, Ev3Constants.Opcode.KEEP_ALIVE, -99, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.CP_GT16, -106, Ev3Constants.Opcode.BP2, -100, -108, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.TIMER_READ_US, -104, -98, -105, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.COM_SET, -32, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_SET, -104, Ev3Constants.Opcode.OUTPUT_POWER, -103, Ev3Constants.Opcode.BP2, -99, -103, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.TIMER_READY, -104, -104, -72, Ev3Constants.Opcode.ARRAY_APPEND, -71, Ev3Constants.Opcode.OUTPUT_READY, -67, -71, -108, -70, -71, Ev3Constants.Opcode.OUTPUT_POSITION, -99, Ev3Constants.Opcode.COM_REMOVE, -30, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.JR_GT8, -127, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE8_F, 127, -104, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_RESET, -102, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.MATH, -98, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.CP_GT32, -106, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.MATH, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -104, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.CP_GT32, -96, Ev3Constants.Opcode.BP3, -106, -97, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.CP_GT32, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POWER, -103, -101, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.MAILBOX_READ, -29, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READF, -72, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_SET, -72, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, -106, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_POSITION, -75, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.OUTPUT_STOP, -75, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.CP_GTEQ8, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.CP_NEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MEMORY_USAGE, -70, -68, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POWER, -66, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_GTF, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.JR_LT32, Ev3Constants.Opcode.NOTE_TO_FREQ, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE16, -66, -66, -67, Ev3Constants.Opcode.FILENAME, 
        -69, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -74, -71, Ev3Constants.Opcode.OUTPUT_READ, -100, Ev3Constants.Opcode.OUTPUT_SPEED, -100, -106, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.JR_LTEQ32, 127, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.CP_GTEQ16, -13, -25, -6, -8, -11, -7, -15, -25, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -70, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -72, -12, -30, -33, -22};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0292  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A08(com.facebook.ads.redexgen.X.BW r11, com.facebook.ads.redexgen.X.C0366Br r12, int r13) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WI.A08(com.facebook.ads.redexgen.X.BW, com.facebook.ads.redexgen.X.Br, int):void");
    }

    static {
        A06();
        A0r = new WK();
        A0w = new byte[]{Ev3Constants.Opcode.MOVE8_16, 10, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, 32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_32, 32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, 10};
        A0x = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0t = C0508Hs.A0i(A03(539, 90, 83));
        A0u = new byte[]{Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.MOVE32_32, 32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE32_32, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.MOVE8_8, Ev3Constants.Opcode.RL8};
        A0v = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0s = new UUID(72057594037932032L, -9223371306706625679L);
    }

    public WI() {
        this(0);
    }

    public WI(int i) {
        this(new WL(), i);
    }

    public WI(InterfaceC0364Bn interfaceC0364Bn, int i) {
        this.A0K = -1L;
        this.A0M = -9223372036854775807L;
        this.A0G = -9223372036854775807L;
        this.A0H = -9223372036854775807L;
        this.A0F = -1L;
        this.A0J = -1L;
        this.A0E = -9223372036854775807L;
        this.A0d = interfaceC0364Bn;
        this.A0d.A8W(new WJ(this, null));
        this.A0o = (i & 1) == 0;
        this.A0e = new C0368Bu();
        this.A0c = new SparseArray<>();
        this.A0k = new C0492Hc(4);
        this.A0n = new C0492Hc(ByteBuffer.allocate(4).putInt(-1).array());
        this.A0l = new C0492Hc(4);
        this.A0i = new C0492Hc(HY.A03);
        this.A0h = new C0492Hc(4);
        this.A0j = new C0492Hc();
        this.A0m = new C0492Hc();
        this.A0f = new C0492Hc(8);
        this.A0g = new C0492Hc();
    }

    private int A00(BW bw, InterfaceC0360Bh interfaceC0360Bh, int i) throws InterruptedException, IOException {
        int bytesRead;
        int strippedBytesLeft = this.A0j.A04();
        if (strippedBytesLeft > 0) {
            bytesRead = Math.min(i, strippedBytesLeft);
            interfaceC0360Bh.AEX(this.A0j, bytesRead);
        } else {
            bytesRead = interfaceC0360Bh.AEW(bw, i, false);
        }
        this.A07 += bytesRead;
        this.A08 += bytesRead;
        return bytesRead;
    }

    private long A01(long j) throws C9Y {
        long j2 = this.A0M;
        if (j2 != -9223372036854775807L) {
            return C0508Hs.A0F(j, j2, 1000L);
        }
        throw new C9Y(A03(FullScreenVideoUtil.FULLSCREEN_VIDEO_DIALOG_FLAG, 54, 68));
    }

    /* JADX WARN: Incorrect condition in loop: B:21:0x0064 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.facebook.ads.redexgen.X.InterfaceC0357Be A02() {
        /*
            r11 = this;
            long r3 = r11.A0K
            r8 = 0
            r1 = -1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L2e
            long r3 = r11.A0H
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L2e
            com.facebook.ads.redexgen.X.HS r0 = r11.A0Q
            if (r0 == 0) goto L2e
            int r0 = r0.A02()
            if (r0 == 0) goto L2e
            com.facebook.ads.redexgen.X.HS r0 = r11.A0P
            if (r0 == 0) goto L2e
            int r1 = r0.A02()
            com.facebook.ads.redexgen.X.HS r0 = r11.A0Q
            int r0 = r0.A02()
            if (r1 == r0) goto L3a
        L2e:
            r11.A0Q = r8
            r11.A0P = r8
            long r1 = r11.A0H
            com.facebook.ads.redexgen.X.WU r0 = new com.facebook.ads.redexgen.X.WU
            r0.<init>(r1)
            return r0
        L3a:
            com.facebook.ads.redexgen.X.HS r0 = r11.A0Q
            int r7 = r0.A02()
            int[] r9 = new int[r7]
            long[] r6 = new long[r7]
            long[] r5 = new long[r7]
            long[] r4 = new long[r7]
            r10 = 0
        L49:
            if (r10 >= r7) goto L61
            com.facebook.ads.redexgen.X.HS r0 = r11.A0Q
            long r0 = r0.A03(r10)
            r4[r10] = r0
            long r0 = r11.A0K
            com.facebook.ads.redexgen.X.HS r2 = r11.A0P
            long r2 = r2.A03(r10)
            long r0 = r0 + r2
            r6[r10] = r0
            int r10 = r10 + 1
            goto L49
        L61:
            r10 = 0
        L62:
            int r0 = r7 + (-1)
            if (r10 >= r0) goto L7c
            int r0 = r10 + 1
            r0 = r6[r0]
            r2 = r6[r10]
            long r0 = r0 - r2
            int r2 = (int) r0
            r9[r10] = r2
            int r0 = r10 + 1
            r2 = r4[r0]
            r0 = r4[r10]
            long r2 = r2 - r0
            r5[r10] = r2
            int r10 = r10 + 1
            goto L62
        L7c:
            int r10 = r7 + (-1)
            long r2 = r11.A0K
            long r0 = r11.A0L
            long r2 = r2 + r0
            int r0 = r7 + (-1)
            r0 = r6[r0]
            long r2 = r2 - r0
            int r0 = (int) r2
            r9[r10] = r0
            int r10 = r7 + (-1)
            long r0 = r11.A0H
            int r2 = r7 + (-1)
            r2 = r4[r2]
            long r0 = r0 - r2
            r5[r10] = r0
            r11.A0Q = r8
            r11.A0P = r8
            com.facebook.ads.redexgen.X.WZ r0 = new com.facebook.ads.redexgen.X.WZ
            r0.<init>(r9, r6, r5, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WI.A02():com.facebook.ads.redexgen.X.Be");
    }

    private void A05() {
        this.A07 = 0;
        this.A08 = 0;
        this.A09 = 0;
        this.A0S = false;
        this.A0X = false;
        this.A0U = false;
        this.A0A = 0;
        this.A00 = (byte) 0;
        this.A0T = false;
        this.A0j.A0V();
    }

    private void A07(BW bw, int i) throws InterruptedException, IOException {
        if (this.A0k.A07() >= i) {
            return;
        }
        if (this.A0k.A05() < i) {
            C0492Hc c0492Hc = this.A0k;
            c0492Hc.A0b(Arrays.copyOf(c0492Hc.A00, Math.max(this.A0k.A00.length * 2, i)), this.A0k.A07());
        }
        byte[] bArr = this.A0k.A00;
        int iA07 = this.A0k.A07();
        if (A0q[6].length() != 27) {
            throw new RuntimeException();
        }
        String[] strArr = A0q;
        strArr[0] = "ZmQc4cegfKT6TM2j1HdEhTMrEsYvVAK8";
        strArr[2] = "PLs1alOmXmQPSsdSdZUe4T02xUG6CaQT";
        bw.readFully(bArr, iA07, i - this.A0k.A07());
        this.A0k.A0X(i);
    }

    private void A09(BW bw, byte[] bArr, int i) throws InterruptedException, IOException {
        int length = bArr.length + i;
        int sizeWithPrefix = this.A0m.A05();
        if (sizeWithPrefix < length) {
            int sizeWithPrefix2 = length + i;
            this.A0m.A00 = Arrays.copyOf(bArr, sizeWithPrefix2);
        } else {
            System.arraycopy(bArr, 0, this.A0m.A00, 0, bArr.length);
        }
        byte[] bArr2 = this.A0m.A00;
        int sizeWithPrefix3 = bArr.length;
        bw.readFully(bArr2, sizeWithPrefix3, i);
        this.A0m.A0W(length);
    }

    private void A0A(BW bw, byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iMin = Math.min(i2, this.A0j.A04());
        int pendingStrippedBytes = i2 - iMin;
        bw.readFully(bArr, i + iMin, pendingStrippedBytes);
        if (iMin > 0) {
            this.A0j.A0c(bArr, i, iMin);
        }
        int pendingStrippedBytes2 = this.A07;
        this.A07 = pendingStrippedBytes2 + i2;
    }

    private void A0B(C0366Br c0366Br, long j) {
        if (c0366Br.A0X != null) {
            C0367Bs c0367Bs = c0366Br.A0X;
            if (A0q[6].length() != 27) {
                throw new RuntimeException();
            }
            A0q[6] = "nKrIVrdQs7NkqXN01cL0onp1lFd";
            c0367Bs.A03(c0366Br, j);
        } else {
            if (A03(843, 11, 89).equals(c0366Br.A0Y)) {
                A0C(c0366Br, A03(33, 19, 7), 19, 1000L, A0x);
            } else {
                if (A03(833, 10, 57).equals(c0366Br.A0Y)) {
                    A0C(c0366Br, A03(14, 19, 109), 21, WorkRequest.MIN_BACKOFF_MILLIS, A0v);
                }
            }
            c0366Br.A0W.AEY(j, this.A01, this.A08, 0, c0366Br.A0V);
        }
        this.A0V = true;
        A05();
    }

    private void A0C(C0366Br c0366Br, String str, int i, long j, byte[] bArr) {
        A0D(this.A0m.A00, this.A0C, str, i, j, bArr);
        InterfaceC0360Bh interfaceC0360Bh = c0366Br.A0W;
        C0492Hc c0492Hc = this.A0m;
        interfaceC0360Bh.AEX(c0492Hc, c0492Hc.A07());
        this.A08 += this.A0m.A07();
    }

    public static void A0D(byte[] bArr, long j, String str, int i, long j2, byte[] bArr2) {
        byte[] timeCodeData;
        if (j == -9223372036854775807L) {
            timeCodeData = bArr2;
        } else {
            int i2 = (int) (j / 3600000000L);
            long j3 = j - ((i2 * 3600) * 1000000);
            int i3 = (int) (j3 / 60000000);
            long j4 = j3 - ((i3 * 60) * 1000000);
            int lastValue = (int) (j4 / 1000000);
            int seconds = (int) ((j4 - (lastValue * 1000000)) / j2);
            timeCodeData = C0508Hs.A0i(String.format(Locale.US, str, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(lastValue), Integer.valueOf(seconds)));
        }
        System.arraycopy(timeCodeData, 0, bArr, i, bArr2.length);
    }

    private boolean A0E(C0355Bc c0355Bc, long j) {
        if (this.A0Y) {
            this.A0J = j;
            c0355Bc.A00 = this.A0F;
            this.A0Y = false;
            return true;
        }
        boolean z = this.A0a;
        String[] strArr = A0q;
        if (strArr[0].charAt(31) == strArr[2].charAt(31)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0q;
        strArr2[1] = "bgcuSmmv9nMD5qNgR1ZnJGCWOsXR4zDF";
        strArr2[5] = "rXrXJdml0w7r8hjghYXvJH5LLiJomjK3";
        if (z) {
            long j2 = this.A0J;
            if (j2 != -1) {
                c0355Bc.A00 = j2;
                this.A0J = -1L;
                return true;
            }
        }
        return false;
    }

    public static boolean A0F(String str) {
        if (!A03(PointerIconCompat.TYPE_CELL, 5, 58).equals(str) && !A03(PointerIconCompat.TYPE_COPY, 5, 20).equals(str) && !A03(902, 7, 72).equals(str)) {
            String strA03 = A03(953, 14, 105);
            String[] strArr = A0q;
            if (strArr[1].charAt(15) == strArr[5].charAt(15)) {
                A0q[7] = "rYhgwmDh4TKBcj4Uwcvshsmah3Wf4ae0";
                if (!strA03.equals(str) && !A03(923, 15, 86).equals(str) && !A03(909, 14, 120).equals(str) && !A03(938, 15, 24).equals(str) && !A03(967, 16, 18).equals(str) && !A03(983, 15, 111).equals(str)) {
                    String[] strArr2 = A0q;
                    if (strArr2[1].charAt(15) != strArr2[5].charAt(15)) {
                        throw new RuntimeException();
                    }
                    A0q[6] = "rlxG2GXYid9bCHwXApke8Gz33sW";
                    if (!A03(998, 8, 91).equals(str) && !A03(154, 6, 102).equals(str) && !A03(181, 8, 87).equals(str) && !A03(74, 5, 126).equals(str) && !A03(128, 9, 102).equals(str) && !A03(137, 9, 8).equals(str) && !A03(79, 5, 124).equals(str) && !A03(116, 6, 59).equals(str) && !A03(173, 8, 62).equals(str) && !A03(84, 5, 98).equals(str) && !A03(89, 13, 62).equals(str) && !A03(102, 14, 86).equals(str) && !A03(122, 6, 17).equals(str) && !A03(146, 8, 39).equals(str) && !A03(ComponentConstants.TEXTBOX_PREFERRED_WIDTH, 13, 79).equals(str)) {
                        boolean zEquals = A03(843, 11, 89).equals(str);
                        String[] strArr3 = A0q;
                        if (strArr3[0].charAt(31) != strArr3[2].charAt(31)) {
                            String[] strArr4 = A0q;
                            strArr4[1] = "DfP1dlVZEdoO22ggDOih4DhJX4h9DttB";
                            strArr4[5] = "iPMsbxRLvFu5COzgJWPWeI2fmUuAHT3S";
                            if (!zEquals && !A03(833, 10, 57).equals(str) && !A03(854, 8, 119).equals(str) && !A03(823, 10, 117).equals(str) && !A03(815, 8, 17).equals(str)) {
                                return false;
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    public static int[] A0H(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        if (iArr.length >= i) {
            return iArr;
        }
        return new int[Math.max(iArr.length * 2, i)];
    }

    public final void A0I(int i) throws C9Y {
        if (i == 160) {
            if (this.A04 != 2) {
                return;
            }
            if (!this.A0W) {
                this.A01 |= 1;
            }
            SparseArray<C0366Br> sparseArray = this.A0c;
            int i2 = this.A05;
            String[] strArr = A0q;
            if (strArr[1].charAt(15) != strArr[5].charAt(15)) {
                throw new RuntimeException();
            }
            A0q[6] = "RSkrjtrH0DZIu64VznKeQu280Ie";
            A0B(sparseArray.get(i2), this.A0D);
            this.A04 = 0;
            return;
        }
        if (i == 174) {
            if (A0F(this.A0O.A0Y)) {
                C0366Br c0366Br = this.A0O;
                c0366Br.A09(this.A0N, c0366Br.A0N);
                SparseArray<C0366Br> sparseArray2 = this.A0c;
                String[] strArr2 = A0q;
                if (strArr2[1].charAt(15) != strArr2[5].charAt(15)) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0q;
                strArr3[1] = "74pxEvdQlKznF5jgDPRjEQh8ucb6bJbJ";
                strArr3[5] = "78ui8XRcTlU5cJPgzooakknZ4h2HRrWY";
                sparseArray2.put(this.A0O.A0N, this.A0O);
            }
            this.A0O = null;
            return;
        }
        if (i == 19899) {
            int i3 = this.A0B;
            if (i3 != -1) {
                long j = this.A0I;
                if (j != -1) {
                    if (i3 != 475249515) {
                        return;
                    }
                    this.A0F = j;
                    return;
                }
            }
            throw new C9Y(A03(667, 50, 26));
        }
        if (i == 25152) {
            if (!this.A0O.A0c) {
                return;
            }
            if (this.A0O.A0V != null) {
                this.A0O.A0U = new DrmInitData(new DrmInitData.SchemeData(AnonymousClass99.A04, A03(1024, 10, 63), this.A0O.A0V.A03));
                return;
            }
            throw new C9Y(A03(449, 55, 115));
        }
        if (i == 28032) {
            if (!this.A0O.A0c || this.A0O.A0f == null) {
                return;
            } else {
                throw new C9Y(A03(243, 53, 10));
            }
        }
        if (i == 357149030) {
            if (this.A0M == -9223372036854775807L) {
                this.A0M = 1000000L;
            }
            long j2 = this.A0G;
            if (j2 == -9223372036854775807L) {
                return;
            }
            this.A0H = A01(j2);
            return;
        }
        if (i != 374648427) {
            if (i != 475249515 || this.A0a) {
                return;
            }
            this.A0N.AEd(A02());
            this.A0a = true;
            return;
        }
        if (this.A0c.size() != 0) {
            this.A0N.A5G();
            return;
        }
        throw new C9Y(A03(756, 26, 64));
    }

    public final void A0J(int i, double d) {
        if (i == 181) {
            this.A0O.A0O = (int) d;
            return;
        }
        if (i != 17545) {
            switch (i) {
                case 21969:
                    this.A0O.A06 = (float) d;
                    return;
                case 21970:
                    this.A0O.A07 = (float) d;
                    return;
                case 21971:
                    this.A0O.A04 = (float) d;
                    return;
                case 21972:
                    this.A0O.A05 = (float) d;
                    return;
                case 21973:
                    this.A0O.A02 = (float) d;
                    return;
                case 21974:
                    this.A0O.A03 = (float) d;
                    return;
                case 21975:
                    this.A0O.A08 = (float) d;
                    return;
                case 21976:
                    this.A0O.A09 = (float) d;
                    return;
                case 21977:
                    this.A0O.A00 = (float) d;
                    return;
                case 21978:
                    this.A0O.A01 = (float) d;
                    return;
                default:
                    return;
            }
        }
        long j = (long) d;
        if (A0q[6].length() != 27) {
            throw new RuntimeException();
        }
        String[] strArr = A0q;
        strArr[1] = "WDka1mf2CsNw4QigexbDbEebuBmvSt6W";
        strArr[5] = "iBpV8TklpIMmAuqgJkVlWV9x0VAmPj3X";
        this.A0G = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x02b2, code lost:
    
        r17.A04 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02b6, code lost:
    
        r4 = r17.A0b[0];
        r2 = com.facebook.ads.redexgen.X.WI.A0q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02cd, code lost:
    
        if (r2[0].charAt(31) == r2[2].charAt(31)) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02cf, code lost:
    
        r2 = com.facebook.ads.redexgen.X.WI.A0q;
        r2[3] = "RwuJZhEYbPwrYhgspkpAZU";
        r2[4] = "DTAVHXJ2rXJnopR";
        A08(r20, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02df, code lost:
    
        A08(r20, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0107, code lost:
    
        if (r18 == 163) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0109, code lost:
    
        r1 = r17.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010d, code lost:
    
        if (r1 >= r17.A02) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010f, code lost:
    
        A08(r20, r5, r17.A0b[r1]);
        A0B(r5, r17.A0D + ((r17.A03 * r5.A0F) / 1000));
        r17.A03++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012b, code lost:
    
        if (r18 == 163) goto L135;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A0K(int r18, int r19, com.facebook.ads.redexgen.X.BW r20) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WI.A0K(int, int, com.facebook.ads.redexgen.X.BW):void");
    }

    public final void A0L(int i, long j) throws C9Y {
        String strA03 = A03(0, 14, 21);
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw new C9Y(A03(327, 21, 88) + j + strA03);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw new C9Y(A03(348, 21, 41) + j + strA03);
        }
        switch (i) {
            case 131:
                this.A0O.A0Q = (int) j;
                return;
            case 136:
                this.A0O.A0Z = j == 1;
                return;
            case 155:
                this.A0C = A01(j);
                return;
            case 159:
                this.A0O.A0B = (int) j;
                return;
            case 176:
                C0366Br c0366Br = this.A0O;
                int i2 = (int) j;
                if (A0q[6].length() != 27) {
                    c0366Br.A0R = i2;
                    return;
                }
                String[] strArr = A0q;
                strArr[0] = "XVxg7oDCnYjszKvzMZsUUQ807hVNhLoA";
                strArr[2] = "0ue5jS5NLDJS8BF8ykMkIp2Moa1xs6hP";
                c0366Br.A0R = i2;
                return;
            case 179:
                this.A0Q.A04(A01(j));
                return;
            case 186:
                this.A0O.A0J = (int) j;
                return;
            case 215:
                C0366Br c0366Br2 = this.A0O;
                int i3 = (int) j;
                if (A0q[6].length() != 27) {
                    c0366Br2.A0N = i3;
                    return;
                }
                String[] strArr2 = A0q;
                strArr2[3] = "l2vw1fgJd0VDbhIrSAi3kG";
                strArr2[4] = "etUjpNfhe8S13q3";
                c0366Br2.A0N = i3;
                return;
            case 231:
                this.A0E = A01(j);
                return;
            case LispEscapeFormat.ESCAPE_NORMAL /* 241 */:
                if (this.A0Z) {
                    return;
                }
                this.A0P.A04(j);
                this.A0Z = true;
                return;
            case Telnet.WILL /* 251 */:
                this.A0W = true;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw new C9Y(A03(296, 16, 108) + j + strA03);
            case 17029:
                if (j >= 1 && j <= 2) {
                    return;
                }
                throw new C9Y(A03(377, 19, 14) + j + strA03);
            case 17143:
                if (j == 1) {
                    return;
                }
                throw new C9Y(A03(433, 16, 96) + j + strA03);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw new C9Y(A03(312, 15, 66) + j + strA03);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw new C9Y(A03(52, 22, 72) + j + strA03);
            case 21420:
                this.A0I = this.A0K + j;
                return;
            case 21432:
                int i4 = (int) j;
                if (i4 == 0) {
                    this.A0O.A0P = 0;
                    return;
                }
                if (i4 == 1) {
                    this.A0O.A0P = 2;
                    return;
                }
                if (i4 == 3) {
                    this.A0O.A0P = 1;
                    return;
                }
                String[] strArr3 = A0q;
                String str = strArr3[0];
                String str2 = strArr3[2];
                int layout = str.charAt(31);
                if (layout != str2.charAt(31)) {
                    String[] strArr4 = A0q;
                    strArr4[0] = "NNPHYzuIxoVCpcvyGp46FNV8jONBlxcC";
                    strArr4[2] = "dKLj6aoBrKwCeS1TbngdnlPxGSMw9Ifn";
                    if (i4 != 15) {
                        return;
                    }
                    this.A0O.A0P = 3;
                    return;
                }
                break;
            case 21680:
                this.A0O.A0I = (int) j;
                return;
            case 21682:
                this.A0O.A0H = (int) j;
                return;
            case 21690:
                this.A0O.A0G = (int) j;
                return;
            case 21930:
                this.A0O.A0a = j == 1;
                return;
            case 22186:
                this.A0O.A0S = j;
                return;
            case 22203:
                this.A0O.A0T = j;
                return;
            case 25188:
                this.A0O.A0A = (int) j;
                return;
            case 2352003:
                this.A0O.A0F = (int) j;
                return;
            case 2807729:
                this.A0M = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        int i5 = (int) j;
                        if (i5 == 1) {
                            this.A0O.A0C = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.A0O.A0C = 1;
                            return;
                        }
                    case 21946:
                        int i6 = (int) j;
                        if (i6 != 1) {
                            if (A0q[7].charAt(2) == 'J') {
                                throw new RuntimeException();
                            }
                            String[] strArr5 = A0q;
                            strArr5[1] = "Kj3FE77SqtP8skZgqIoOHsVkhTzxuZMY";
                            strArr5[5] = "lEoYkqiqBcXObqrgLJbRKLzsvFbWD6uL";
                            if (i6 != 16) {
                                String[] strArr6 = A0q;
                                if (strArr6[3].length() != strArr6[4].length()) {
                                    A0q[7] = "mV5wi4RdAtLICzfql5r9CviPSqv5gEzL";
                                    if (i6 == 18) {
                                        this.A0O.A0E = 7;
                                        return;
                                    } else if (i6 != 6 && i6 != 7) {
                                        return;
                                    }
                                }
                            } else {
                                C0366Br c0366Br3 = this.A0O;
                                if (A0q[7].charAt(2) != 'J') {
                                    A0q[7] = "jzNtO6nbghsOK2zNzcbiuAHR0hMudXvD";
                                    c0366Br3.A0E = 6;
                                    return;
                                }
                            }
                        }
                        this.A0O.A0E = 3;
                        return;
                    case 21947:
                        C0366Br c0366Br4 = this.A0O;
                        c0366Br4.A0b = true;
                        int layout2 = A0q[6].length();
                        if (layout2 == 27) {
                            A0q[7] = "cRzVQdX7r3sNL6uNWZqYIbMTncmWUqDN";
                            int layout3 = (int) j;
                            if (layout3 == 1) {
                                c0366Br4.A0D = 1;
                                return;
                            }
                            if (layout3 == 9) {
                                c0366Br4.A0D = 6;
                                return;
                            } else {
                                if (layout3 != 4 && layout3 != 5 && layout3 != 6 && layout3 != 7) {
                                    return;
                                }
                                this.A0O.A0D = 2;
                                return;
                            }
                        }
                        break;
                    case 21948:
                        this.A0O.A0K = (int) j;
                        return;
                    case 21949:
                        this.A0O.A0L = (int) j;
                        return;
                    default:
                        return;
                }
        }
        throw new RuntimeException();
    }

    public final void A0M(int i, long j, long j2) throws C9Y {
        if (i == 160) {
            this.A0W = false;
            return;
        }
        if (i == 174) {
            this.A0O = new C0366Br(null);
            return;
        }
        if (i == 187) {
            this.A0Z = false;
            return;
        }
        if (i == 19899) {
            this.A0B = -1;
            if (A0q[7].charAt(2) == 'J') {
                throw new RuntimeException();
            }
            String[] strArr = A0q;
            strArr[1] = "WnX9Xf7tQ76egxzgWKXx7UcXidJkCAmW";
            strArr[5] = "aGO21Sv6KBonhAsgqf6HI5bVGIHydlTh";
            this.A0I = -1L;
            return;
        }
        if (i == 20533) {
            this.A0O.A0c = true;
            return;
        }
        if (i == 21968) {
            this.A0O.A0b = true;
            return;
        }
        if (i != 25152) {
            if (i == 408125543) {
                long j3 = this.A0K;
                if (j3 == -1 || j3 == j) {
                    this.A0K = j;
                    this.A0L = j2;
                    return;
                }
                throw new C9Y(A03(717, 39, 113));
            }
            if (i != 475249515) {
                if (i != 524531317 || this.A0a) {
                    return;
                }
                if (this.A0o && this.A0F != -1) {
                    this.A0Y = true;
                    return;
                } else {
                    this.A0N.AEd(new WU(this.A0H));
                    this.A0a = true;
                    return;
                }
            }
            this.A0Q = new HS();
            this.A0P = new HS();
        }
    }

    public final void A0N(int i, String str) throws C9Y {
        if (i == 134) {
            this.A0O.A0Y = str;
            return;
        }
        if (i != 17026) {
            if (i == 2274716) {
                this.A0O.A0g = str;
            }
        } else {
            if (A03(1034, 4, 113).equals(str) || A03(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, 8, 122).equals(str)) {
                return;
            }
            throw new C9Y(A03(369, 8, 117) + str + A03(0, 14, 21));
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A0N = bx;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0355Bc c0355Bc) throws InterruptedException, IOException {
        this.A0V = false;
        boolean zADr = true;
        while (zADr && !this.A0V) {
            zADr = this.A0d.ADr(bw);
            if (zADr && A0E(c0355Bc, bw.A7P())) {
                return 1;
            }
        }
        if (zADr) {
            return 0;
        }
        int i = 0;
        while (true) {
            SparseArray<C0366Br> sparseArray = this.A0c;
            String[] strArr = A0q;
            String str = strArr[0];
            String str2 = strArr[2];
            int iCharAt = str.charAt(31);
            int i2 = str2.charAt(31);
            if (iCharAt == i2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0q;
            strArr2[3] = "Tajypdz7aNAm7FibYO8x24";
            strArr2[4] = "TBunjD0UUDKaUo7";
            int i3 = sparseArray.size();
            if (i < i3) {
                this.A0c.valueAt(i).A07();
                i++;
            } else {
                return -1;
            }
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x001e */
    @Override // com.facebook.ads.redexgen.X.BV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AEc(long r3, long r5) {
        /*
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.A0E = r0
            r0 = 0
            r2.A04 = r0
            com.facebook.ads.redexgen.X.Bn r0 = r2.A0d
            r0.reset()
            com.facebook.ads.redexgen.X.Bu r0 = r2.A0e
            r0.A06()
            r2.A05()
            r1 = 0
        L18:
            android.util.SparseArray<com.facebook.ads.redexgen.X.Br> r0 = r2.A0c
            int r0 = r0.size()
            if (r1 >= r0) goto L2e
            android.util.SparseArray<com.facebook.ads.redexgen.X.Br> r0 = r2.A0c
            java.lang.Object r0 = r0.valueAt(r1)
            com.facebook.ads.redexgen.X.Br r0 = (com.facebook.ads.redexgen.X.C0366Br) r0
            r0.A08()
            int r1 = r1 + 1
            goto L18
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.WI.AEc(long, long):void");
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return new Bt().A01(bw);
    }
}
