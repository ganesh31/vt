package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public class YZ implements InterfaceC01823w {
    public static byte[] A01;
    public static String[] A02 = {"m0v39bkLL0n2S0xNgN89hz2dGOcTpwho", "Je1TSnUfgjz87J45b10M9zAxXIUpZahJ", "5NPz60Ycb2xlrnlJbjQuqitLPDDjbzHA", "GN4TkK3T6zCNiBjoupvxTPY", "uEyRXI1LEgEguUOEBvXDLSZ", "uM6injuc1j2LJ4wHPsuMaMxVec9yzmkB", "WB5Y9xOLXhFok7BjZ8qu5ygjzkxXvdjS", "QTx8NC78KyDJtqbkFzNokRxLjqTFyIiz"};
    public final /* synthetic */ E9 A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{Ev3Constants.Opcode.MAILBOX_WRITE, -9, 2, 2, -5, -6, -74, -9, 10, 10, -9, -7, -2, -74, 5, 4, -74, -9, -74, -7, -2, -1, 2, -6, -74, 13, -2, -1, -7, -2, -74, -1, 9, -74, 4, 5, 10, -74, -6, -5, 10, -9, -7, -2, -5, -6, Ev3Constants.Opcode.COM_READY, -74, -75, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -66, -66, -73, -74, Ev3Constants.Opcode.JR_NEQ32, -74, -73, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -75, -70, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.ARRAY, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_GET_COUNT, Ev3Constants.Opcode.FILE, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -66, Ev3Constants.Opcode.ARRAY_APPEND, -73, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -74, Ev3Constants.Opcode.READF, Ev3Constants.Opcode.JR_NEQ32, -74, -73, Ev3Constants.Opcode.FILENAME, Ev3Constants.Opcode.OUTPUT_GET_COUNT, -75, -70, -73, -74, Ev3Constants.Opcode.JR_NEQ32, -75, -70, -69, -66, -74, Ev3Constants.Opcode.JR_NEQ32};
    }

    static {
        A01();
    }

    public YZ(E9 e9) {
        this.A00 = e9;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final void A3U(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC02024r abstractC02024rA0F = E9.A0F(view);
        if (abstractC02024rA0F != null) {
            if (abstractC02024rA0F.A0e() || abstractC02024rA0F.A0h()) {
                abstractC02024rA0F.A0P();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 113) + abstractC02024rA0F + this.A00.A1I());
            }
        }
        this.A00.attachViewToParent(view, i, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final void A4p(int i) {
        AbstractC02024r abstractC02024rA0F;
        View view = A65(i);
        if (view != null && (abstractC02024rA0F = E9.A0F(view)) != null) {
            if (!abstractC02024rA0F.A0e() || abstractC02024rA0F.A0h()) {
                abstractC02024rA0F.A0T(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 45) + abstractC02024rA0F + this.A00.A1I());
            }
        }
        this.A00.detachViewFromParent(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final View A65(int i) {
        return this.A00.getChildAt(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final int A66() {
        return this.A00.getChildCount();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final AbstractC02024r A69(View view) {
        return E9.A0F(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final int A8U(View view) {
        return this.A00.indexOfChild(view);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final void AAu(View view) {
        AbstractC02024r abstractC02024rA0F = E9.A0F(view);
        if (abstractC02024rA0F != null) {
            abstractC02024rA0F.A07(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final void ABQ(View view) {
        AbstractC02024r abstractC02024rA0F = E9.A0F(view);
        if (abstractC02024rA0F != null) {
            abstractC02024rA0F.A08(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final void AEC() {
        int iA66 = A66();
        for (int i = 0; i < iA66; i++) {
            View viewA65 = A65(i);
            this.A00.A1j(viewA65);
            viewA65.clearAnimation();
        }
        this.A00.removeAllViews();
        String[] strArr = A02;
        String str = strArr[3];
        String str2 = strArr[4];
        int length = str.length();
        int count = str2.length();
        if (length != count) {
            throw new RuntimeException();
        }
        A02[2] = "YVtNrV2twtC96zFGqk3M5li58NeZhLji";
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final void AEG(int i) {
        View childAt = this.A00.getChildAt(i);
        if (childAt != null) {
            this.A00.A1j(childAt);
            childAt.clearAnimation();
        }
        E9 e9 = this.A00;
        if (A02[2].charAt(25) == 'R') {
            throw new RuntimeException();
        }
        A02[2] = "BurwQQkBxJzMJJK1acCycPqXpvrCcXzS";
        e9.removeViewAt(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01823w
    public final void addView(View view, int i) {
        this.A00.addView(view, i);
        this.A00.A1i(view);
    }
}
