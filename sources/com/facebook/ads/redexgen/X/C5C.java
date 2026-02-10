package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.widget.RelativeLayout;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5C, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C5C {
    public static byte[] A04;
    public static String[] A05 = {"3Lm1xoiqmVz", "7", "e", "S", "b9tO4", "WiIyJoqu6MmGONLqJ4ol82uO906afJVw", "5gKa3hz9VQf", "ZFmxpCIwvmg"};
    public final Intent A00;
    public final C5F A01;
    public final C0896Xc A02;
    public final InterfaceC0514Ia A03;

    public static String A0S(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0T() {
        A04 = new byte[]{Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.MOVE16_32, 13, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVE8_F, Ev3Constants.Opcode.AND32, Ev3Constants.Opcode.MOVE8_F, 13, Ev3Constants.Opcode.MOVE8_8, 39, Ev3Constants.Opcode.MOVEF_8, Ev3Constants.Opcode.MOVE16_32, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.MOVE16_F, 31, 20, 29, 21, 18, 25, 24, Ev3Constants.Opcode.MOVEF_16, 24, Ev3Constants.Opcode.MOVE32_8, 29, 8, 29, Ev3Constants.Opcode.MOVEF_32, 9, 18, 24, 16, 25, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_EQ16, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_GTEQ32, Ev3Constants.Opcode.SELECTF, 127, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_EQF, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.JR_GTEQ16, Ev3Constants.Opcode.CP_EQ32, Ev3Constants.Opcode.CP_LTEQ16, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECT32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LT8, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_FALSE, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LT16, Ev3Constants.Opcode.CP_GTEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.CP_LTEQ32, Ev3Constants.Opcode.SELECT8, Ev3Constants.Opcode.JR_NEQ32, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.JR_LTEQF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.CP_LTF, Ev3Constants.Opcode.CP_NEQ32, Ev3Constants.Opcode.JR_NEQ16, Ev3Constants.Opcode.CP_LT32, Ev3Constants.Opcode.SELECT16, Ev3Constants.Opcode.CP_LTEQF, Ev3Constants.Opcode.SELECTF, Ev3Constants.Opcode.CP_LTEQ32, 16, 15, 2, 3, 9, Ev3Constants.Opcode.MOVE32_16, 18, 15, 11, 3, Ev3Constants.Opcode.MOVE32_16, 22, 9, 10, 10, 15, 8, 1, Ev3Constants.Opcode.MOVE32_16, 15, 8, 18, 3, 20, 16, 7, 10};
    }

    static {
        A0T();
    }

    public C5C(C5F c5f, Intent intent, InterfaceC0514Ia interfaceC0514Ia, C0896Xc c0896Xc) {
        this.A01 = c5f;
        this.A00 = intent;
        this.A03 = interfaceC0514Ia;
        this.A02 = c0896Xc;
    }

    public /* synthetic */ C5C(C5F c5f, Intent intent, InterfaceC0514Ia interfaceC0514Ia, C0896Xc c0896Xc, C5B c5b) {
        this(c5f, intent, interfaceC0514Ia, c0896Xc);
    }

    private F1 A00() {
        return (F1) this.A00.getSerializableExtra(A0S(0, 14, 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A02() {
        C5F c5f = this.A01;
        return new TH(c5f, this.A02, this.A03, new YL(c5f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A03() {
        return new C0758Rq(this.A02, new C0790Sw(), this.A03, (C0959Zq) this.A00.getSerializableExtra(A0S(14, 19, 51)), new C6M(this.A02), new E7(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A04() {
        return new C03008w(this.A02, this.A03, new YL(this.A01), A00(), new C0791Sx(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A05() {
        return new C03008w(this.A02, this.A03, new YL(this.A01), (C0436Eu) this.A00.getSerializableExtra(A0S(51, 25, 124)), new C0790Sw(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A06() {
        AbstractC0961Zs abstractC0961Zs = (AbstractC0961Zs) this.A00.getSerializableExtra(A0S(33, 18, 116));
        C5B c5b = null;
        if (abstractC0961Zs == null) {
            return null;
        }
        String strA0L = abstractC0961Zs.A0L();
        String[] strArr = A05;
        if (strArr[2].length() != strArr[3].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A05;
        strArr2[4] = "1M84Q";
        strArr2[6] = "leaDHdAWfWg";
        OM omA02 = ON.A02(strA0L);
        if (omA02 == null) {
            return null;
        }
        return new S5(this.A02, new YL(this.A01), omA02, abstractC0961Zs.A0m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A07() {
        C5B c5b = null;
        if (IK.A2A(this.A02)) {
            C0896Xc c0896Xc = this.A02;
            return new C7G(c0896Xc, this.A03, new C6M(c0896Xc), new YL(this.A01), A00());
        }
        C0896Xc c0896Xc2 = this.A02;
        return new C7E(c0896Xc2, this.A03, new C6M(c0896Xc2), new YL(this.A01), A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A08() {
        return new AnonymousClass87(this.A02, new C0791Sx(), this.A03, A00(), new C6M(this.A02), new YL(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A09() {
        return new T0(this.A02, this.A03, new YL(this.A01), A00(), null, new C0791Sx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A0A() {
        return new C7J(this.A02, new C0791Sx(), this.A03, A00(), new C6M(this.A02), new YL(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A0B() {
        return new C7J(this.A02, new C0790Sw(), this.A03, (C0436Eu) this.A00.getSerializableExtra(A0S(51, 25, 124)), new C6M(this.A02), new E7(this.A01));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A0C() {
        C0436Eu c0436Eu = (C0436Eu) this.A00.getSerializableExtra(A0S(51, 25, 124));
        C0896Xc c0896Xc = this.A02;
        return new C7E(c0896Xc, this.A03, new C6M(c0896Xc), new YL(this.A01), c0436Eu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A0D() {
        C0436Eu c0436Eu = (C0436Eu) this.A00.getSerializableExtra(A0S(51, 25, 124));
        return new T0(this.A02, this.A03, new E7(this.A01), c0436Eu, c0436Eu.A0M(), new C0790Sw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0597Lk A0E(RelativeLayout relativeLayout) {
        C0792Sy c0792Sy = new C0792Sy(this.A02, new YK(this), this.A03, new YL(this.A01));
        c0792Sy.A05(relativeLayout);
        c0792Sy.A04(this.A00.getIntExtra(A0S(76, 27, 41), 200));
        LL.A0M(relativeLayout, -16777216);
        return c0792Sy;
    }
}
