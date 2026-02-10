package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.firebase.messaging.ServiceStarter;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public enum JF {
    A07(0),
    A0F(4),
    A0D(5),
    A0E(6),
    A0C(7),
    A0I(100),
    A0G(101),
    A0J(102),
    A0H(103),
    A05(200),
    A04(ServiceStarter.ERROR_UNKNOWN),
    A09(800),
    A08(ErrorMessages.ERROR_SOUND_RECORDER),
    A0A(ErrorMessages.ERROR_SOUND_RECORDER_CANNOT_CREATE),
    A0B(ErrorMessages.ERROR_SOUND_RECORDER_ILLEGAL_STOP),
    A03(ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED),
    A06(400);

    public static byte[] A01;
    public final int A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-104, Ev3Constants.Opcode.BP3, -98, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -96, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.INFO, 127, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.READ16, -68, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.MAILBOX_READ, -67, -68, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_POWER, -105, Ev3Constants.Opcode.OUTPUT_READY, -97, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -101, -75, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.MEMORY_USAGE, -32, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.WRITE8, -69, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.ARRAY, -74, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.WRITE8, -71, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -69, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -67, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.WRITE8, -98, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_WRITE, -75, Ev3Constants.Opcode.READ8, -67, Ev3Constants.Opcode.READ32, -71, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.FILENAME, -75, -67, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_READY, -25, -29, -16, -33, Ev3Constants.Opcode.COM_WRITEDATA, -27, Ev3Constants.Opcode.MAILBOX_READ, -25, Ev3Constants.Opcode.COM_REMOVE, -16, -28, -30, -26, Ev3Constants.Opcode.COM_WRITEDATA, -29, Ev3Constants.Opcode.COM_REMOVE, -16, Ev3Constants.Opcode.ARRAY_WRITE, -16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ16, -68, Ev3Constants.Opcode.WRITE32, -72, Ev3Constants.Opcode.READ16, -69, -68, -69, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.FILE, -69, -68, Ev3Constants.Opcode.FILENAME, -19, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_OPEN, -20, -33, Ev3Constants.Opcode.MAILBOX_TEST, -19, -11, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_WRITEFILE, -28, -28, Ev3Constants.Opcode.MAILBOX_TEST, -24, -11, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_POSITION, -103, -106, Ev3Constants.Opcode.OUTPUT_READY, -99, -103, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -106, -107, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_RESET, -103, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.UI_DRAW, -69, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_START, -70, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_TEST, -69, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TEST, -74, Ev3Constants.Opcode.ARRAY_READ, -99, -108, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -98, -101, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_RESET, -98, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, -72, -101, -102, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POLARITY, -98, Ev3Constants.Opcode.OUTPUT_POSITION, -72, Ev3Constants.Opcode.OUTPUT_SPEED, -98, -96, -102, -100, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -127, Ev3Constants.Opcode.MEMORY_WRITE, -110, Ev3Constants.Opcode.TIMER_WAIT, -127, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -101, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.KEEP_ALIVE, -127, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP0, -101, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_WAIT, -106, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.BP0, -28, Ev3Constants.Opcode.COM_WRITEDATA, Ev3Constants.Opcode.WRITEF, -29, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_WRITEDATA, -28, -20, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, -31, Ev3Constants.Opcode.COM_WRITEDATA, -33, -32, -31, Ev3Constants.Opcode.COM_REMOVE, -31, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.MAILBOX_WRITE, -20, -31, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_WRITEDATA, -31, -96, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP3, -97, -110, Ev3Constants.Opcode.RANDOM, -96, Ev3Constants.Opcode.OUTPUT_READ, -110, -105, -99, Ev3Constants.Opcode.RANDOM, -101, -100, -99, -110, -99, -110, Ev3Constants.Opcode.BP2, -107, Ev3Constants.Opcode.OUTPUT_READ, -98, -105, -108, -105, -104, -96, -105, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.ARRAY_APPEND, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITE16, -73, -68, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, -73, Ev3Constants.Opcode.ARRAY_WRITE, -73, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -70, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_WRITE, -73, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -70};
    }

    static {
        A02();
    }

    JF(int i) {
        this.A00 = i;
    }

    @Nullable
    public static JF A00(int i) {
        for (JF jf : values()) {
            if (jf.A00 == i) {
                return jf;
            }
        }
        return null;
    }

    public final int A03() {
        return this.A00;
    }

    public final AdPlacementType A04() {
        switch (this) {
            case A05:
            case A09:
            case A08:
            case A0A:
                return AdPlacementType.NATIVE;
            case A0D:
            case A0E:
            case A0F:
            case A0C:
                return AdPlacementType.BANNER;
            case A0G:
            case A0J:
            case A0H:
            case A0I:
                return AdPlacementType.INTERSTITIAL;
            case A06:
            case A0B:
                return AdPlacementType.REWARDED_VIDEO;
            default:
                return AdPlacementType.UNKNOWN;
        }
    }
}
