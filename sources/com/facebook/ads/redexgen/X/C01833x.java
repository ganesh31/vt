package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C01833x {
    public static byte[] A03;
    public static String[] A04 = {"QoGKHhEqLDc7cPbroRD", "LQzzwNJ4o6QHlfYkxXGOUA5ejYw8qpDj", "6ipC3ASGLl4rMOedI", "OPBJh0aCf", "l4bQelOwEyQeTpTSi", "DWBJmVB67PV4ItRyT2e9caL16z1NK91I", "0G1mJvoVA", "nRnK55wdJbrp31Rh0MWe0TNMbF4aeg8Y"};
    public final InterfaceC01823w A01;
    public final C01813v A00 = new C01813v();
    public final List<View> A02 = new ArrayList();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        if (A04[5].charAt(2) != 'B') {
            throw new RuntimeException();
        }
        A04[1] = "YzFnrN17WwgSKMGcQI3u7PJ5Pdf81qGi";
        A03 = new byte[]{Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_STOP, -21, -20, -25, -25, -24, -15, Ev3Constants.Opcode.OUTPUT_STOP, -17, -20, -10, -9, -67, -23, -25, -18, -34, -29, Ev3Constants.Opcode.MAILBOX_READY, -107, -23, -28, -107, -22, -29, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -107, Ev3Constants.Opcode.COM_REMOVE, -107, -21, -34, Ev3Constants.Opcode.MAILBOX_READ, -20, -107, -23, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_REMOVE, -23, -107, -20, Ev3Constants.Opcode.COM_REMOVE, -24, -107, -29, -28, -23, -107, Ev3Constants.Opcode.MAILBOX_CLOSE, -34, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_WRITE, Ev3Constants.Opcode.MAILBOX_READ, -29, Ev3Constants.Opcode.MAILBOX_CLOSE, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.WRITE8, -34, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.MAILBOX_READ, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.COM_GET, Ev3Constants.Opcode.READF, Ev3Constants.SystemCommand.CONTINUE_DOWNLOAD, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.READ32, Ev3Constants.Opcode.READ8, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_TEST, Ev3Constants.Opcode.COM_REMOVE, Ev3Constants.Opcode.MAILBOX_TEST, Ev3Constants.Opcode.TIMER_READ, Ev3Constants.Opcode.WRITEF, Ev3Constants.Opcode.COM_READY, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.WRITE8, Ev3Constants.Opcode.TIMER_READ};
    }

    static {
        A02();
    }

    public C01833x(InterfaceC01823w interfaceC01823w) {
        this.A01 = interfaceC01823w;
    }

    private int A00(int i) {
        if (i < 0) {
            return -1;
        }
        int offset = this.A01.A66();
        int limit = i;
        while (limit < offset) {
            int iA03 = i - (limit - this.A00.A03(limit));
            if (iA03 == 0) {
                while (this.A00.A08(limit)) {
                    limit++;
                }
                return limit;
            }
            limit += iA03;
        }
        return -1;
    }

    private void A03(View view) {
        this.A02.add(view);
        this.A01.AAu(view);
    }

    private boolean A04(View view) {
        if (this.A02.remove(view)) {
            this.A01.ABQ(view);
            return true;
        }
        return false;
    }

    public final int A05() {
        return this.A01.A66() - this.A02.size();
    }

    public final int A06() {
        return this.A01.A66();
    }

    public final int A07(View view) {
        int iA8U = this.A01.A8U(view);
        if (iA8U == -1 || this.A00.A08(iA8U)) {
            return -1;
        }
        int index = this.A00.A03(iA8U);
        return iA8U - index;
    }

    public final View A08(int i) {
        int size = this.A02.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.A02.get(i2);
            AbstractC02024r abstractC02024rA69 = this.A01.A69(view);
            int count = abstractC02024rA69.A0I();
            if (count == i && !abstractC02024rA69.A0b() && !abstractC02024rA69.A0c()) {
                return view;
            }
        }
        return null;
    }

    public final View A09(int i) {
        return this.A01.A65(A00(i));
    }

    public final View A0A(int i) {
        return this.A01.A65(i);
    }

    public final void A0B() {
        this.A00.A04();
        for (int size = this.A02.size() - 1; size >= 0; size--) {
            this.A01.ABQ(this.A02.get(size));
            this.A02.remove(size);
        }
        this.A01.AEC();
    }

    public final void A0C(int i) {
        int iA00 = A00(i);
        this.A00.A09(iA00);
        this.A01.A4p(iA00);
    }

    public final void A0D(int i) {
        int iA00 = A00(i);
        View view = this.A01.A65(iA00);
        if (view == null) {
            return;
        }
        if (this.A00.A09(iA00)) {
            A04(view);
        }
        this.A01.AEG(iA00);
        if (A04[4].length() == 16) {
            throw new RuntimeException();
        }
        A04[7] = "KJlsfCUfVwwQNNRDjM0AzdkkAy1m1QjD";
    }

    public final void A0E(View view) {
        int iA8U = this.A01.A8U(view);
        if (iA8U >= 0) {
            this.A00.A06(iA8U);
            A03(view);
        } else {
            throw new IllegalArgumentException(A01(57, 33, 25) + view);
        }
    }

    public final void A0F(View view) {
        int iA8U = this.A01.A8U(view);
        if (iA8U < 0) {
            return;
        }
        if (this.A00.A09(iA8U)) {
            A04(view);
        }
        this.A01.AEG(iA8U);
    }

    public final void A0G(View view) {
        int iA8U = this.A01.A8U(view);
        if (iA8U >= 0) {
            if (this.A00.A08(iA8U)) {
                this.A00.A05(iA8U);
                A04(view);
                return;
            } else {
                throw new RuntimeException(A01(14, 43, 39) + view);
            }
        }
        throw new IllegalArgumentException(A01(57, 33, 25) + view);
    }

    public final void A0H(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iA00;
        if (i < 0) {
            iA00 = this.A01.A66();
        } else {
            iA00 = A00(i);
        }
        C01813v c01813v = this.A00;
        if (A04[5].charAt(2) != 'B') {
            throw new RuntimeException();
        }
        A04[1] = "KHr0McsaN13zWmBdzhmfm62h5mt8zSB0";
        c01813v.A07(iA00, z);
        if (z) {
            A03(view);
        }
        this.A01.A3U(view, iA00, layoutParams);
    }

    public final void A0I(View view, int i, boolean z) {
        int iA00;
        if (i < 0) {
            iA00 = this.A01.A66();
        } else {
            iA00 = A00(i);
        }
        this.A00.A07(iA00, z);
        if (z) {
            A03(view);
        }
        this.A01.addView(view, iA00);
    }

    public final void A0J(View view, boolean z) {
        A0I(view, -1, z);
    }

    public final boolean A0K(View view) {
        return this.A02.contains(view);
    }

    public final boolean A0L(View view) {
        int iA8U = this.A01.A8U(view);
        if (iA8U == -1) {
            A04(view);
            if (A04[5].charAt(2) != 'B') {
                throw new RuntimeException();
            }
            A04[0] = "HipCYWSrBpzIS13Odtj";
            return true;
        }
        if (this.A00.A08(iA8U)) {
            this.A00.A09(iA8U);
            A04(view);
            this.A01.AEG(iA8U);
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.A00.toString() + A01(0, 14, 53) + this.A02.size();
    }
}
