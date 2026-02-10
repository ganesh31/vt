package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class HV {
    public static byte[] A00;
    public static String[] A01 = {"ieRwpCtuK3Uo85cjZEKrdCd37bpimhtY", "SWj8fz5xlO0E25uIaEG5QR97PjyPRjqc", "qo9VJyE5iR063JUt4OVQofS18tUFAamR", "Gteq1bVQSr5XKs4A7OlOChfT", "PlUSU1U83lKSeB2O5clYiMU4GGCz", "temwCY24a07Ffi16KYvyo8ZHegbdFSBA", "rqFjIUeqZXsH", "sifdD3H0nhYqlD5Nup1ZT"};
    public static final ArrayList<HU> A02;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[4].length() == 2) {
                throw new RuntimeException();
            }
            A01[6] = "B0XYBYFpMcx2";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 15);
            i4++;
        }
    }

    public static void A08() {
        A00 = new byte[]{Ev3Constants.Opcode.SELECT8, -127, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.JR_LTEQ8, 127, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.MOVE8_F, -128, Ev3Constants.Opcode.INFO, -128, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.JR_GTEQ8, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READ32, -108, -102, -32, -17, -17, -21, -24, -30, -32, -13, -24, -18, -19, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -30, -28, -32, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -75, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -73, Ev3Constants.Opcode.OUTPUT_POLARITY, -74, -74, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.JR_LTEQ32, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.COM_REMOVE, -105, Ev3Constants.Opcode.WRITE8, -34, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_TEST, -101, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STOP, -99, -101, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.JR_GT16, Ev3Constants.Opcode.OUTPUT_STOP, -98, Ev3Constants.Opcode.JR_EQ16, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -66, -66, -70, -73, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.ARRAY_WRITE, -73, -67, -68, Ev3Constants.Opcode.STRINGS, -66, -75, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.OUTPUT_POSITION, -70, -70, -74, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POSITION, -66, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -71, -72, Ev3Constants.Opcode.JR_GTEQ16, -66, -66, -73, -74, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.ARRAY_WRITE, -73, -74, -127, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.UI_BUTTON, -127, -108, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.CP_EQF, -106, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -107, Ev3Constants.Opcode.UI_WRITE, -96, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_RESET, -96, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.JR_EQ32, -73, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OUTPUT_RESET, -96, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -96, Ev3Constants.Opcode.JR_EQ8, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.MAILBOX_OPEN, -25, -25, -29, -32, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_OPEN, -21, -32, -26, -27, Ev3Constants.Opcode.OUTPUT_START, -17, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.MAILBOX_READY, -28, -22, -34, -18, -3, -3, -7, -10, -16, -18, 1, -10, -4, -5, -68, 5, -70, -6, -3, Ev3Constants.Opcode.ARRAY, -70, -16, -14, -18, -70, Ev3Constants.Opcode.ARRAY_READ, -67, Ev3Constants.Opcode.MEMORY_USAGE, -70, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, -68, -70, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READ8, -57, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.WRITE16, -100, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_POWER, -98, -100, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.JR_GT32, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_POWER, -98, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_READ, -96, Ev3Constants.Opcode.JR_GT8, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.JR_EQ32, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, -74, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.JR_NEQ16, -70, Ev3Constants.Opcode.JR_EQF, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_STOP, -71, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.UI_WRITE, 127, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.BP2, 127, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.JR_NAN, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.CP_GT16, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.MEMORY_WRITE, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.CP_GT32, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.CP_GT8, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.COM_REMOVE, -22, Ev3Constants.Opcode.MAILBOX_WRITE, -34, -28, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_GET, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.MEMORY_USAGE, -57, -105, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_STOP, -110, -105, -99, Ev3Constants.Opcode.SELECT16, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.UI_BUTTON, -105, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.CP_NEQ16, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.JR_TRUE, -128, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR, 127, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.TIMER_READ, -128, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ8, -128, -108, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.TIMER_READ_US, -108, -110, -105, Ev3Constants.Opcode.OUTPUT_POSITION, -102, -97, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, -101, Ev3Constants.Opcode.NOTE_TO_FREQ, -98, -102, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_POLARITY, -106, -101, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.PORT_CNV_OUTPUT, Ev3Constants.Opcode.OUTPUT_READ, -96, -106, Ev3Constants.Opcode.SYSTEM, -106, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.WRITE8, -32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.MAILBOX_READ, -102, -31, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.WRITEF, -103, Ev3Constants.Opcode.WRITEF, -33, -34, -103, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.MAILBOX_OPEN, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.OUTPUT_READ, -67, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.JR_GTEQ8, -23, -2, -21, -69, -34, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.SELECT8, -27, -11, -12, -28, -26, -10, -11, -25, -99, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.COM_READ, -103, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.UI_DRAW, -107, Ev3Constants.Opcode.CP_NEQ8, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_GTF, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_READ, -66, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READY, -96, Ev3Constants.Opcode.WRITE16, -102, Ev3Constants.Opcode.FILENAME, -57, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -110, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STOP, -98, -97, Ev3Constants.Opcode.OUTPUT_TEST, -12, -25, -30, -29, -19, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -33, -12, -31, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.ARRAY_READ, -97, -110, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.RANDOM, -104, Ev3Constants.Opcode.CP_GTEQ8, -106, -103, Ev3Constants.Opcode.SELECT16, -97, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.RANDOM, -100, Ev3Constants.Opcode.COM_WRITEFILE, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.KEEP_ALIVE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.BP_SET, 127, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.TIMER_WAIT, Ev3Constants.Opcode.CP_LT16, Ev3Constants.Opcode.UI_BUTTON, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.JR_GTEQF, Ev3Constants.Opcode.STRINGS, Ev3Constants.Opcode.CP_GT8, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.TIMER_READY, -127, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.CP_EQ8, -108, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -128, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.WRITE16, -107, -18, -31, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_CLOSE, -25, Ev3Constants.Opcode.OUTPUT_POLARITY, -16, Ev3Constants.Opcode.OUTPUT_SPEED, -18, -26, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.OUTPUT_START, -25, -26, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_START, -18, -24, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -31, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_SET, -34, -23, -29, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_POSITION, -33, Ev3Constants.Opcode.MAILBOX_WRITE, -103, Ev3Constants.Opcode.OUTPUT_RESET, -10, -16, -72, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.RANDOM};
    }

    static {
        A08();
        A02 = new ArrayList<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int A00(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.HV.A00(java.lang.String):int");
    }

    public static int A01(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (A09(str)) {
            return 1;
        }
        if (A0B(str)) {
            return 2;
        }
        if (A0A(str) || A04(23, 19, 112).equals(str)) {
            return 3;
        }
        if (A01[3].length() != 9) {
            String[] strArr = A01;
            strArr[1] = "LJhw0AyNjlY1daGtGtEMPB4ZWI4lLjxq";
            strArr[2] = "Jpqt6rhjDWOI2VL5M75U9AGCLzRFcI9K";
            if (A04(42, 19, 55).equals(str) || A04(FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_STOP, 25, 126).equals(str) || A04(306, 20, 12).equals(str) || A04(110, 20, 59).equals(str) || A04(239, 28, 44).equals(str) || A04(218, 21, 74).equals(str) || A04(267, 19, 51).equals(str) || A04(130, 18, 17).equals(str) || A04(95, 15, 63).equals(str) || A04(61, 19, 89).equals(str)) {
                return 3;
            }
            if (!A04(80, 15, 43).equals(str)) {
                if (A01[6].length() != 12) {
                    A01[5] = "rwbag1QSJlT1yZsbEhClTGvMhp5yspb0";
                    if (A04(175, 5, 84).equals(str)) {
                        return 4;
                    }
                } else {
                    String[] strArr2 = A01;
                    strArr2[1] = "oiEUm8Pa8xqbloGyO2Igjyb7THZFd6q8";
                    strArr2[2] = "XLA61hR1gHB686GQiHbqHMaGrNzQ5Lyu";
                    if (A04(175, 18, 104).equals(str)) {
                        return 4;
                    }
                }
                if (!A04(286, 20, 7).equals(str)) {
                    boolean zEquals = A04(148, 27, 48).equals(str);
                    if (A01[0].charAt(10) != 'U') {
                        throw new RuntimeException();
                    }
                    A01[4] = "H9g3dImLmMl";
                    if (zEquals) {
                        return 4;
                    }
                    return A02(str);
                }
                return 4;
            }
            return 4;
        }
        throw new RuntimeException();
    }

    public static int A02(String str) {
        int size = A02.size();
        for (int i = 0; i < size; i++) {
            HU hu = A02.get(i);
            if (str.equals(hu.A02)) {
                int customMimeTypeCount = hu.A00;
                return customMimeTypeCount;
            }
        }
        return -1;
    }

    @Nullable
    public static String A03(int i) {
        if (i == 32) {
            String strA04 = A04(542, 13, 26);
            if (A01[6].length() != 12) {
                A01[6] = "bvUhNk2RbVuP";
                return strA04;
            }
            A01[4] = "8GzAdBy4CtQ";
            return strA04;
        }
        if (i == 33) {
            if (A01[4].length() == 2) {
                throw new RuntimeException();
            }
            A01[7] = "xDmNlI5E0jBp494ocxKop";
            return A04(523, 9, 111);
        }
        if (i != 35) {
            if (i != 64) {
                if (i == 163) {
                    return A04(576, 10, 14);
                }
                if (i == 177) {
                    return A04(TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 19, 105);
                }
                if (i == 165) {
                    return A04(331, 9, 85);
                }
                if (i != 166) {
                    switch (i) {
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                            return A04(565, 11, 7);
                        case 102:
                        case 103:
                        case 104:
                            break;
                        case 105:
                        case 107:
                            return A04(379, 10, 82);
                        case 106:
                            return A04(555, 10, 82);
                        default:
                            switch (i) {
                                case 169:
                                case 172:
                                    return A04(ErrorMessages.ERROR_NXT_COULD_NOT_DECODE_ELEMENT, 13, 35);
                                case 170:
                                case 171:
                                    return A04(TypedValues.CycleType.TYPE_WAVE_PHASE, 16, 92);
                                case 173:
                                    return A04(389, 10, 16);
                                default:
                                    return null;
                            }
                    }
                } else {
                    return A04(340, 10, 31);
                }
            }
            return A04(364, 15, 4);
        }
        return A04(532, 10, 81);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0101  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String A05(@androidx.annotation.Nullable java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.HV.A05(java.lang.String):java.lang.String");
    }

    @Nullable
    public static String A06(String str) {
        int size = A02.size();
        for (int i = 0; i < size; i++) {
            HU hu = A02.get(i);
            if (str.startsWith(hu.A01)) {
                return hu.A02;
            }
        }
        return null;
    }

    @Nullable
    public static String A07(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(47);
        if (iIndexOf != -1) {
            return str.substring(0, iIndexOf);
        }
        throw new IllegalArgumentException(A04(0, 19, 4) + str);
    }

    public static boolean A09(String str) {
        return A04(326, 5, 102).equals(A07(str));
    }

    public static boolean A0A(String str) {
        return A04(ErrorMessages.ERROR_BLUETOOTH_COULD_NOT_FIT_ELEMENT_IN_BYTE, 4, 30).equals(A07(str));
    }

    public static boolean A0B(String str) {
        return A04(ErrorMessages.ERROR_BLUETOOTH_END_OF_STREAM, 5, 43).equals(A07(str));
    }
}
