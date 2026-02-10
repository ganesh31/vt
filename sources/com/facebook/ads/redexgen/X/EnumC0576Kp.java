package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;
import com.facebook.ads.NativeAdBase;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Kp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public enum EnumC0576Kp {
    A0H(0),
    A0G(1),
    A0F(2),
    A0J(3),
    A0I(4),
    A09(5, NativeAdBase.NativeComponentTag.AD_ICON),
    A0E(6, NativeAdBase.NativeComponentTag.AD_TITLE),
    A08(7, NativeAdBase.NativeComponentTag.AD_COVER_IMAGE),
    A0D(8, NativeAdBase.NativeComponentTag.AD_SUBTITLE),
    A05(9, NativeAdBase.NativeComponentTag.AD_BODY),
    A06(10, NativeAdBase.NativeComponentTag.AD_CALL_TO_ACTION),
    A0C(11, NativeAdBase.NativeComponentTag.AD_SOCIAL_CONTEXT),
    A07(12, NativeAdBase.NativeComponentTag.AD_CHOICES_ICON),
    A0A(13, NativeAdBase.NativeComponentTag.AD_MEDIA),
    A0B(12, NativeAdBase.NativeComponentTag.AD_OPTIONS_VIEW);

    public static int A02;
    public static byte[] A03;
    public final int A00;
    public final NativeAdBase.NativeComponentTag A01;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{-9, -4, 2, -13, 0, -4, -17, -6, 13, -17, -14, 13, -16, -3, -14, 7, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -70, Ev3Constants.Opcode.OUTPUT_POSITION, -72, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.MEMORY_USAGE, -70, -75, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_TEST, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.COM_READ, -105, Ev3Constants.Opcode.BP0, -107, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_READ_US, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP3, -110, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.TIMER_READY, Ev3Constants.Opcode.BP0, -106, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.BP_SET, Ev3Constants.Opcode.TIMER_READY, -110, Ev3Constants.Opcode.COM_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.READF, -34, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.ARRAY_READ, -34, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.COM_READDATA, -34, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_REMOVE, -57, Ev3Constants.Opcode.COM_SET, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.WRITE32, -31, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.FILENAME, -31, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.COM_READDATA, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.READF, -66, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.MAILBOX_READY, -66, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILENAME, -66, -105, -100, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, -96, -100, Ev3Constants.Opcode.TIMER_READ_US, -102, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.TIMER_READ_US, -110, Ev3Constants.Opcode.OUTPUT_TIME_POWER, -99, -98, Ev3Constants.Opcode.OUTPUT_RESET, -105, -99, -100, Ev3Constants.Opcode.OUTPUT_SET_TYPE, Ev3Constants.Opcode.OUTPUT_TIME_POWER, Ev3Constants.Opcode.OUTPUT_POWER, -105, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.OUTPUT_SPEED, -28, -23, -17, -32, -19, -23, Ev3Constants.Opcode.MAILBOX_READY, -25, -6, Ev3Constants.Opcode.MAILBOX_READY, -33, -6, -18, -22, -34, -28, Ev3Constants.Opcode.MAILBOX_READY, -25, -6, -34, -22, -23, -17, -32, -13, -17, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.READ16, -68, -57, Ev3Constants.Opcode.MAILBOX_READ, -68, -65, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.WRITE32, Ev3Constants.Opcode.COM_READY, -67, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.WRITEF, -57, Ev3Constants.Opcode.FILE, -8, -3, 3, -12, 1, -3, -16, -5, 14, -16, -13, 14, 3, -8, 3, -5, -12, -96, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_POSITION, -100, Ev3Constants.Opcode.OUTPUT_TEST, Ev3Constants.Opcode.OUTPUT_SPEED, -104, Ev3Constants.Opcode.OUTPUT_STOP, -74, -104, Ev3Constants.Opcode.OUTPUT_POLARITY, -96, -74, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_START, -74, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, -22, -17, -11, -26, -13, -17, -30, -19, 0, -17, -16, 0, -28, -19, -22, -28, -20, -70, -65, Ev3Constants.Opcode.MEMORY_USAGE, -74, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -67, Ev3Constants.Opcode.COM_READY, -65, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, -72, -5, 0, 6, -9, 4, 0, -13, -2, 17, 0, 7, -2, -2, 17, 8, -5, -9, 9, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_GET, -26, -34, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.WRITE32, -26, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.WRITE32, -26, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.MAILBOX_READ};
    }

    static {
        A02();
        A02 = -1593835521;
    }

    EnumC0576Kp(int i) {
        this.A00 = i;
        this.A01 = null;
    }

    EnumC0576Kp(int i, NativeAdBase.NativeComponentTag nativeComponentTag) {
        this.A00 = i;
        this.A01 = nativeComponentTag;
    }

    public static EnumC0576Kp A00(NativeAdBase.NativeComponentTag nativeComponentTag) {
        for (EnumC0576Kp enumC0576Kp : values()) {
            if (enumC0576Kp.A01 == nativeComponentTag) {
                return enumC0576Kp;
            }
        }
        return null;
    }

    public static void A03(View view, NativeAdBase.NativeComponentTag nativeComponentTag) {
        EnumC0576Kp internalTag = A00(nativeComponentTag);
        if (view != null && internalTag != null && Build.VERSION.SDK_INT > 4) {
            view.setTag(A02, nativeComponentTag);
        }
    }

    public static void A04(View view, EnumC0576Kp enumC0576Kp) {
        if (view != null && enumC0576Kp != null && Build.VERSION.SDK_INT > 4) {
            view.setTag(A02, enumC0576Kp);
        }
    }

    public final int A05() {
        return this.A00;
    }
}
