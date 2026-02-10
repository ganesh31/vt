package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.6B, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6B {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06;
    public final C6C A00;
    public final C6D A01;
    public final C0895Xb A02;
    public final InterfaceC0721Qf A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ev3Constants.Opcode.RL32, Ev3Constants.Opcode.MOVE32_8, 19, Ev3Constants.Opcode.XOR16, Ev3Constants.Opcode.MOVE16_8, Ev3Constants.Opcode.MOVE32_8, Ev3Constants.Opcode.MOVEF_32, Ev3Constants.Opcode.RL16, Ev3Constants.Opcode.MOVEF_F};
    }

    static {
        A01();
        A06 = C6B.class.getSimpleName();
    }

    public C6B(C0895Xb c0895Xb, InterfaceC0466Ga interfaceC0466Ga, C6C c6c, C6D c6d) {
        this.A02 = c0895Xb;
        this.A03 = interfaceC0466Ga.A4R(EnumC0722Qg.A06);
        this.A00 = c6c;
        this.A01 = c6d;
        this.A03.A3G(new C0904Xk(this));
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A02() {
        if (C0557Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A03.A8r()) {
                this.A02.A04().A8f();
                return;
            }
            String btExtras = this.A03.A6P().optString(A00(0, 9, 62));
            if (!TextUtils.isEmpty(btExtras)) {
                this.A00.A04(this.A02, btExtras);
                if (!A04 || IK.A0h(this.A02)) {
                    A04 = true;
                    this.A01.A07();
                }
            }
        } catch (Throwable th) {
            C0557Jt.A00(th, this);
        }
    }
}
