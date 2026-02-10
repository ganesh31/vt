package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class LD {
    public static byte[] A0I;
    public static String[] A0J = {"UAfRYX1IJYK1F4gMurnkVir00q2Lzr", "W9rWnfjKrefpB8hDj8decpkzvyqzW", "KuE77vVQtzCska5bvEw0ie6MMkaH2LqI", "aCUXypAv16RVdaAbRrmoDPgF0pJQTLdN", "UhONC0e0tLrj", "Xpoa", "YCNHKjVOQFwEe4MjzAzWrTTEWfFYaS", "tXFOakpgFhvHBQhEUyJ4FZAKQx0U"};
    public static final String A0K;

    @Nullable
    public View A0F;

    @Nullable
    public View A0G;
    public boolean A0H;
    public int A04 = -1;
    public int A05 = -1;
    public int A06 = -1;
    public int A03 = -1;
    public long A0C = -1;
    public int A09 = -1;
    public long A0E = -1;
    public long A0D = -1;
    public int A0A = -1;
    public int A0B = -1;
    public int A07 = -1;
    public int A08 = -1;
    public float A00 = -1.0f;
    public float A02 = -1.0f;
    public float A01 = -1.0f;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.JR_GTEQ8, -69, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.ARRAY, -69, Ev3Constants.Opcode.ARRAY_READ, -65, Ev3Constants.Opcode.WRITE16, -71, Ev3Constants.Opcode.READ32, -68, Ev3Constants.Opcode.OUTPUT_STEP_POWER, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.MEMORY_USAGE, -67, -110, Ev3Constants.Opcode.JR_GTEQ8, -8, -5, -25, 6, 10, 0, 11, 0, 6, 5, -17, -16, -13, -33, -2, 2, -8, 3, -8, -2, -3, -24, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -70, -73, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, -71, -110, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -70, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, -57, Ev3Constants.Opcode.OUTPUT_RESET, -73, -69, Ev3Constants.Opcode.OUTPUT_GET_COUNT, 5, 14, 11, 5, 13, -6, -4, 5, 2, -4, 4, -14, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_READY, Ev3Constants.Opcode.OUTPUT_TEST, -101, Ev3Constants.Opcode.OUTPUT_STEP_SPEED, Ev3Constants.Opcode.OUTPUT_READY, -68, -103, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_STEP_POWER, -69, Ev3Constants.Opcode.ARRAY_APPEND, -70, Ev3Constants.Opcode.OUTPUT_READY, -65, Ev3Constants.Opcode.ARRAY_READ, -69, -16, -7, -17, -29, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_SET_TYPE, -106, -97, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, -100, -98, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.OUTPUT_POWER, Ev3Constants.Opcode.OUTPUT_SPEED, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 10, 20, -28, 13, 10, 4, 12, -24, 22, 2, 19, 5, -26, 15, 2, 3, 13, 6, 5, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.ARRAY, -20, Ev3Constants.Opcode.MAILBOX_TEST, -34, -29, -17, -19, Ev3Constants.Opcode.COM_WRITEDATA, 20, 3, 6, 11, 23, 21, -5, Ev3Constants.Opcode.READF, -66, -68, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.READF, -67, Ev3Constants.Opcode.ARRAY_WRITE, -57, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READF, -66, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.READ8, -57, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_START, -69, -65, -73, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.WRITE16, -70, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE16, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, 7, 8, -11, 6, 8, -19, 4, -10, -15, 1, -11};
        if (A0J[6].length() == 24) {
            throw new RuntimeException();
        }
        A0J[5] = "KWAi";
        A0I = bArr;
    }

    static {
        A02();
        A0K = LD.class.getSimpleName();
    }

    private EnumC0576Kp A00() {
        View view;
        View view2 = this.A0G;
        if (view2 == null || (view = this.A0F) == null) {
            return EnumC0576Kp.A0I;
        }
        if (view2 != view) {
            return EnumC0576Kp.A0G;
        }
        if (Build.VERSION.SDK_INT < 4) {
            return EnumC0576Kp.A0F;
        }
        Object tag = this.A0G.getTag(EnumC0576Kp.A02);
        if (tag == null) {
            return EnumC0576Kp.A0H;
        }
        if (!(tag instanceof EnumC0576Kp)) {
            return EnumC0576Kp.A0J;
        }
        return (EnumC0576Kp) tag;
    }

    public final long A03() {
        if (A07()) {
            return System.currentTimeMillis() - this.A0C;
        }
        if (A0J[6].length() == 24) {
            throw new RuntimeException();
        }
        A0J[5] = "dmN9";
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> A04() {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.LD.A04():java.util.Map");
    }

    public final void A05() {
        this.A0C = System.currentTimeMillis();
        if (BuildConfigApi.isDebug()) {
            String str = A01(143, 22, 44) + this.A0C;
        }
    }

    public final void A06(C0896Xc c0896Xc, MotionEvent motionEvent, @Nullable View view, View view2) {
        if (view == null) {
            c0896Xc.A0E().AFo();
            return;
        }
        boolean z = this.A0H;
        if (A0J[5].length() != 4) {
            throw new RuntimeException();
        }
        A0J[4] = "drnDCnvAjgSKiECIW4dLYcZdZ";
        if (!z) {
            this.A0H = true;
            InputDevice touchDevice = motionEvent.getDevice();
            if (touchDevice != null) {
                InputDevice.MotionRange motionRange = touchDevice.getMotionRange(0);
                InputDevice.MotionRange motionRange2 = touchDevice.getMotionRange(1);
                if (motionRange != null && motionRange2 != null) {
                    this.A01 = Math.min(motionRange.getRange(), motionRange2.getRange());
                }
            }
            if (this.A01 <= 0.0f) {
                this.A01 = Math.min(view.getMeasuredWidth(), view.getMeasuredHeight());
            }
        }
        int[] adViewLocation = new int[2];
        view.getLocationInWindow(adViewLocation);
        int[] iArr = new int[2];
        view2.getLocationInWindow(iArr);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float f = this.A00;
                    this.A00 = f - (f / this.A09);
                    float f2 = this.A00;
                    float pressure = motionEvent.getPressure();
                    int i = this.A09;
                    this.A00 = f2 + (pressure / i);
                    float f3 = this.A02;
                    this.A02 = f3 - (f3 / i);
                    float f4 = this.A02;
                    float size = motionEvent.getSize();
                    int i2 = this.A09;
                    this.A02 = f4 + (size / i2);
                    this.A09 = i2 + 1;
                    return;
                }
                if (action != 3) {
                    return;
                }
            }
            this.A0D = System.currentTimeMillis();
            int touchEndXInPx = (int) (((((int) (motionEvent.getX() + 0.5f)) + iArr[0]) - adViewLocation[0]) / Kk.A02);
            this.A07 = touchEndXInPx;
            int y = (int) (motionEvent.getY() + 0.5f);
            int touchEndXInPx2 = iArr[1];
            int i3 = y + touchEndXInPx2;
            int touchEndXInPx3 = adViewLocation[1];
            int touchEndYInPx = i3 - touchEndXInPx3;
            int touchEndXInPx4 = (int) (touchEndYInPx / Kk.A02);
            this.A08 = touchEndXInPx4;
            this.A0F = view2;
            return;
        }
        int touchEndXInPx5 = adViewLocation[0];
        this.A04 = (int) (touchEndXInPx5 / Kk.A02);
        this.A05 = (int) (adViewLocation[1] / Kk.A02);
        this.A06 = (int) (view.getWidth() / Kk.A02);
        this.A03 = (int) (view.getHeight() / Kk.A02);
        this.A09 = 1;
        this.A0E = System.currentTimeMillis();
        int touchStartXInPx = (int) (((((int) (motionEvent.getX() + 0.5f)) + iArr[0]) - adViewLocation[0]) / Kk.A02);
        this.A0A = touchStartXInPx;
        int y2 = (int) (motionEvent.getY() + 0.5f);
        int touchStartXInPx2 = iArr[1];
        int i4 = y2 + touchStartXInPx2;
        int touchStartXInPx3 = adViewLocation[1];
        int touchStartYInPx = i4 - touchStartXInPx3;
        int touchStartXInPx4 = (int) (touchStartYInPx / Kk.A02);
        this.A0B = touchStartXInPx4;
        this.A00 = motionEvent.getPressure();
        this.A02 = motionEvent.getSize();
        this.A0G = view2;
    }

    public final boolean A07() {
        return this.A0C != -1;
    }

    public final boolean A08() {
        return this.A0H;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A09(android.content.Context r9) {
        /*
            r8 = this;
            int r7 = com.facebook.ads.redexgen.X.IK.A06(r9)
            long r3 = r8.A03()
            if (r7 < 0) goto L4c
            long r1 = (long) r7
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4c
            r6 = 1
        L10:
            boolean r0 = com.facebook.ads.internal.api.BuildConfigApi.isDebug()
            if (r0 == 0) goto L4b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r2 = 108(0x6c, float:1.51E-43)
            r1 = 21
            r0 = 116(0x74, float:1.63E-43)
            java.lang.String r0 = A01(r2, r1, r0)
            r5.append(r0)
            r5.append(r6)
            r2 = 2
            r1 = 18
            r0 = 43
            java.lang.String r0 = A01(r2, r1, r0)
            r5.append(r0)
            r5.append(r7)
            r2 = 0
            r1 = 2
            r0 = 119(0x77, float:1.67E-43)
            java.lang.String r0 = A01(r2, r1, r0)
            r5.append(r0)
            r5.append(r3)
            r5.toString()
        L4b:
            return r6
        L4c:
            r6 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.LD.A09(android.content.Context):boolean");
    }
}
