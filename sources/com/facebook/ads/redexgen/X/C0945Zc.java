package com.facebook.ads.redexgen.X;

import android.view.View;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Zc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C0945Zc implements InterfaceC01050v {
    public static byte[] A02;
    public static String[] A03 = {"7FIKHU9lgq27", "AgQqvAltXhi1bYF8zppFCZ", "CRAmwsbXNtyv0vmCJJ9qOPCwxUiND3E6", "ItQqdqoRYHMWKQzbVRTeHzNwEAi", "W2szVhKnaW", "HNVKE5hkEvipBMdeuLWXlSQ07SgK2Jmi", "9NOG2BA2dnlUEqMWgY53wMXC47FXKBrl", "EneshuO9jiHnlHF2bjWwp7WA0EKVaMOF"};
    public final /* synthetic */ C0435Et A00;
    public final /* synthetic */ Runnable A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 16);
            if (A03[2].charAt(4) == 'y') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[5] = "2VG06oAYTcRzKBDE7gWFCU36hzL5px1b";
            strArr[7] = "j1xG2z3v9jq0UO66H2WqYNbpklLAu6IG";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ev3Constants.Opcode.JR_NEQF, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.OUTPUT_RESET, Ev3Constants.Opcode.JR_LTEQ8, Ev3Constants.Opcode.JR_LTEQ16, Ev3Constants.Opcode.JR_NEQ8, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.OUTPUT_STOP, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_SPEED, Ev3Constants.Opcode.OUTPUT_CLR_COUNT, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_POLARITY, -75, -75, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_TIME_SYNC, Ev3Constants.Opcode.OUTPUT_STEP_SYNC, Ev3Constants.Opcode.PORT_CNV_INPUT, Ev3Constants.Opcode.OUTPUT_READ, Ev3Constants.Opcode.OUTPUT_POSITION, Ev3Constants.Opcode.OUTPUT_PRG_STOP, Ev3Constants.Opcode.OUTPUT_POLARITY, Ev3Constants.Opcode.OUTPUT_START, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.INFO, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.BP1, -128, Ev3Constants.Opcode.MATH, Ev3Constants.Opcode.JR_LTF, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP1, Ev3Constants.Opcode.UI_WRITE, Ev3Constants.Opcode.JR_LT8, Ev3Constants.Opcode.BP0, Ev3Constants.Opcode.BP3, Ev3Constants.Opcode.MATH, -128, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.RANDOM, Ev3Constants.Opcode.UI_DRAW, Ev3Constants.Opcode.BP2, Ev3Constants.Opcode.BP1};
    }

    static {
        A01();
    }

    public C0945Zc(C0435Et c0435Et, Runnable runnable) {
        this.A00 = c0435Et;
        this.A01 = runnable;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01050v
    public final void AAO(C0979aA c0979aA) {
        this.A00.A01.A0E().A3k();
        this.A00.A06.A0C();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01050v
    public final void AAP(C0979aA c0979aA, View view) {
        this.A00.A01.A0E().A3j(c0979aA == ((AbstractC0943Za) this.A00).A00);
        if (c0979aA != ((AbstractC0943Za) this.A00).A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        InterfaceC00970n interfaceC00970n = ((AbstractC0943Za) this.A00).A01;
        C0435Et c0435Et = this.A00;
        ((AbstractC0943Za) c0435Et).A01 = c0979aA;
        c0435Et.A00 = view;
        if (!this.A00.A0C) {
            this.A00.A06.A0F(c0979aA);
        } else {
            this.A00.A06.A0E(view);
            this.A00.A0M(interfaceC00970n);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01050v
    public final void AAQ(C0979aA c0979aA) {
        JO.A05(A00(31, 25, 11), A00(8, 23, 50), A00(0, 8, 46));
        this.A00.A01.A0E().A3m();
        this.A00.A06.A0D();
        this.A00.A0K();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC01050v
    public final void ABP(C0979aA c0979aA, JA ja) {
        this.A00.A01.A0E().A3l(c0979aA == ((AbstractC0943Za) this.A00).A00, ja.A03().getErrorCode());
        if (c0979aA != ((AbstractC0943Za) this.A00).A00) {
            return;
        }
        this.A00.A0E().removeCallbacks(this.A01);
        this.A00.A0M(c0979aA);
        this.A00.AAv(ja);
    }
}
