package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewParent;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.3T, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C3T {
    public static byte[] A00;
    public static String[] A01 = {"Xrw23x", "7zPMnydgs3TxzLPidxoXPZBjc3W6JcCM", "VSpvz3ms1TmmGNHPZhiUX8aR3VKIqH3F", "EaUoYVziD6tZiyhi6MmXXr0L0WyyrmGO", "9W1llKphA1b", "WQVWtmgxG", "pfsLxZCw3", "djLiMbltlOZxr4Y20a1py0MoB6XUOCsc"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[4].length() == 2) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[1] = "srEyXaBrGYJEdyGE0emXwaTG9JSL50Tx";
            strArr[3] = "2nDKISaqZLGgZgCCbZWXnJ7EV4EzVcvR";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 63);
            i4++;
        }
    }

    public static void A01() {
        A00 = new byte[]{-65, -66, -98, -75, Ev3Constants.Opcode.ARRAY_READ, Ev3Constants.Opcode.ARRAY_APPEND, -75, Ev3Constants.Opcode.OUTPUT_PRG_STOP, -96, Ev3Constants.Opcode.ARRAY_WRITE, -75, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.ARRAY_WRITE, -65, -68, -68, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_APPEND, Ev3Constants.Opcode.OUTPUT_POWER, -69, Ev3Constants.Opcode.READ16, Ev3Constants.Opcode.READ32, -69, -70, Ev3Constants.Opcode.OUTPUT_TEST, -71, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.ARRAY_WRITE, Ev3Constants.Opcode.ARRAY_WRITE, 26, 25, -7, 16, 30, 31, 16, 15, -2, 14, 29, 26, 23, 23, -20, 14, 14, 16, 27, 31, 16, 15, -26, -27, Ev3Constants.Opcode.READ32, -21, -26, -25, Ev3Constants.Opcode.MEMORY_USAGE, Ev3Constants.Opcode.MAILBOX_READY, -22, -21, Ev3Constants.Opcode.MAILBOX_READY, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.MAILBOX_READ, -23, -26, -29, -29};
    }

    static {
        A01();
    }

    public void A03(ViewParent viewParent, View view) {
        if (viewParent instanceof InterfaceC01582x) {
            throw new NullPointerException(A00(53, 18, 56));
        }
    }

    public void A04(ViewParent viewParent, View view, int i, int i2, int i3, int i4) {
        if (viewParent instanceof InterfaceC01582x) {
            throw new NullPointerException(A00(17, 14, 23));
        }
    }

    public void A05(ViewParent viewParent, View view, int i, int i2, int[] iArr) {
        if (viewParent instanceof InterfaceC01582x) {
            throw new NullPointerException(A00(0, 17, 17));
        }
    }

    public void A06(ViewParent viewParent, View view, View view2, int i) {
        if (viewParent instanceof InterfaceC01582x) {
            throw new NullPointerException(A00(31, 22, 108));
        }
    }

    public boolean A07(ViewParent viewParent, View view, float f, float f2) {
        if (viewParent instanceof InterfaceC01582x) {
            return ((InterfaceC01582x) viewParent).onNestedPreFling(view, f, f2);
        }
        String[] strArr = A01;
        if (strArr[1].charAt(19) != strArr[3].charAt(19)) {
            throw new RuntimeException();
        }
        A01[2] = "2JlvdJxfzc676EJF51BR6DiplsSASM3N";
        return false;
    }

    public boolean A08(ViewParent viewParent, View view, float f, float f2, boolean z) {
        if (viewParent instanceof InterfaceC01582x) {
            return ((InterfaceC01582x) viewParent).onNestedFling(view, f, f2, z);
        }
        return false;
    }

    public boolean A09(ViewParent viewParent, View view, View view2, int i) {
        if (viewParent instanceof InterfaceC01582x) {
            return ((InterfaceC01582x) viewParent).onStartNestedScroll(view, view2, i);
        }
        return false;
    }
}
